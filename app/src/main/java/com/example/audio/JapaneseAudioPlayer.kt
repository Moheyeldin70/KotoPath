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
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.io.File
import java.security.MessageDigest
import java.util.Locale

enum class VoicePreference(val label: String) {
    AUTO("Auto"),
    FEMALE("Female"),
    MALE("Male")
}

data class VoiceCatalogSummary(
    val totalJapaneseVoices: Int = 0,
    val hasFemaleVoice: Boolean = false,
    val hasMaleVoice: Boolean = false,
    val activeVoiceName: String = "System default"
)

/**
 * Comprehensive Japanese audio engine backed by:
 * 1. Device Japanese TTS engine with real voice discovery (Male/Female/Auto when available).
 * 2. Local offline WAV audio cache (`cacheDir/jp_audio_cache`) synthesized from TTS for instant repeat & offline playback.
 * 3. Full Android Audio Focus handling, slow/normal speed, repeat loops, and live active-sentence highlight tracking.
 *
 * Never generates fake/placeholder audio files. Gracefully reports when Japanese TTS voice data is unavailable.
 */
class JapaneseAudioPlayer(context: Context) {

    private val appContext = context.applicationContext
    private val mainHandler = Handler(Looper.getMainLooper())
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as? AudioManager
    private val cacheDir = File(appContext.cacheDir, "jp_audio_cache").apply { mkdirs() }

    private var tts: TextToSpeech? = null
    private var mediaPlayer: MediaPlayer? = null
    private var focusRequest: AudioFocusRequest? = null
    private var japaneseVoices: List<Voice> = emptyList()
    private var selectedVoice: Voice? = null

    private var pendingRepeatText: String = ""
    private var pendingRepeatRate: Float = 0.9f
    private var pendingRepeatRemaining: Int = 0
    private var pendingActiveKey: String? = null
    private var pendingCacheFile: File? = null
    private var currentUtteranceId: String? = null

    private val _isAvailable = MutableStateFlow(false)
    val isAvailable: StateFlow<Boolean> = _isAvailable.asStateFlow()

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _speechRate = MutableStateFlow(0.9f)
    val speechRate: StateFlow<Float> = _speechRate.asStateFlow()

    private val _voicePreference = MutableStateFlow(VoicePreference.AUTO)
    val voicePreference: StateFlow<VoicePreference> = _voicePreference.asStateFlow()

    private val _voiceCatalog = MutableStateFlow(VoiceCatalogSummary())
    val voiceCatalog: StateFlow<VoiceCatalogSummary> = _voiceCatalog.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _activePlaybackKey = MutableStateFlow<String?>(null)
    val activePlaybackKey: StateFlow<String?> = _activePlaybackKey.asStateFlow()

    private val _cacheSizeBytes = MutableStateFlow(0L)
    val cacheSizeBytes: StateFlow<Long> = _cacheSizeBytes.asStateFlow()

    private val _cachedClipCount = MutableStateFlow(0)
    val cachedClipCount: StateFlow<Int> = _cachedClipCount.asStateFlow()

    private val audioFocusListener = AudioManager.OnAudioFocusChangeListener { change ->
        if (change == AudioManager.AUDIOFOCUS_LOSS || change == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT) {
            mainHandler.post { stop() }
        }
    }

    init {
        refreshCacheStats()
        initTts()
    }

