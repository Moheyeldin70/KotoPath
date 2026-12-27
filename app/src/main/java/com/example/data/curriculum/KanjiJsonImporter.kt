package com.example.data.curriculum

import android.content.res.AssetManager
import com.example.domain.ExampleSentence
import com.example.domain.JlptLevel
import com.example.domain.KanjiEntry
import com.example.domain.KanjiStroke
import com.example.domain.MultiText
import com.example.domain.StrokePoint
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/**
 * Loads the complete official 2,136 Jōyō Kanji asset (EDRDG KANJIDIC2 + KRADFILE, CC BY-SA 4.0)
 * and merges it seamlessly with existing curated KanjiSeed entries so ALL canonical IDs,
 * 6-language meanings, mnemonics, and hand-traced stroke polylines are preserved untouched.
 */
object KanjiJsonImporter {

    const val ASSET_PATH = "kanji/joyo_kanji.json"

    data class LoadResult(
        val contentVersion: String,
        val officialJoyoCount: Int,
        val entries: List<KanjiEntry>
    )

    fun loadFromAssets(assetManager: AssetManager, seedEntries: List<KanjiEntry>): LoadResult {
        return try {
            val raw = assetManager.open(ASSET_PATH).bufferedReader(Charsets.UTF_8).use { it.readText() }
            mergeFromJson(raw, seedEntries)
        } catch (_: Exception) {
            LoadResult(
                contentVersion = "seed-only",
                officialJoyoCount = seedEntries.count { it.isJoyo },
                entries = seedEntries
            )
        }
    }

    fun loadFromFile(file: File, seedEntries: List<KanjiEntry>): LoadResult {
        return mergeFromJson(file.readText(Charsets.UTF_8), seedEntries)
    }

