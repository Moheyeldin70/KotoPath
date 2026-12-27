package com.example.audio

import android.content.Context
import com.example.domain.JlptLevel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

data class HumanAudioSource(
    val name: String,
    val license: String,
    val attribution: String,
    val url: String
)

data class HumanAudioClip(
    val id: String,
    val url: String,
    val format: String,
    val speaker: String,
    val license: String,
    val source: String,
    val matchType: String,
    val sizeBytes: Long,
    val level: JlptLevel?
)

data class HumanAudioStats(
    val totalVocab: Int = 0,
    val vocabWithHumanAudio: Int = 0,
    val vocabWithoutHumanAudio: Int = 0,
    val vocabSentencesWithHumanAudio: Int = 0,
    val joyoTotal: Int = 0,
    val joyoWithExampleVocabAudio: Int = 0,
    val distinctSpeakers: Int = 0,
    val knownTotalBytes: Long = 0L,
    val byLevelMatched: Map<JlptLevel, Int> = emptyMap(),
    val byLevelTotal: Map<JlptLevel, Int> = emptyMap(),
    val byLevelEstimatedBytes: Map<JlptLevel, Long> = emptyMap(),
    val bySource: Map<String, Int> = emptyMap(),
    val byFormat: Map<String, Int> = emptyMap()
)

data class AudioPackDownloadState(
    val activeLevel: JlptLevel? = null,
    val downloadedCount: Int = 0,
    val totalCount: Int = 0,
    val bytesDownloaded: Long = 0L,
    val lastError: String? = null
)

/**
 * Manages verified, open-licensed human-recorded Japanese audio clips and
 * selective offline JLPT audio packs.
 *
 * ZERO synthetic audio, ZERO TTS, ZERO fake placeholder clips.
 * If an item has no verified recording in `assets/audio/human_audio_manifest.json`,
 * lookups return `null` so the UI displays an explicit "Audio unavailable" state.
 */
class HumanAudioRepository(context: Context) {

    private val appContext = context.applicationContext
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val packsRoot = File(appContext.filesDir, "human_audio_packs").apply { mkdirs() }
    private val streamCacheDir = File(appContext.cacheDir, "human_audio_cache").apply { mkdirs() }

    private val vocabClipsById = HashMap<String, HumanAudioClip>()
    private val sentenceClipsByVocabId = HashMap<String, HumanAudioClip>()
    private val sentenceClipsByText = HashMap<String, HumanAudioClip>()

    private val _isLoaded = MutableStateFlow(false)
    val isLoaded: StateFlow<Boolean> = _isLoaded.asStateFlow()

    private val _stats = MutableStateFlow(HumanAudioStats())
    val stats: StateFlow<HumanAudioStats> = _stats.asStateFlow()

    private val _sources = MutableStateFlow<List<HumanAudioSource>>(emptyList())
    val sources: StateFlow<List<HumanAudioSource>> = _sources.asStateFlow()

    private val _downloadState = MutableStateFlow(AudioPackDownloadState())
    val downloadState: StateFlow<AudioPackDownloadState> = _downloadState.asStateFlow()

    private val _downloadedPackCounts = MutableStateFlow<Map<JlptLevel, Int>>(emptyMap())
    val downloadedPackCounts: StateFlow<Map<JlptLevel, Int>> = _downloadedPackCounts.asStateFlow()

    private val _downloadedPackBytes = MutableStateFlow<Map<JlptLevel, Long>>(emptyMap())
    val downloadedPackBytes: StateFlow<Map<JlptLevel, Long>> = _downloadedPackBytes.asStateFlow()

    private val _cacheSizeBytes = MutableStateFlow(0L)
    val cacheSizeBytes: StateFlow<Long> = _cacheSizeBytes.asStateFlow()

    private val _cachedClipCount = MutableStateFlow(0)
    val cachedClipCount: StateFlow<Int> = _cachedClipCount.asStateFlow()

    private var downloadJob: Job? = null

