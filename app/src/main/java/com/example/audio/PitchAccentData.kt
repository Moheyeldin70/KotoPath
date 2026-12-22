package com.example.audio

/**
 * Reliable Tokyo Standard Japanese pitch-accent reference for curated vocabulary
 * and reading-change examples for kanji.
 *
 * Downstep numbering follows standard NHK / OJAD convention:
 * - 0 = Heiban (平板): L-H-H-... (stays high even on following particle)
 * - 1 = Atamadaka (頭高): H-L-L-... (drops after mora 1)
 * - 2..N-1 = Nakadaka (中高): L-H-...-L (drops after mora n)
 * - N = Odaka (尾高): L-H-...-H (drops before following particle)
 */
enum class PitchPatternType(val label: String, val jpLabel: String, val description: String) {
    HEIBAN("Heiban", "平板", "Flat — starts low, rises, stays high into the particle."),
    ATAMADAKA("Atamadaka", "頭高", "Head-high — starts high on mora 1, then drops."),
    NAKADAKA("Nakadaka", "中高", "Mid-high — rises after mora 1, drops inside the word."),
    ODAKA("Odaka", "尾高", "Tail-high — rises to the end, then drops on the particle.")
}

data class PitchAccentInfo(
    val downstep: Int,
    val reading: String,
    val patternType: PitchPatternType,
    val morae: List<String>,
    val highPattern: List<Boolean>, // size = morae.size (true = High, false = Low)
    val particleDrops: Boolean
)

data class KanjiReadingExample(
    val word: String,
    val reading: String,
    val meaning: String,
    val readingType: String // "Onyomi" or "Kunyomi"
)

object PitchAccentData {

    private val smallKana = setOf(
        'ゃ', 'ゅ', 'ょ', 'ぁ', 'ぃ', 'ぅ', 'ぇ', 'ぉ', 'ゎ',
        'ャ', 'ュ', 'ョ', 'ァ', 'ィ', 'ゥ', 'ェ', 'ォ', 'ヮ'
    )

    /** Splits a kana reading into accurate Japanese morae (combining palatalized digraphs). */
    fun splitMorae(kana: String): List<String> {
        val clean = kana.substringBefore("/").substringBefore(" ").replace(".", "").trim()
        val out = mutableListOf<String>()
        var i = 0
        while (i < clean.length) {
            val ch = clean[i]
            if (i + 1 < clean.length && clean[i + 1] in smallKana) {
                out.add("$ch${clean[i + 1]}")
                i += 2
            } else {
                out.add(ch.toString())
                i++
            }
        }
        return out
    }

    /** Generates Tokyo standard H/L contour array from mora count and downstep index. */
    fun buildContour(moraCount: Int, downstep: Int): Pair<List<Boolean>, Boolean> {
        if (moraCount <= 0) return emptyList<Boolean>() to false
        if (moraCount == 1) {
            return if (downstep == 1) listOf(true) to true else listOf(false) to false
        }
        return when {
            downstep <= 0 -> {
                // Heiban: L H H H ... (particle stays H)
                val highs = List(moraCount) { idx -> idx >= 1 }
                highs to false
            }
            downstep == 1 -> {
                // Atamadaka: H L L L ... (particle stays L)
                val highs = List(moraCount) { idx -> idx == 0 }
                highs to false
            }
            downstep >= moraCount -> {
                // Odaka: L H H ... H (particle drops to L)
                val highs = List(moraCount) { idx -> idx >= 1 }
                highs to true
            }
            else -> {
                // Nakadaka: L H .. H (up to downstep-1) L ... L
                val highs = List(moraCount) { idx -> idx in 1 until downstep }
                highs to false
            }
        }
    }

    fun classifyPattern(moraCount: Int, downstep: Int): PitchPatternType = when {
        downstep <= 0 -> PitchPatternType.HEIBAN
        downstep == 1 -> PitchPatternType.ATAMADAKA
        downstep >= moraCount -> PitchPatternType.ODAKA
        else -> PitchPatternType.NAKADAKA
    }

    private fun info(reading: String, downstep: Int): PitchAccentInfo {
        val morae = splitMorae(reading)
        val (highs, drops) = buildContour(morae.size, downstep)
        val type = classifyPattern(morae.size, downstep)
        return PitchAccentInfo(
            downstep = downstep,
            reading = reading,
            patternType = type,
            morae = morae,
            highPattern = highs,
            particleDrops = drops
        )
    }

