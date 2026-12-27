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
        "v_n5_013" to info("こんにちは", 5),   // こンニチワ [5] Odaka
        "v_n5_014" to info("おはよう", 0),     // おハヨウ [0] Heiban
        "v_n5_015" to info("こんばんは", 5),   // こンバンワ [5] Odaka
        "v_n5_016" to info("ありがとう", 2),   // あリがとう [2] Nakadaka
        "v_n5_017" to info("すみません", 4),   // すミマセん [4] Nakadaka
        "v_n5_024" to info("きょう", 1),       // キョウ [1] Atamadaka
        "v_n5_025" to info("きのう", 2),       // きノう [2] Nakadaka
        "v_n5_026" to info("あした", 3),       // あシタ [3] Odaka
        "v_n5_027" to info("げつようび", 3),   // げツヨうび [3] Nakadaka
        "v_n5_028" to info("にちようび", 3),   // にチヨうび [3] Nakadaka
        "v_n5_030" to info("かぞく", 1),       // カぞく [1] Atamadaka
        // N4
        "v_n4_001" to info("けいけん", 0),     // けイケン [0] Heiban
        "v_n4_002" to info("やくそく", 0),     // やクソク [0] Heiban
        "v_n4_003" to info("じゅんび", 1),     // ジュんび [1] Atamadaka
        "v_n4_004" to info("しゅうかん", 0),   // しュウカン [0] Heiban
        "v_n4_005" to info("とくべつ", 0),     // とクベツ [0] Heiban
        "v_n4_006" to info("そうだん", 0),     // そウダン [0] Heiban
        "v_n4_007" to info("つづける", 0),     // つヅケル [0] Heiban
        "v_n4_008" to info("せつめい", 0),     // せツメイ [0] Heiban
        "v_n4_012" to info("よやく", 0),       // よヤク [0] Heiban
        "v_n4_013" to info("ちゅうもん", 0),   // ちュウモン [0] Heiban
        "v_n4_014" to info("ねだん", 0),       // ねダン [0] Heiban
        "v_n4_016" to info("あんぜん", 0),     // あンゼン [0] Heiban
        "v_n4_017" to info("きけん", 0),       // きケン [0] Heiban
        "v_n4_022" to info("けっこん", 0),     // けッコン [0] Heiban
        "v_n4_023" to info("きもち", 0),       // きモチ [0] Heiban
        "v_n4_026" to info("ていねい", 1),     // テいねい [1] Atamadaka
        "v_n4_029" to info("れんらく", 0),     // れンラク [0] Heiban
        // N3
        "v_n3_001" to info("えいきょう", 0),   // えイキョウ [0] Heiban
        "v_n3_002" to info("かくにん", 0),     // かクニン [0] Heiban
        "v_n3_003" to info("もくてき", 0),     // もクテキ [0] Heiban
        "v_n3_004" to info("いんしょう", 0),   // いンショウ [0] Heiban
        "v_n3_005" to info("しゅうちゅう", 0), // しュウチュウ [0] Heiban
        "v_n3_006" to info("ひょうげん", 3),   // ひョウゲん [3] Nakadaka
        "v_n3_007" to info("かいはつ", 0),     // かイハツ [0] Heiban
        "v_n3_009" to info("かんきょう", 0),   // かンキョウ [0] Heiban
        "v_n3_010" to info("けんきゅう", 0),   // けンキュウ [0] Heiban
        "v_n3_015" to info("じょうほう", 0),   // じョウホウ [0] Heiban
        "v_n3_016" to info("けんこう", 0),     // けンコウ [0] Heiban
        "v_n3_019" to info("かんしゃ", 1),     // カんしゃ [1] Atamadaka
        "v_n3_021" to info("せきにん", 0),     // せキニン [0] Heiban
        "v_n3_030" to info("どりょく", 1),     // ドりょく [1] Atamadaka
        // N2
        "v_n2_001" to info("いじ", 1),         // イじ [1] Atamadaka
        "v_n2_002" to info("けいこう", 0),     // けイコウ [0] Heiban
        "v_n2_003" to info("はあく", 0),       // はアク [0] Heiban
        "v_n2_004" to info("だきょう", 0),     // だキョウ [0] Heiban
        "v_n2_005" to info("はいりょ", 1),     // ハいりょ [1] Atamadaka
        "v_n2_006" to info("くふう", 0),       // くフウ [0] Heiban
        "v_n2_011" to info("ふきゅう", 0),     // ふキュウ [0] Heiban
        "v_n2_014" to info("じゅうし", 1),     // ジュうし [1] Atamadaka
        "v_n2_017" to info("たいおう", 0),     // たイオウ [0] Heiban
        // N1
        "v_n1_001" to info("けんちょ", 1),     // ケんちょ [1] Atamadaka
        "v_n1_002" to info("だいごみ", 3),     // だイゴみ [3] Nakadaka
        "v_n1_004" to info("ふっしょく", 0),   // ふッショク [0] Heiban
        "v_n1_012" to info("ふかん", 0),       // ふカン [0] Heiban
        "v_n1_015" to info("せんれん", 0),     // せンレン [0] Heiban
        // Beyond N1
        "v_n1p_001" to info("こもれび", 0),    // こモレビ [0] Heiban
        "v_n1p_004" to info("そんたく", 0),    // そンタク [0] Heiban
        "v_n1p_007" to info("ふぜい", 1),      // フぜい [1] Atamadaka
        "v_n1p_010" to info("ほんね", 0)       // ほンネ [0] Heiban
    )

    val curatedEntryCount: Int get() = byVocabId.size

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
        ),
        "k_n5_006" to listOf(
            KanjiReadingExample("学校", "がっこう", "school", "Onyomi"),
            KanjiReadingExample("大学", "だいがく", "university", "Onyomi"),
            KanjiReadingExample("学ぶ", "まなぶ", "to learn", "Kunyomi")
        ),
        "k_n5_007" to listOf(
            KanjiReadingExample("先生", "せんせい", "teacher", "Onyomi"),
            KanjiReadingExample("先週", "せんしゅう", "last week", "Onyomi"),
            KanjiReadingExample("先に", "さきに", "ahead / first", "Kunyomi")
        ),
        "k_n5_008" to listOf(
            KanjiReadingExample("食事", "しょくじ", "meal", "Onyomi"),
            KanjiReadingExample("食堂", "しょくどう", "cafeteria", "Onyomi"),
            KanjiReadingExample("食べる", "たべる", "to eat", "Kunyomi")
        ),
        "k_n5_009" to listOf(
            KanjiReadingExample("本", "ほん", "book", "Onyomi"),
            KanjiReadingExample("本当", "ほんとう", "really / truth", "Onyomi"),
            KanjiReadingExample("山本", "やまもと", "Yamamoto (surname)", "Kunyomi")
        ),
        "k_n5_010" to listOf(
            KanjiReadingExample("安心", "あんしん", "relief", "Onyomi"),
            KanjiReadingExample("中心", "ちゅうしん", "center", "Onyomi"),
            KanjiReadingExample("心", "こころ", "heart / mind", "Kunyomi")
        ),
        "k_n4_001" to listOf(
            KanjiReadingExample("協力", "きょうりょく", "cooperation", "Onyomi"),
            KanjiReadingExample("実力", "じつりょく", "real ability", "Onyomi"),
            KanjiReadingExample("力", "ちから", "strength / power", "Kunyomi")
        ),
        "k_n4_002" to listOf(
            KanjiReadingExample("目的", "もくてき", "purpose", "Onyomi"),
            KanjiReadingExample("目標", "もくひょう", "goal / target", "Onyomi"),
            KanjiReadingExample("目", "め", "eye", "Kunyomi")
        )
    )

    fun readingExamplesFor(kanjiId: String, onyomi: List<String>, kunyomi: List<String>): List<KanjiReadingExample> {
        return kanjiReadingExamples[kanjiId] ?: buildList {
            onyomi.firstOrNull()?.let { add(KanjiReadingExample(it, it, "Onyomi reading", "Onyomi")) }
            kunyomi.firstOrNull()?.replace(".", "")?.let { add(KanjiReadingExample(it, it, "Kunyomi reading", "Kunyomi")) }
        }
    }

    data class PitchMinimalPairWord(
        val kanji: String,
        val reading: String,
        val meaning: String,
        val carrierSentence: String,
        val pitch: PitchAccentInfo
    )

    data class PitchMinimalPair(
        val id: String,
        val reading: String,
        val note: String,
        val first: PitchMinimalPairWord,
        val second: PitchMinimalPairWord
    )

    /**
     * Verified Tokyo standard minimal pairs (NHK Accent Dictionary / OJAD convention).
     * Each pair shares the exact same kana spelling and differs strictly in pitch downstep.
     */
    val minimalPairs: List<PitchMinimalPair> = listOf(
        PitchMinimalPair(
            id = "mp_hashi",
            reading = "はし",
            note = "Bridge drops on the particle (はし が = L-H-L); chopsticks drops after mora 1 (はし が = H-L-L).",
            first = PitchMinimalPairWord("橋", "はし", "bridge", "橋が長いです。", info("はし", 2)),
            second = PitchMinimalPairWord("箸", "はし", "chopsticks", "箸で食べます。", info("はし", 1))
        ),
        PitchMinimalPair(
            id = "mp_ame",
            reading = "あめ",
            note = "Candy is flat Heiban (L-H-H); rain is Atamadaka (H-L-L).",
            first = PitchMinimalPairWord("飴", "あめ", "candy", "飴を一つください。", info("あめ", 0)),
            second = PitchMinimalPairWord("雨", "あめ", "rain", "雨が降っています。", info("あめ", 1))
        ),
        PitchMinimalPair(
            id = "mp_kaki",
            reading = "かき",
            note = "Persimmon is Heiban (L-H-H); oyster is Atamadaka (H-L-L).",
            first = PitchMinimalPairWord("柿", "かき", "persimmon", "柿は甘いです。", info("かき", 0)),
            second = PitchMinimalPairWord("牡蠣", "かき", "oyster", "牡蠣を食べました。", info("かき", 1))
        ),
        PitchMinimalPair(
            id = "mp_sake",
            reading = "さけ",
            note = "Alcohol (sake) is Heiban (L-H-H); salmon is Atamadaka (H-L-L).",
            first = PitchMinimalPairWord("酒", "さけ", "sake / alcohol", "お酒を飲みます。", info("さけ", 0)),
            second = PitchMinimalPairWord("鮭", "さけ", "salmon", "鮭を焼きました。", info("さけ", 1))
        ),
        PitchMinimalPair(
            id = "mp_kami",
            reading = "かみ",
            note = "Paper is Odaka (かみ が = L-H-L); god/spirit is Atamadaka (かみ が = H-L-L).",
            first = PitchMinimalPairWord("紙", "かみ", "paper", "紙に書いてください。", info("かみ", 2)),
            second = PitchMinimalPairWord("神", "かみ", "god / deity", "神社で祈ります。", info("かみ", 1))
        ),
        PitchMinimalPair(
            id = "mp_kumo",
            reading = "くも",
            note = "Spider is Atamadaka (H-L-L); cloud is Odaka (L-H-L with particle).",
            first = PitchMinimalPairWord("蜘蛛", "くも", "spider", "蜘蛛がいます。", info("くも", 1)),
            second = PitchMinimalPairWord("雲", "くも", "cloud", "白い雲が見えます。", info("くも", 2))
        ),
        PitchMinimalPair(
            id = "mp_hana",
            reading = "はな",
            note = "Nose is Heiban (はな が = L-H-H); flower is Odaka (はな が = L-H-L).",
            first = PitchMinimalPairWord("鼻", "はな", "nose", "鼻が高いです。", info("はな", 0)),
            second = PitchMinimalPairWord("花", "はな", "flower", "花が咲きました。", info("はな", 2))
        ),
        PitchMinimalPair(
            id = "mp_shiro",
            reading = "しろ",
            note = "Castle is Heiban (L-H-H); white (noun) is Atamadaka (H-L-L).",
            first = PitchMinimalPairWord("城", "しろ", "castle", "古い城を見ました。", info("しろ", 0)),
            second = PitchMinimalPairWord("白", "しろ", "white", "白が好きです。", info("しろ", 1))
        ),
        PitchMinimalPair(
            id = "mp_ima",
            reading = "いま",
            note = "Now is Atamadaka (H-L); living room is Odaka (L-H-L with particle).",
            first = PitchMinimalPairWord("今", "いま", "now", "今、何時ですか？", info("いま", 1)),
            second = PitchMinimalPairWord("居間", "いま", "living room", "居間で休みます。", info("いま", 2))
        ),
        PitchMinimalPair(
            id = "mp_atsui",
            reading = "あつい",
            note = "Thick is Heiban (あつい [0]); hot is Nakadaka (あつい [2]).",
            first = PitchMinimalPairWord("厚い", "あつい", "thick", "厚い本を読みます。", info("あつい", 0)),
            second = PitchMinimalPairWord("暑い", "あつい", "hot (weather)", "今日はとても暑いです。", info("あつい", 2))
        ),
        PitchMinimalPair(
            id = "mp_kasa_kata",
            reading = "かえる",
            note = "Frog is Heiban [0]; to return home is Atamadaka [1].",
            first = PitchMinimalPairWord("蛙", "かえる", "frog", "蛙が鳴いています。", info("かえる", 0)),
            second = PitchMinimalPairWord("帰る", "かえる", "to return home", "六時に家へ帰ります。", info("かえる", 1))
        ),
        PitchMinimalPair(
            id = "mp_kiru",
            reading = "きる",
            note = "To wear is Heiban [0]; to cut is Atamadaka [1].",
            first = PitchMinimalPairWord("着る", "きる", "to wear", "コートを着ます。", info("きる", 0)),
            second = PitchMinimalPairWord("切る", "きる", "to cut", "紙を切ります。", info("きる", 1))
        )
    )
}