    init {
        refreshStorageStats()
        scope.launch { loadManifest() }
    }

    private fun loadManifest() {
        try {
            val raw = appContext.assets.open(MANIFEST_PATH).bufferedReader(Charsets.UTF_8).use { it.readText() }
            parseManifestJson(raw)
            _isLoaded.value = true
            refreshStorageStats()
        } catch (_: Exception) {
            _isLoaded.value = true
        }
    }

    /** Exposed for unit tests using JVM File input. */
    fun loadManifestFromJson(rawJson: String) {
        parseManifestJson(rawJson)
        _isLoaded.value = true
        refreshStorageStats()
    }

    private fun parseManifestJson(rawJson: String) {
        val root = JSONObject(rawJson)
        val srcArr = root.optJSONArray("sources")
        val parsedSources = buildList {
            if (srcArr != null) {
                for (i in 0 until srcArr.length()) {
                    val o = srcArr.optJSONObject(i) ?: continue
                    add(
                        HumanAudioSource(
                            name = o.optString("name"),
                            license = o.optString("license"),
                            attribution = o.optString("attribution"),
                            url = o.optString("url")
                        )
                    )
                }
            }
        }
        _sources.value = parsedSources

        val st = root.optJSONObject("stats")
        if (st != null) {
            fun parseLevelIntMap(key: String): Map<JlptLevel, Int> {
                val obj = st.optJSONObject(key) ?: return emptyMap()
                return JlptLevel.entries.associateWith { obj.optInt(it.name, 0) }
            }
            fun parseLevelLongMap(key: String): Map<JlptLevel, Long> {
                val obj = st.optJSONObject(key) ?: return emptyMap()
                return JlptLevel.entries.associateWith { obj.optLong(it.name, 0L) }
            }
            fun parseStringIntMap(key: String): Map<String, Int> {
                val obj = st.optJSONObject(key) ?: return emptyMap()
                return buildMap {
                    val keys = obj.keys()
                    while (keys.hasNext()) {
                        val k = keys.next()
                        put(k, obj.optInt(k, 0))
                    }
                }
            }
            _stats.value = HumanAudioStats(
                totalVocab = st.optInt("totalVocab", 0),
                vocabWithHumanAudio = st.optInt("vocabWithHumanAudio", 0),
                vocabWithoutHumanAudio = st.optInt("vocabWithoutHumanAudio", 0),
                vocabSentencesWithHumanAudio = st.optInt("vocabSentencesWithHumanAudio", 0),
                joyoTotal = st.optInt("joyoTotal", 0),
                joyoWithExampleVocabAudio = st.optInt("joyoWithExampleVocabAudio", 0),
                distinctSpeakers = st.optInt("distinctSpeakers", 0),
                knownTotalBytes = st.optLong("knownTotalBytes", 0L),
                byLevelMatched = parseLevelIntMap("byLevelMatched"),
                byLevelTotal = parseLevelIntMap("byLevelTotal"),
                byLevelEstimatedBytes = parseLevelLongMap("byLevelEstimatedBytes"),
                bySource = parseStringIntMap("bySource"),
                byFormat = parseStringIntMap("byFormat")
            )
        }

        vocabClipsById.clear()
        val vocabObj = root.optJSONObject("vocab")
        if (vocabObj != null) {
            val keys = vocabObj.keys()
            while (keys.hasNext()) {
                val vid = keys.next()
                val o = vocabObj.optJSONObject(vid) ?: continue
                val url = o.optString("u").trim()
                if (url.isBlank()) continue
                vocabClipsById[vid] = HumanAudioClip(
                    id = vid,
                    url = url,
                    format = o.optString("f", "mp3"),
                    speaker = o.optString("s", "Verified native speaker"),
                    license = o.optString("l", "CC BY-SA 4.0"),
                    source = o.optString("src", ""),
                    matchType = o.optString("mt", ""),
                    sizeBytes = o.optLong("b", 0L),
                    level = o.optString("lvl").takeIf { it.isNotBlank() }?.let { JlptLevel.fromName(it) }
                )
            }
        }

        sentenceClipsByVocabId.clear()
        sentenceClipsByText.clear()
        val sentObj = root.optJSONObject("sentences")
        if (sentObj != null) {
            val keys = sentObj.keys()
            while (keys.hasNext()) {
                val vid = keys.next()
                val o = sentObj.optJSONObject(vid) ?: continue
                val url = o.optString("u").trim()
                val txt = o.optString("txt").trim()
                if (url.isBlank()) continue
                val clip = HumanAudioClip(
                    id = "sent_$vid",
                    url = url,
                    format = o.optString("f", "mp3"),
                    speaker = o.optString("s", "Tatoeba contributor"),
                    license = o.optString("l", "CC BY 2.0 FR"),
                    source = o.optString("src", "Tatoeba Audio Corpus"),
                    matchType = "exact_sentence",
                    sizeBytes = 0L,
                    level = null
                )
                sentenceClipsByVocabId[vid] = clip
                if (txt.isNotBlank()) sentenceClipsByText[txt] = clip
            }
        }
    }

