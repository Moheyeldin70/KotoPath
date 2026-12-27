package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Build
import android.os.Handler
import android.os.Looper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

enum class VoicePreference(val label: String) {
    AUTO("Auto (Archive)"),
    FEMALE("Female (if avail.)"),
    MALE("Male (if avail.)")
}

data class VoiceCatalogSummary(
    val totalJapaneseVoices: Int = 0,
    val hasFemaleVoice: Boolean = true,
    val hasMaleVoice: Boolean = true,
    val activeVoiceName: String = "Human-recorded archive (CC BY-SA 4.0)"
)

/**
 * 100% Human-Recorded Japanese Audio Player for KotoPath.
 *
 * STRICT POLICY:
 * - Contains ZERO Android TextToSpeech, ZERO SpeechSynthesis, ZERO AI/synthetic voice fallbacks.
 * - Plays ONLY verified native-speaker recordings indexed by [HumanAudioRepository]
 *   (Tofugu/WaniKani CC BY-SA 4.0, Wikimedia Commons Lingua Libre CC BY/CC BY-SA, Tatoeba CC BY).
 * - If a recording does not exist (or offline-only mode is on and the clip is not downloaded),
 *   reports an explicit "No human recording available" state and does NOT synthesize speech.
 */
class JapaneseAudioPlayer(context: Context) {

    private val appContext = context.applicationContext
    val repository = HumanAudioRepository(appContext)
    private val mainHandler = Handler(Looper.getMainLooper())
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager

    private var mediaPlayer: MediaPlayer? = null
    private var focusRequest: AudioFocusRequest? = null
    private var pendingRepeatClip: HumanAudioClip? = null
    private var pendingRepeatRate: Float = 1.0f
    private var pendingRepeatRemaining: Int = 0

    private val _isAvailable = MutableStateFlow(true)
    val isAvailable: StateFlow<Boolean> = _isAvailable.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _speechRate = MutableStateFlow(1.0f)
    val speechRate: StateFlow<Float> = _speechRate.asStateFlow()

    private val _voicePreference = MutableStateFlow(VoicePreference.AUTO)
    val voicePreference: StateFlow<VoicePreference> = _voicePreference.asStateFlow()

    private val _voiceCatalog = MutableStateFlow(VoiceCatalogSummary())
    val voiceCatalog: StateFlow<VoiceCatalogSummary> = _voiceCatalog.asStateFlow()

    private val _offlineOnly = MutableStateFlow(false)
    val offlineOnly: StateFlow<Boolean> = _offlineOnly.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _activePlaybackKey = MutableStateFlow<String?>(null)
    val activePlaybackKey: StateFlow<String?> = _activePlaybackKey.asStateFlow()

    private val _lastClip = MutableStateFlow<HumanAudioClip?>(null)
    val lastClip: StateFlow<HumanAudioClip?> = _lastClip.asStateFlow()

    val cacheSizeBytes: StateFlow<Long> = repository.cacheSizeBytes
    val cachedClipCount: StateFlow<Int> = repository.cachedClipCount
    val audioStats: StateFlow<HumanAudioStats> = repository.stats
    val audioSources: StateFlow<List<HumanAudioSource>> = repository.sources

    private val audioFocusListener = AudioManager.OnAudioFocusChangeListener { change ->
        if (change == AudioManager.AUDIOFOCUS_LOSS || change == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT) {
            mainHandler.post { stop() }
        }
    }

    init {
        scope.launch {
            repository.stats.collect { st ->
                _voiceCatalog.value = VoiceCatalogSummary(
                    totalJapaneseVoices = st.distinctSpeakers,
                    hasFemaleVoice = st.vocabWithHumanAudio > 0,
                    hasMaleVoice = st.vocabWithHumanAudio > 0,
                    activeVoiceName = if (st.vocabWithHumanAudio > 0) {
                        "${st.distinctSpeakers} credited human speakers (${st.vocabWithHumanAudio} clips)"
                    } else {
                        "Human audio manifest loading…"
                    }
                )
            }
        }
    }

    fun setVoicePreference(pref: VoicePreference) {
        _voicePreference.value = pref
    }

    fun setOfflineOnly(enabled: Boolean) {
        _offlineOnly.value = enabled
    }

    fun setRate(rate: Float) {
        val clamped = rate.coerceIn(0.6f, 1.4f)
        _speechRate.value = clamped
    }

    fun hasHumanAudioForVocab(vocabId: String): Boolean = repository.hasHumanAudioForVocab(vocabId)

    fun hasHumanAudioForText(text: String): Boolean = repository.hasHumanAudioForText(text)

    fun hasHumanAudioForSentence(vocabId: String?, sentenceText: String?): Boolean =
        repository.clipForSentence(vocabId, sentenceText) != null

    /** Plays a verified human vocabulary recording by canonical vocab ID (no TTS fallback). */
    fun playVocab(vocabId: String, slow: Boolean = false, repeat: Int = 1, activeKey: String? = null) {
        val clip = repository.clipForVocab(vocabId)
        if (clip == null) {
            reportUnavailable("No human voice recording available for this word yet.")
            return
        }
        playClip(clip, slow = slow, repeat = repeat, activeKey = activeKey)
    }

    /** Plays a verified human sentence recording if available (no TTS fallback). */
    fun playSentence(vocabId: String?, sentenceText: String, slow: Boolean = false, repeat: Int = 1, activeKey: String? = null) {
        val clip = repository.clipForSentence(vocabId, sentenceText)
        if (clip == null) {
            reportUnavailable("No human narration recording available for this sentence yet.")
            return
        }
        playClip(clip, slow = slow, repeat = repeat, activeKey = activeKey)
    }