    private fun initTts() {
        try {
            tts = TextToSpeech(appContext) { status ->
                mainHandler.post {
                    if (status == TextToSpeech.SUCCESS) {
                        val engine = tts ?: return@post
                        val result = engine.setLanguage(Locale.JAPAN)
                        val ok = result != TextToSpeech.LANG_MISSING_DATA &&
                            result != TextToSpeech.LANG_NOT_SUPPORTED
                        _isAvailable.value = ok
                        if (ok) {
                            engine.setAudioAttributes(
                                AudioAttributes.Builder()
                                    .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                                    .build()
                            )
                            engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                                override fun onStart(utteranceId: String?) {
                                    mainHandler.post {
                                        if (utteranceId == currentUtteranceId) {
                                            _isPlaying.value = true
                                        }
                                    }
                                }

                                override fun onDone(utteranceId: String?) {
                                    mainHandler.post {
                                        if (utteranceId == currentUtteranceId) {
                                            onClipFinished()
                                        }
                                    }
                                }

                                @Deprecated("Deprecated in Java")
                                override fun onError(utteranceId: String?) {
                                    mainHandler.post {
                                        if (utteranceId == currentUtteranceId) {
                                            finishPlayback()
                                            _statusMessage.value = "Playback failed. Check device TTS voice data."
                                        }
                                    }
                                }

                                override fun onError(utteranceId: String?, errorCode: Int) {
                                    mainHandler.post {
                                        if (utteranceId == currentUtteranceId) {
                                            finishPlayback()
                                            _statusMessage.value = "Playback error (code $errorCode)."
                                        }
                                    }
                                }
                            })
                            discoverJapaneseVoices(engine)
                            _statusMessage.value = null
                        } else {
                            _statusMessage.value = "Install the Japanese voice pack in Android Settings → Text-to-Speech for audio playback."
                        }
                    } else {
                        _isAvailable.value = false
                        _statusMessage.value = "Japanese audio engine is unavailable on this device."
                    }
                }
            }
        } catch (_: Exception) {
            _isAvailable.value = false
            _statusMessage.value = "Could not initialize Japanese audio engine."
        }
    }

    private fun discoverJapaneseVoices(engine: TextToSpeech) {
        val all = try {
            engine.voices.orEmpty().filter { it.locale.language.equals("ja", ignoreCase = true) }
        } catch (_: Exception) {
            emptyList()
        }
        japaneseVoices = all.sortedWith(compareByDescending<Voice> { !it.isNetworkConnectionRequired }.thenByDescending { it.quality })
        applyVoicePreference(_voicePreference.value)
    }

    private fun classifyVoiceGender(voice: Voice): VoicePreference? {
        val name = voice.name.lowercase(Locale.US)
        val features = voice.features.joinToString(" ").lowercase(Locale.US)
        val combined = "$name $features"
        return when {
            combined.contains("female") || combined.contains("-f-") || combined.contains("_f_") ||
                combined.contains("jab") || combined.contains("jad") || combined.contains("ja-jp-x-jab") ||
                combined.contains("kyoko") || combined.contains("otoya") -> {
                if (combined.contains("otoya")) VoicePreference.MALE else VoicePreference.FEMALE
            }
            combined.contains("male") || combined.contains("-m-") || combined.contains("_m_") ||
                combined.contains("jac") || combined.contains("ja-jp-x-jac") -> VoicePreference.MALE
            else -> null
        }
    }

    fun setVoicePreference(pref: VoicePreference) {
        _voicePreference.value = pref
        applyVoicePreference(pref)
    }

    private fun applyVoicePreference(pref: VoicePreference) {
        val femaleVoices = japaneseVoices.filter { classifyVoiceGender(it) == VoicePreference.FEMALE }
        val maleVoices = japaneseVoices.filter { classifyVoiceGender(it) == VoicePreference.MALE }

        val chosen = when (pref) {
            VoicePreference.FEMALE -> femaleVoices.firstOrNull() ?: japaneseVoices.firstOrNull()
            VoicePreference.MALE -> maleVoices.firstOrNull() ?: japaneseVoices.firstOrNull()
            VoicePreference.AUTO -> japaneseVoices.firstOrNull { !it.isNetworkConnectionRequired } ?: japaneseVoices.firstOrNull()
        }
        selectedVoice = chosen
        try {
            if (chosen != null) tts?.voice = chosen
        } catch (_: Exception) {
        }

        _voiceCatalog.value = VoiceCatalogSummary(
            totalJapaneseVoices = japaneseVoices.size,
            hasFemaleVoice = femaleVoices.isNotEmpty(),
            hasMaleVoice = maleVoices.isNotEmpty(),
            activeVoiceName = chosen?.name ?: "System default"
        )
    }

    fun setRate(rate: Float) {
        val clamped = rate.coerceIn(0.5f, 1.5f)
        _speechRate.value = clamped
        tts?.setSpeechRate(clamped)
    }

    /** Backwards-compatible one-tap playback. */
    fun speak(text: String) {
        play(text = text, slow = false, repeat = 1, activeKey = null)
    }

    /** Plays Japanese audio slowly (0.60×) for careful pronunciation study. */
    fun speakSlow(text: String, activeKey: String? = null) {
        play(text = text, slow = true, repeat = 1, activeKey = activeKey)
    }

    /**
     * Plays Japanese audio with speed control, repeat loop, offline WAV cache,
     * Android Audio Focus, and active playback key highlighting.
     */
    fun play(
        text: String,
        slow: Boolean = false,
        repeat: Int = 1,
        activeKey: String? = null
    ) {
        val cleanText = cleanForSpeech(text)
        if (cleanText.isBlank()) return
        if (!_isAvailable.value) {
            _statusMessage.value = "Japanese voice pack not installed. Enable Japanese in Android TTS settings."
            return
        }

        stopInternal(abandonFocus = false)
        if (!requestAudioFocus()) {
            _statusMessage.value = "Audio focus unavailable while another app is playing sound."
            return
        }

        val targetRate = if (slow) 0.60f else _speechRate.value
        pendingRepeatText = cleanText
        pendingRepeatRate = targetRate
        pendingRepeatRemaining = (repeat.coerceIn(1, 5)) - 1
        pendingActiveKey = activeKey
        _activePlaybackKey.value = activeKey
        _isPlaying.value = true

        val cacheFile = cacheFileFor(cleanText, selectedVoice?.name ?: "default")
        if (cacheFile.exists() && cacheFile.length() > 100L) {
            playCachedFile(cacheFile, targetRate)
        } else {
            pendingCacheFile = cacheFile
            speakWithTts(cleanText, targetRate)
            // Cache asynchronously in background using synthesizeToFile if offline playback is desired later
            cachePhraseIfNeeded(cleanText, cacheFile)
        }
    }

    private fun cleanForSpeech(raw: String): String =
        raw.substringBefore("/").replace(".", "").replace("　", " ").trim()

    private fun speakWithTts(text: String, rate: Float) {
        val engine = tts ?: run {
            finishPlayback()
            return
        }
        val uid = "kp_${System.currentTimeMillis()}"
        currentUtteranceId = uid
        try {
            selectedVoice?.let { engine.voice = it }
            engine.setSpeechRate(rate)
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, uid)
        } catch (_: Exception) {
            finishPlayback()
        }
    }

    private fun playCachedFile(file: File, rate: Float) {
        try {
            mediaPlayer?.release()
            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(file.absolutePath)
                setOnPreparedListener { mp ->
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        try {
                            mp.playbackParams = PlaybackParams().setSpeed(rate.coerceIn(0.5f, 1.5f))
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
                        speakWithTts(pendingRepeatText, rate)
                    }
                    true
                }
                prepareAsync()
            }
        } catch (_: Exception) {
            speakWithTts(pendingRepeatText, rate)
        }
    }

    private fun cachePhraseIfNeeded(text: String, file: File) {
        if (file.exists() && file.length() > 100L) return
        val engine = tts ?: return
        try {
            // Only cache compact phrases (< 120 chars) to keep cache footprint lightweight
            if (text.length <= 120) {
                engine.synthesizeToFile(text, null, file, "cache_${file.nameWithoutExtension}")
                mainHandler.postDelayed({ refreshCacheStats() }, 1500L)
            }
        } catch (_: Exception) {
        }
    }

    private fun onClipFinished() {
        if (pendingRepeatRemaining > 0 && pendingRepeatText.isNotBlank()) {
            pendingRepeatRemaining--
            mainHandler.postDelayed({
                if (_isPlaying.value) {
                    val file = pendingCacheFile ?: cacheFileFor(pendingRepeatText, selectedVoice?.name ?: "default")
                    if (file.exists() && file.length() > 100L) {
                        playCachedFile(file, pendingRepeatRate)
                    } else {
                        speakWithTts(pendingRepeatText, pendingRepeatRate)
                    }
                }
            }, 350L)
        } else {
            finishPlayback()
        }
    }

    private fun finishPlayback() {
        _isPlaying.value = false
        _activePlaybackKey.value = null
        pendingRepeatRemaining = 0
        abandonAudioFocus()
    }

    private fun cacheFileFor(text: String, voiceKey: String): File {
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest("$voiceKey|$text".toByteArray(Charsets.UTF_8))
        val hex = digest.take(12).joinToString("") { "%02x".format(it) }
        return File(cacheDir, "$hex.wav")
    }

    fun refreshCacheStats() {
        val files = cacheDir.listFiles().orEmpty()
        _cachedClipCount.value = files.size
        _cacheSizeBytes.value = files.sumOf { it.length() }
    }

    fun clearAudioCache() {
        stop()
        cacheDir.listFiles()?.forEach { it.delete() }
        refreshCacheStats()
    }

    private fun requestAudioFocus(): Boolean {
        val am = audioManager ?: return true
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val req = focusRequest ?: AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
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
        currentUtteranceId = null
        pendingRepeatRemaining = 0
        try { tts?.stop() } catch (_: Exception) {}
        try {
            mediaPlayer?.stop()
            mediaPlayer?.reset()
        } catch (_: Exception) {}
        _isPlaying.value = false
        _activePlaybackKey.value = null
        if (abandonFocus) abandonAudioFocus()
    }

    fun stop() {
        stopInternal(abandonFocus = true)
    }

    fun release() {
        stopInternal(abandonFocus = true)
        try { mediaPlayer?.release() } catch (_: Exception) {}
        mediaPlayer = null
        try { tts?.shutdown() } catch (_: Exception) {}
        tts = null
    }
}