    /** Optional secondary word->vocabId index wired once vocab catalog finishes loading. */
    @Volatile
    private var wordToClipIndex: Map<String, HumanAudioClip> = emptyMap()

    fun indexVocabWords(entries: List<com.example.domain.VocabEntry>) {
        val map = HashMap<String, HumanAudioClip>(vocabClipsById.size * 2)
        entries.forEach { e ->
            val clip = vocabClipsById[e.id] ?: return@forEach
            map.putIfAbsent(e.word, clip)
            map.putIfAbsent(e.reading, clip)
        }
        wordToClipIndex = map
    }

    fun clipForVocab(vocabId: String): HumanAudioClip? = vocabClipsById[vocabId]

    fun clipForSentence(vocabId: String?, sentenceText: String?): HumanAudioClip? {
        if (!vocabId.isNullOrBlank()) {
            sentenceClipsByVocabId[vocabId]?.let { return it }
        }
        if (!sentenceText.isNullOrBlank()) {
            val clean = sentenceText.trim()
            sentenceClipsByText[clean]?.let { return it }
            sentenceClipsByText[clean.trimEnd('。', '.', '!', '?')]?.let { return it }
        }
        return null
    }

    fun clipForText(text: String): HumanAudioClip? {
        val clean = text.substringBefore("/").replace(".", "").replace("　", " ").trim()
        if (clean.isBlank()) return null
        sentenceClipsByText[clean]?.let { return it }
        wordToClipIndex[clean]?.let { return it }
        return null
    }

    fun hasHumanAudioForVocab(vocabId: String): Boolean = vocabClipsById.containsKey(vocabId)

    fun hasHumanAudioForText(text: String): Boolean = clipForText(text) != null

    fun localPackFile(clip: HumanAudioClip): File? {
        val lvl = clip.level ?: return null
        val dir = File(packsRoot, lvl.name)
        val file = File(dir, "${clip.id}.${clip.format}")
        return file.takeIf { it.exists() && it.length() > 128L }
    }

    fun cachedFileFor(clip: HumanAudioClip): File {
        val md = MessageDigest.getInstance("SHA-256")
        val hex = md.digest(clip.url.toByteArray(Charsets.UTF_8)).take(12).joinToString("") { "%02x".format(it) }
        return File(streamCacheDir, "$hex.${clip.format}")
    }

    /** Downloads a single verified clip into cache (streaming cache, LRU trimmed). */
    fun downloadClipToCache(clip: HumanAudioClip): File? {
        val target = cachedFileFor(clip)
        if (target.exists() && target.length() > 128L) {
            target.setLastModified(System.currentTimeMillis())
            return target
        }
        return if (downloadUrlToFile(clip.url, target)) {
            enforceCacheLimit()
            refreshStorageStats()
            target
        } else null
    }