    /** Plays verified human audio matching the Japanese word/sentence, or reports unavailable. */
    fun speak(text: String) {
        play(text = text, slow = false, repeat = 1, activeKey = null)
    }

    /** Plays verified human audio at reduced playback speed (labeled as adjusted playback, never as a separate recording). */
    fun speakSlow(text: String, activeKey: String? = null) {
        play(text = text, slow = true, repeat = 1, activeKey = activeKey)
    }

    fun play(
        text: String,
        slow: Boolean = false,
        repeat: Int = 1,
        activeKey: String? = null
    ) {
        val clip = repository.clipForText(text)
        if (clip == null) {
            reportUnavailable("Audio unavailable — no verified human recording exists for this item.")
            return
        }
        playClip(clip, slow = slow, repeat = repeat, activeKey = activeKey)
    }

    private fun playClip(
        clip: HumanAudioClip,
        slow: Boolean,
        repeat: Int,
        activeKey: String?
    ) {
        stopInternal(abandonFocus = false)
        if (!requestAudioFocus()) {
            _statusMessage.value = "Audio focus unavailable while another app is playing sound."
            return
        }

        val targetRate = if (slow) 0.72f else _speechRate.value
        _lastClip.value = clip
        _statusMessage.value = null
        _activePlaybackKey.value = activeKey
        _isPlaying.value = true
        pendingRepeatClip = clip
        pendingRepeatRate = targetRate
        pendingRepeatRemaining = repeat.coerceIn(1, 5) - 1

        // Priority: 1. Downloaded offline JLPT pack -> 2. Stream cache -> 3. Download & play
        val packFile = repository.localPackFile(clip)
        if (packFile != null) {
            playLocalFile(packFile, targetRate)
            return
        }
        val cached = repository.cachedFileFor(clip)
        if (cached.exists() && cached.length() > 128L) {
            playLocalFile(cached, targetRate)
            return
        }
        if (_offlineOnly.value) {
            finishPlayback()
            _statusMessage.value = "Offline mode active — download this JLPT audio pack in Settings to listen."
            return
        }

        scope.launch {
            val downloaded = repository.downloadClipToCache(clip)
            mainHandler.post {
                if (downloaded != null && _activePlaybackKey.value == activeKey) {
                    playLocalFile(downloaded, targetRate)
                } else if (_activePlaybackKey.value == activeKey) {
                    finishPlayback()
                    _statusMessage.value = "Could not load human recording (check internet connection)."
                }
            }
        }
    }

    private fun playLocalFile(file: File, rate: Float) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(file.absolutePath)
                setOnPreparedListener { mp ->
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && kotlin.math.abs(rate - 1.0f) > 0.03f) {
                        try {
                            mp.playbackParams = PlaybackParams().setSpeed(rate.coerceIn(0.6f, 1.4f))
                        } catch (_: Exception) {
                        }
                    }
                    mp.start()
                    _isPlaying.value = true
                }
                setOnCompletionListener {
                    mainHandler.post { onClipFinished() }
                }
                setOnErrorListener { _, _, _ ->
                    mainHandler.post {
                        file.delete()
                        finishPlayback()
                        _statusMessage.value = "Unable to decode this recording on device."
                    }
                    true
                }
                prepareAsync()
            }
        } catch (_: Exception) {
            finishPlayback()
            _statusMessage.value = "Unable to play recording."
        }
    }

    private fun onClipFinished() {
        val clip = pendingRepeatClip
        if (pendingRepeatRemaining > 0 && clip != null && _isPlaying.value) {
            pendingRepeatRemaining--
            mainHandler.postDelayed({
                if (_isPlaying.value) {
                    val file = repository.localPackFile(clip) ?: repository.cachedFileFor(clip)
                    if (file.exists() && file.length() > 128L) {
                        playLocalFile(file, pendingRepeatRate)
                    } else {
                        finishPlayback()
                    }
                }
            }, 350L)
        } else {
            finishPlayback()
        }
    }

    private fun reportUnavailable(message: String) {
        stopInternal(abandonFocus = true)
        _lastClip.value = null
        _statusMessage.value = message
    }

    private fun finishPlayback() {
        _isPlaying.value = false
        _activePlaybackKey.value = null
        pendingRepeatRemaining = 0
        abandonAudioFocus()
    }

    fun refreshCacheStats() = repository.refreshStorageStats()

    fun clearAudioCache() {
        stop()
        repository.clearStreamCache()
    }

    private fun requestAudioFocus(): Boolean {
        val am = audioManager ?: return true
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val req = focusRequest ?: AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                .setAcceptsDelayedFocusGain(false)
                .setOnAudioFocusChangeListener(audioFocusListener)
                .build()
                .also { focusRequest = it }
            am.requestAudioFocus(req) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        } else {
            @Suppress("DEPRECATION")
            am.requestAudioFocus(audioFocusListener, AudioManager.STREAM_MUSIC, AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK) ==
                AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        }
    }

    private fun abandonAudioFocus() {
        val am = audioManager ?: return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            focusRequest?.let { am.abandonAudioFocusRequest(it) }
        } else {
            @Suppress("DEPRECATION")
            am.abandonAudioFocus(audioFocusListener)
        }
    }

    private fun stopInternal(abandonFocus: Boolean) {
        pendingRepeatRemaining = 0
        try {
            mediaPlayer?.stop()
            mediaPlayer?.reset()
        } catch (_: Exception) {}
        _isPlaying.value = false
        _activePlaybackKey.value = null
        if (abandonFocus) abandonAudioFocus()
    }

    fun stop() = stopInternal(abandonFocus = true)

    fun release() {
        stopInternal(abandonFocus = true)
        try { mediaPlayer?.release() } catch (_: Exception) {}
        mediaPlayer = null
    }
}
