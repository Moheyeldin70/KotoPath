package com.example.data.curriculum

import android.content.res.AssetManager
import com.example.domain.ExampleSentence
import com.example.domain.JlptLevel
import com.example.domain.MultiText
import com.example.domain.VocabEntry
import com.example.domain.VocabVerificationStatus
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Reusable versioned JSON importer & codec for KotoPath's vocabulary catalog.
 * Uses org.json (no extra dependencies) and works identically on Android, Robolectric, and JVM tests.
 */
object VocabJsonImporter {

    const val ASSETS_DIR = "vocab"
    const val MANIFEST_FILE = "manifest.json"
    const val DEFAULT_CONTENT_VERSION = "2.0.0"

    data class LoadResult(
        val contentVersion: String,
        val schemaVersion: Int,
        val entries: List<VocabEntry>,
        val skippedCount: Int,
        val warnings: List<String>
    )

    data class PackParseResult(
        val contentVersion: String,
        val entries: List<VocabEntry>,
        val skippedCount: Int,
        val warnings: List<String>
    )

    fun readManifestVersion(assetManager: AssetManager): String = try {
        val text = assetManager.open("$ASSETS_DIR/$MANIFEST_FILE").bufferedReader(Charsets.UTF_8).use { it.readText() }
        JSONObject(text).optString("contentVersion", DEFAULT_CONTENT_VERSION).ifBlank { DEFAULT_CONTENT_VERSION }
    } catch (_: Exception) {
        DEFAULT_CONTENT_VERSION
    }

    fun loadFromAssets(assetManager: AssetManager): LoadResult {
        val warnings = mutableListOf<String>()
        val manifestText = assetManager.open("$ASSETS_DIR/$MANIFEST_FILE")
            .bufferedReader(Charsets.UTF_8).use { it.readText() }
        val manifest = JSONObject(manifestText)
        val contentVersion = manifest.optString("contentVersion", DEFAULT_CONTENT_VERSION)
        val schemaVersion = manifest.optInt("schemaVersion", 1)
        val packsArray = manifest.optJSONArray("packs") ?: JSONArray()

        val allEntries = mutableListOf<VocabEntry>()
        val seenIds = mutableSetOf<String>()
        var skipped = 0

        for (i in 0 until packsArray.length()) {
            val packName = packsArray.optString(i).trim()
            if (packName.isBlank()) continue
            try {
                val raw = assetManager.open("$ASSETS_DIR/$packName")
                    .bufferedReader(Charsets.UTF_8).use { it.readText() }
                val parsed = parsePackJson(raw)
                skipped += parsed.skippedCount
                warnings.addAll(parsed.warnings)
                parsed.entries.forEach { entry ->
                    if (seenIds.add(entry.id)) {
                        allEntries.add(entry)
                    } else {
                        skipped++
                        warnings.add("Skipped duplicate id '${entry.id}' in $packName")
                    }
                }
            } catch (e: Exception) {
                warnings.add("Failed to load pack '$packName': ${e.message}")
            }
        }

        return LoadResult(
            contentVersion = contentVersion,
            schemaVersion = schemaVersion,
            entries = allEntries.sortedWith(compareBy({ it.jlptLevel.rank }, { it.id })),
            skippedCount = skipped,
            warnings = warnings
        )
    }

    fun loadFromDirectory(dir: File): LoadResult {
        val warnings = mutableListOf<String>()
        val manifestFile = File(dir, MANIFEST_FILE)
        val manifest = JSONObject(manifestFile.readText(Charsets.UTF_8))
        val contentVersion = manifest.optString("contentVersion", DEFAULT_CONTENT_VERSION)
        val schemaVersion = manifest.optInt("schemaVersion", 1)
        val packsArray = manifest.optJSONArray("packs") ?: JSONArray()

        val allEntries = mutableListOf<VocabEntry>()
        val seenIds = mutableSetOf<String>()
        var skipped = 0

        for (i in 0 until packsArray.length()) {
            val packName = packsArray.optString(i).trim()
            if (packName.isBlank()) continue
            val packFile = File(dir, packName)
            if (!packFile.exists()) {
                warnings.add("Missing pack file '$packName'")
                continue
            }
            val parsed = parsePackJson(packFile.readText(Charsets.UTF_8))
            skipped += parsed.skippedCount
            warnings.addAll(parsed.warnings)
            parsed.entries.forEach { entry ->
                if (seenIds.add(entry.id)) {
                    allEntries.add(entry)
                } else {
                    skipped++
                    warnings.add("Skipped duplicate id '${entry.id}' in $packName")
                }
            }
        }

        return LoadResult(
            contentVersion = contentVersion,
            schemaVersion = schemaVersion,
            entries = allEntries.sortedWith(compareBy({ it.jlptLevel.rank }, { it.id })),
            skippedCount = skipped,
            warnings = warnings
        )
    }