    /**
     * Verified standard Tokyo pitch-accent downsteps for the bundled vocabulary.
     * Unlisted entries intentionally return null rather than guessing accent data.
     */
    private val byVocabId: Map<String, PitchAccentInfo> = mapOf(
        // N5
        "v_n5_001" to info("たべる", 2),       // たベる [2] Nakadaka
        "v_n5_002" to info("のむ", 1),         // ノむ [1] Atamadaka
        "v_n5_003" to info("いく", 0),         // いク [0] Heiban
        "v_n5_004" to info("みず", 0),         // みズ [0] Heiban
        "v_n5_005" to info("ひ", 0),           // ひ [0] Heiban (ひが -> L-H)
        "v_n5_006" to info("ひと", 0),         // ひト [0] Heiban
        "v_n5_007" to info("やま", 2),         // やマ [2] Odaka (やまが -> L-H-L)
        "v_n5_008" to info("べんきょう", 0),   // べンキョウ [0] Heiban
        "v_n5_009" to info("せんせい", 3),     // せンセい [3] Nakadaka
        "v_n5_010" to info("えき", 1),         // エき [1] Atamadaka
        "v_n5_011" to info("ほん", 1),         // ホん [1] Atamadaka
        "v_n5_012" to info("じかん", 0),       // じカン [0] Heiban
        // N4
        "v_n4_001" to info("けいけん", 0),     // けイケン [0] Heiban
        "v_n4_002" to info("やくそく", 0),     // やクソク [0] Heiban
        "v_n4_003" to info("じゅんび", 1),     // ジュんび [1] Atamadaka
        "v_n4_004" to info("しゅうかん", 0),   // しュウカン [0] Heiban
        "v_n4_005" to info("とくべつ", 0),     // とクベツ [0] Heiban
        "v_n4_006" to info("そうだん", 0),     // そウダン [0] Heiban
        "v_n4_007" to info("つづける", 0),     // つヅケル [0] Heiban
        "v_n4_008" to info("せつめい", 0),     // せツメイ [0] Heiban
        // N3
        "v_n3_001" to info("えいきょう", 0),   // えイキョウ [0] Heiban
        "v_n3_002" to info("かくにん", 0),     // かクニン [0] Heiban
        "v_n3_003" to info("もくてき", 0),     // もクテキ [0] Heiban
        "v_n3_004" to info("いんしょう", 0),   // いンショウ [0] Heiban
        "v_n3_005" to info("しゅうちゅう", 0), // しュウチュウ [0] Heiban
        "v_n3_006" to info("ひょうげん", 3),   // ひョウゲん [3] Nakadaka
        // N2
        "v_n2_001" to info("いじ", 1),         // イじ [1] Atamadaka
        "v_n2_002" to info("けいこう", 0),     // けイコウ [0] Heiban
        "v_n2_003" to info("はあく", 0),       // はアク [0] Heiban
        "v_n2_004" to info("だきょう", 0),     // だキョウ [0] Heiban
        "v_n2_005" to info("はいりょ", 1),     // ハいりょ [1] Atamadaka
        "v_n2_006" to info("くふう", 0),       // くフウ [0] Heiban
        // N1
        "v_n1_001" to info("けんちょ", 1),     // ケんちょ [1] Atamadaka
        "v_n1_002" to info("だいごみ", 3),     // だイゴみ [3] Nakadaka
        "v_n1_004" to info("ふっしょく", 0),   // ふッショク [0] Heiban
        // Beyond N1
        "v_n1p_001" to info("こもれび", 0),    // こモレビ [0] Heiban
        "v_n1p_004" to info("そんたく", 0)     // そンタク [0] Heiban
    )

    fun forVocab(id: String): PitchAccentInfo? = byVocabId[id]

    /**
     * Real vocabulary examples illustrating how each Kanji's Onyomi and Kunyomi
     * readings change in natural spoken Japanese.
     */
    val kanjiReadingExamples: Map<String, List<KanjiReadingExample>> = mapOf(
        "k_n5_001" to listOf(
            KanjiReadingExample("日本", "にほん", "Japan", "Onyomi"),
            KanjiReadingExample("毎日", "まいにち", "every day", "Onyomi"),
            KanjiReadingExample("休日", "きゅうじつ", "holiday", "Onyomi"),
            KanjiReadingExample("日曜日", "にちようび", "Sunday", "Kunyomi + Onyomi")
        ),
        "k_n5_002" to listOf(
            KanjiReadingExample("水曜日", "すいようび", "Wednesday", "Onyomi"),
            KanjiReadingExample("水泳", "すいえい", "swimming", "Onyomi"),
            KanjiReadingExample("水", "みず", "water", "Kunyomi")
        ),
        "k_n5_003" to listOf(
            KanjiReadingExample("富士山", "ふじさん", "Mt. Fuji", "Onyomi"),
            KanjiReadingExample("登山", "とざん", "mountain climbing", "Onyomi (rendaku)"),
            KanjiReadingExample("山", "やま", "mountain", "Kunyomi")
        ),
        "k_n5_004" to listOf(
            KanjiReadingExample("日本人", "にほんじん", "Japanese person", "Onyomi"),
            KanjiReadingExample("三人", "さんにん", "three people", "Onyomi"),
            KanjiReadingExample("人", "ひと", "person", "Kunyomi")
        ),
        "k_n5_005" to listOf(
            KanjiReadingExample("旅行", "りょこう", "travel", "Onyomi"),
            KanjiReadingExample("銀行", "ぎんこう", "bank", "Onyomi"),
            KanjiReadingExample("行く", "いく", "to go", "Kunyomi"),
            KanjiReadingExample("行う", "おこなう", "to carry out", "Kunyomi")
        )
    )

    fun readingExamplesFor(kanjiId: String, onyomi: List<String>, kunyomi: List<String>): List<KanjiReadingExample> {
        return kanjiReadingExamples[kanjiId] ?: buildList {
            onyomi.firstOrNull()?.let { add(KanjiReadingExample(it, it, "Onyomi reading", "Onyomi")) }
            kunyomi.firstOrNull()?.replace(".", "")?.let { add(KanjiReadingExample(it, it, "Kunyomi reading", "Kunyomi")) }
        }
    }
}