    fun mergeFromJson(rawJson: String, seedEntries: List<KanjiEntry>): LoadResult {
        val root = JSONObject(rawJson)
        val version = root.optString("contentVersion", "6.0.0")
        val arr = root.optJSONArray("entries") ?: JSONArray()

        val seedByChar = seedEntries.associateBy { it.character }
        val mergedByChar = LinkedHashMap<String, KanjiEntry>(arr.length() + 300)
        var joyoCount = 0

        for (i in 0 until arr.length()) {
            val o = arr.optJSONObject(i) ?: continue
            val ch = o.optString("character").trim()
            if (ch.isEmpty()) continue
            val existing = seedByChar[ch]
            val id = existing?.id ?: o.optString("id").trim()
            if (id.isEmpty()) continue

            val isJoyo = o.optBoolean("isJoyo", true)
            if (isJoyo) joyoCount++
            val schoolGrade = o.optString("schoolGrade").trim().ifBlank { null }
            val jlptLevel = existing?.jlptLevel ?: JlptLevel.fromName(o.optString("jlptLevel", "BEYOND_N1"))
            val strokeCount = o.optInt("strokeCount", existing?.strokeCount ?: 1).coerceAtLeast(1)
            val radical = o.optString("radical").ifBlank { existing?.radical ?: ch }
            val jsonComponents = parseStringList(o.optJSONArray("components"))
            val components = if (jsonComponents.isNotEmpty()) jsonComponents else (existing?.components ?: listOf(radical))
            val jsonOn = parseStringList(o.optJSONArray("onyomi"))
            val jsonKun = parseStringList(o.optJSONArray("kunyomi"))
            val onyomi = jsonOn.ifEmpty { existing?.onyomi.orEmpty() }
            val kunyomi = jsonKun.ifEmpty { existing?.kunyomi.orEmpty() }

            val meaningsObj = o.optJSONObject("meanings")
            val jEn = meaningsObj?.optString("en").orEmpty()
            val jAr = meaningsObj?.optString("ar").orEmpty()
            val jFr = meaningsObj?.optString("fr").orEmpty()
            val jDe = meaningsObj?.optString("de").orEmpty()
            val jEs = meaningsObj?.optString("es").orEmpty()
            val jZh = meaningsObj?.optString("zh").orEmpty()

            val mergedMeanings = MultiText(
                en = existing?.meanings?.en?.ifBlank { jEn } ?: jEn,
                ar = existing?.meanings?.ar?.ifBlank { jAr } ?: jAr,
                fr = existing?.meanings?.fr?.ifBlank { jFr } ?: jFr,
                de = existing?.meanings?.de?.ifBlank { jDe } ?: jDe,
                es = existing?.meanings?.es?.ifBlank { jEs } ?: jEs,
                zh = existing?.meanings?.zh?.ifBlank { jZh } ?: jZh
            )

            val jsonVocabLinks = parseStringList(o.optJSONArray("exampleVocabIds"))
            val mergedVocabLinks = (existing?.exampleVocabIds.orEmpty() + jsonVocabLinks).distinct()
            val relatedKanji = parseStringList(o.optJSONArray("relatedKanji"))
            val freqRank = if (o.has("frequencyRank") && !o.isNull("frequencyRank")) o.optInt("frequencyRank") else null

            val mergedEntry = if (existing != null) {
                existing.copy(
                    meanings = mergedMeanings,
                    onyomi = onyomi,
                    kunyomi = kunyomi,
                    strokeCount = strokeCount,
                    radical = radical,
                    components = components,
                    exampleVocabIds = mergedVocabLinks,
                    isJoyo = isJoyo,
                    schoolGrade = schoolGrade,
                    jlptEstimated = true,
                    relatedKanji = relatedKanji,
                    frequencyRank = freqRank,
                    hasHandTracedStrokes = existing.strokes.isNotEmpty()
                )
            } else {
                val primaryReading = kunyomi.firstOrNull()?.replace(".", "")?.replace("-", "")
                    ?: onyomi.firstOrNull()
                    ?: ch
                val primaryMeaning = jEn.substringBefore(";").trim().ifBlank { ch }
                KanjiEntry(
                    id = id,
                    character = ch,
                    meanings = mergedMeanings,
                    onyomi = onyomi,
                    kunyomi = kunyomi,
                    strokeCount = strokeCount,
                    radical = radical,
                    components = components,
                    jlptLevel = jlptLevel,
                    mnemonic = MultiText(
                        en = "Radical: $radical · Components: ${components.joinToString(" + ")} · $strokeCount strokes.",
                        ar = "الجذر: $radical · المكوّنات: ${components.joinToString(" + ")} · $strokeCount خطاً.",
                        fr = "Clé : $radical · Composants : ${components.joinToString(" + ")} · $strokeCount traits.",
                        de = "Radikal: $radical · Teile: ${components.joinToString(" + ")} · $strokeCount Striche.",
                        es = "Radical: $radical · Componentes: ${components.joinToString(" + ")} · $strokeCount trazos.",
                        zh = "部首：$radical · 部件：${components.joinToString(" + ")} · ${strokeCount}画。"
                    ),
                    commonConfusions = emptyList(),
                    exampleVocabIds = mergedVocabLinks,
                    exampleSentence = ExampleSentence(
                        japanese = "漢字「$ch」は常用漢字です。",
                        furigana = "漢字[かんじ]「$ch」は常用漢字[じょうようかんじ]です。",
                        romaji = "",
                        translations = MultiText(
                            en = "The character 「$ch」 ($primaryMeaning, reading: $primaryReading) is an official Jōyō Kanji.",
                            ar = "",
                            fr = "",
                            de = "",
                            es = "",
                            zh = ""
                        )
                    ),
                    strokes = buildSchematicGuideStrokes(strokeCount),
                    isJoyo = isJoyo,
                    schoolGrade = schoolGrade,
                    jlptEstimated = true,
                    relatedKanji = relatedKanji,
                    frequencyRank = freqRank,
                    hasHandTracedStrokes = false
                )
            }
            mergedByChar[ch] = mergedEntry
        }

        // Preserve any existing non-Jōyō (Hyōgai) KanjiSeed entries untouched
        seedEntries.forEach { seed ->
            if (seed.character !in mergedByChar) {
                mergedByChar[seed.character] = seed.copy(
                    isJoyo = false,
                    schoolGrade = null,
                    jlptEstimated = true,
                    hasHandTracedStrokes = seed.strokes.isNotEmpty()
                )
            }
        }

        val sorted = mergedByChar.values.sortedWith(
            compareBy(
                { !it.isJoyo },
                { gradeSortKey(it.schoolGrade) },
                { it.jlptLevel.rank },
                { it.frequencyRank ?: Int.MAX_VALUE },
                { it.id }
            )
        )
        return LoadResult(
            contentVersion = version,
            officialJoyoCount = joyoCount,
            entries = sorted
        )
    }

    private fun gradeSortKey(grade: String?): Int = when (grade) {
        "1" -> 1
        "2" -> 2
        "3" -> 3
        "4" -> 4
        "5" -> 5
        "6" -> 6
        "S" -> 7
        else -> 8
    }

    private fun parseStringList(arr: JSONArray?): List<String> {
        if (arr == null) return emptyList()
        return buildList {
            for (i in 0 until arr.length()) {
                val v = arr.optString(i).trim()
                if (v.isNotEmpty()) add(v)
            }
        }
    }

    /**
     * Generates clean schematic practice lines matching the exact official stroke count
     * for newly added Jōyō Kanji without hand-traced calligraphic polylines.
     */
    private fun buildSchematicGuideStrokes(strokeCount: Int): List<KanjiStroke> {
        val count = strokeCount.coerceIn(1, 30)
        return List(count) { idx ->
            val y = 0.16f + (0.68f * idx / count.coerceAtLeast(1))
            KanjiStroke(listOf(StrokePoint(0.22f, y), StrokePoint(0.78f, y)))
        }
    }
}