    fun startOfflinePackDownload(level: JlptLevel) {
        if (downloadJob?.isActive == true) return
        val clips = vocabClipsById.values.filter { it.level == level }
        if (clips.isEmpty()) return
        val packDir = File(packsRoot, level.name).apply { mkdirs() }
        downloadJob = scope.launch {
            var done = 0
            var bytes = 0L
            var lastErr: String? = null
            _downloadState.value = AudioPackDownloadState(level, 0, clips.size, 0L, null)
            for (clip in clips) {
                if (!isActive) break
                val dest = File(packDir, "${clip.id}.${clip.format}")
                if (dest.exists() && dest.length() > 128L) {
                    done++
                    bytes += dest.length()
                } else if (downloadUrlToFile(clip.url, dest)) {
                    done++
                    bytes += dest.length()
                } else {
                    lastErr = "Some clips could not be downloaded (check network)."
                }
                if (done % 5 == 0 || done == clips.size) {
                    _downloadState.value = AudioPackDownloadState(level, done, clips.size, bytes, lastErr)
                    refreshStorageStats()
                }
            }
            _downloadState.value = AudioPackDownloadState(null, done, clips.size, bytes, lastErr)
            refreshStorageStats()
        }
    }

    fun cancelDownload() {
        downloadJob?.cancel()
        downloadJob = null
        _downloadState.value = AudioPackDownloadState()
        refreshStorageStats()
    }

    fun deleteOfflinePack(level: JlptLevel) {
        if (_downloadState.value.activeLevel == level) cancelDownload()
        File(packsRoot, level.name).deleteRecursively()
        refreshStorageStats()
    }

    fun clearStreamCache() {
        streamCacheDir.listFiles()?.forEach { it.delete() }
        refreshStorageStats()
    }

    fun refreshStorageStats() {
        val counts = mutableMapOf<JlptLevel, Int>()
        val sizes = mutableMapOf<JlptLevel, Long>()
        JlptLevel.entries.forEach { lvl ->
            val dir = File(packsRoot, lvl.name)
            val files = dir.listFiles().orEmpty().filter { it.isFile && it.length() > 128L }
            counts[lvl] = files.size
            sizes[lvl] = files.sumOf { it.length() }
        }
        _downloadedPackCounts.value = counts
        _downloadedPackBytes.value = sizes

        val cacheFiles = streamCacheDir.listFiles().orEmpty().filter { it.isFile }
        _cachedClipCount.value = cacheFiles.size
        _cacheSizeBytes.value = cacheFiles.sumOf { it.length() }
    }

    private fun enforceCacheLimit(maxBytes: Long = 50L * 1024L * 1024L) {
        val files = streamCacheDir.listFiles().orEmpty().filter { it.isFile }.sortedBy { it.lastModified() }.toMutableList()
        var total = files.sumOf { it.length() }
        while (total > maxBytes && files.isNotEmpty()) {
            val victim = files.removeAt(0)
            total -= victim.length()
            victim.delete()
        }
    }

    private fun downloadUrlToFile(urlStr: String, dest: File): Boolean {
        val tmp = File(dest.parentFile, "${dest.name}.part")
        return try {
            val conn = (URL(urlStr).openConnection() as HttpURLConnection).apply {
                connectTimeout = 10_000
                readTimeout = 15_000
                instanceFollowRedirects = true
                setRequestProperty("User-Agent", "KotoPathAndroid/6.0 (CC-BY-SA human audio client)")
            }
            if (conn.responseCode !in 200..299) {
                conn.disconnect()
                return false
            }
            conn.inputStream.use { input ->
                tmp.outputStream().use { output -> input.copyTo(output) }
            }
            conn.disconnect()
            if (tmp.length() > 128L) {
                tmp.renameTo(dest)
                true
            } else {
                tmp.delete()
                false
            }
        } catch (_: Exception) {
            tmp.delete()
            false
        }
    }

    companion object {
        const val MANIFEST_PATH = "audio/human_audio_manifest.json"
    }
}