    /**
     * Parses either a KotoPath pack object `{ "contentVersion": "...", "entries": [...] }`
     * or a raw JSON array `[ { ... }, ... ]`. Malformed rows are skipped safely.
     */
    fun parsePackJson(rawJson: String, defaultLevel: JlptLevel? = null): PackParseResult {
        val trimmed = rawJson.trim()
        val warnings = mutableListOf<String>()
        var contentVersion = DEFAULT_CONTENT_VERSION
        val array: JSONArray = if (trimmed.startsWith("[")) {
            JSONArray(trimmed)
        } else {
            val root = JSONObject(trimmed)
            contentVersion = root.optString("contentVersion", DEFAULT_CONTENT_VERSION)
            root.optJSONArray("entries") ?: JSONArray()
        }

        val entries = mutableListOf<VocabEntry>()
        var skipped = 0
        for (i in 0 until array.length()) {
            val obj = array.optJSONObject(i)
            if (obj == null) {
                skipped++
                warnings.add("Row $i is not a JSON object")
                continue
            }
            val entry = parseEntryObject(obj, defaultLevel)
            if (entry != null) {
                entries.add(entry)
            } else {
                skipped++
                warnings.add("Skipped invalid entry at index $i")
            }
        }

        return PackParseResult(
            contentVersion = contentVersion,
            entries = entries,
            skippedCount = skipped,
            warnings = warnings
        )
    }

    fun decodeEntryJson(rawJson: String): VocabEntry? = try {
        parseEntryObject(JSONObject(rawJson))
    } catch (_: Exception) {
        null
    }

    fun encodeEntryJson(e: VocabEntry): String {
        val o = JSONObject().apply {
            put("id", e.id)
            put("word", e.word)
            put("kanjiSpelling", e.kanjiSpelling)
            put("reading", e.reading)
            if (!e.katakanaSpelling.isNullOrBlank()) put("katakanaSpelling", e.katakanaSpelling)
            put("furigana", e.furigana)
            put("romaji", e.romaji)
            put("meanings", encodeMultiText(e.meanings))
            put("partOfSpeech", e.partOfSpeech)
            put("jlptLevel", e.jlptLevel.name)
            put("difficulty", e.difficulty)
            put("topic", e.topic)
            put("categories", JSONArray(e.allCategories))
            put("subcategories", JSONArray(e.subcategories))
            put("example", encodeExample(e.example))
            if (e.additionalExamples.isNotEmpty()) {
                put("additionalExamples", JSONArray().apply {
                    e.additionalExamples.forEach { put(encodeExample(it)) }
                })
            }
            put("relatedWords", JSONArray(e.relatedWords))
            put("synonyms", JSONArray(e.synonyms))
            put("antonyms", JSONArray(e.antonyms))
            put("collocations", JSONArray(e.collocations))
            put("usageNote", encodeMultiText(e.usageNote))
            put("mnemonic", e.mnemonic)
            put("commonMistake", e.commonMistake)
            put("kanjiIds", JSONArray(e.kanjiIds))
            put("tags", JSONArray(e.tags))
            if (!e.audioUrl.isNullOrBlank()) put("audioUrl", e.audioUrl)
            put("jlptEstimated", e.jlptEstimated)
            put("verificationStatus", e.verificationStatus.name)
        }
        return o.toString()
    }

    private fun parseEntryObject(o: JSONObject, defaultLevel: JlptLevel? = null): VocabEntry? {
        val id = o.optString("id").trim()
        val word = o.optString("word").trim()
        val reading = o.optString("reading").trim()
        if (id.isBlank() || word.isBlank() || reading.isBlank()) return null

        val meanings = parseMultiText(o.optJSONObject("meanings"))
        if (meanings.en.isBlank()) return null

        val jlptRaw = o.optString("jlptLevel").trim()
        val jlptLevel = if (jlptRaw.isBlank()) {
            defaultLevel ?: JlptLevel.N5
        } else {
            JlptLevel.fromName(jlptRaw)
        }

        val topic = o.optString("topic").trim().ifBlank { "General" }
        val categories = parseStringList(o.optJSONArray("categories")).ifEmpty { listOf(topic) }.distinct()
        val exampleObj = o.optJSONObject("example") ?: return null
        val example = parseExample(exampleObj) ?: return null

        val extraArr = o.optJSONArray("additionalExamples")
        val additionalExamples = buildList {
            if (extraArr != null) {
                for (j in 0 until extraArr.length()) {
                    extraArr.optJSONObject(j)?.let { exObj ->
                        parseExample(exObj)?.let { add(it) }
                    }
                }
            }
        }

        val katakana = o.optString("katakanaSpelling").trim().ifBlank { null }
        val audioUrl = o.optString("audioUrl").trim().ifBlank { null }
        val defaultDiff = when (jlptLevel) {
            JlptLevel.N5 -> 1
            JlptLevel.N4 -> 2
            JlptLevel.N3 -> 3
            JlptLevel.N2 -> 4
            JlptLevel.N1, JlptLevel.BEYOND_N1 -> 5
        }

        val rawStatus = o.optString("verificationStatus").trim()
        val verificationStatus = if (rawStatus.isBlank()) {
            val allMeaningsPresent = listOf(meanings.en, meanings.ar, meanings.fr, meanings.de, meanings.es, meanings.zh)
                .all { it.isNotBlank() }
            if (allMeaningsPresent) VocabVerificationStatus.VERIFIED else VocabVerificationStatus.PARTIAL
        } else {
            VocabVerificationStatus.fromName(rawStatus)
        }

        return VocabEntry(
            id = id,
            word = word,
            reading = reading,
            furigana = o.optString("furigana").ifBlank { word },
            romaji = o.optString("romaji").ifBlank { reading },
            meanings = meanings,
            partOfSpeech = o.optString("partOfSpeech").ifBlank { "Noun" },
            jlptLevel = jlptLevel,
            topic = topic,
            example = example,
            relatedWords = parseStringList(o.optJSONArray("relatedWords")),
            synonyms = parseStringList(o.optJSONArray("synonyms")),
            antonyms = parseStringList(o.optJSONArray("antonyms")),
            collocations = parseStringList(o.optJSONArray("collocations")),
            usageNote = parseMultiText(o.optJSONObject("usageNote")),
            mnemonic = o.optString("mnemonic"),
            commonMistake = o.optString("commonMistake"),
            kanjiIds = parseStringList(o.optJSONArray("kanjiIds")),
            tags = parseStringList(o.optJSONArray("tags")),
            kanjiSpelling = o.optString("kanjiSpelling").ifBlank { word },
            katakanaSpelling = katakana,
            difficulty = o.optInt("difficulty", defaultDiff).coerceIn(1, 5),
            categories = categories,
            subcategories = parseStringList(o.optJSONArray("subcategories")),
            additionalExamples = additionalExamples,
            audioUrl = audioUrl,
            jlptEstimated = o.optBoolean("jlptEstimated", false),
            verificationStatus = verificationStatus
        )
    }

    private fun parseMultiText(o: JSONObject?): MultiText = if (o == null) {
        MultiText("", "", "", "", "", "")
    } else {
        MultiText(
            en = o.optString("en"),
            ar = o.optString("ar"),
            fr = o.optString("fr"),
            de = o.optString("de"),
            es = o.optString("es"),
            zh = o.optString("zh")
        )
    }

    private fun encodeMultiText(m: MultiText): JSONObject = JSONObject().apply {
        put("en", m.en)
        put("ar", m.ar)
        put("fr", m.fr)
        put("de", m.de)
        put("es", m.es)
        put("zh", m.zh)
    }

    private fun parseExample(o: JSONObject): ExampleSentence? {
        val jp = o.optString("japanese").trim()
        if (jp.isBlank()) return null
        return ExampleSentence(
            japanese = jp,
            furigana = o.optString("furigana").ifBlank { jp },
            romaji = o.optString("romaji"),
            translations = parseMultiText(o.optJSONObject("translations"))
        )
    }

    private fun encodeExample(ex: ExampleSentence): JSONObject = JSONObject().apply {
        put("japanese", ex.japanese)
        put("furigana", ex.furigana)
        put("romaji", ex.romaji)
        put("translations", encodeMultiText(ex.translations))
    }

    private fun parseStringList(arr: JSONArray?): List<String> {
        if (arr == null) return emptyList()
        val out = mutableListOf<String>()
        for (i in 0 until arr.length()) {
            val s = arr.optString(i).trim()
            if (s.isNotBlank()) out.add(s)
        }
        return out
    }
}
