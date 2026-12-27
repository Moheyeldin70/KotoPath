package com.example.domain

enum class JlptLevel(val label: String, val rank: Int) {
    N5("N5", 0),
    N4("N4", 1),
    N3("N3", 2),
    N2("N2", 3),
    N1("N1", 4),
    BEYOND_N1("N1+", 5);

    companion object {
        fun fromName(raw: String?): JlptLevel =
            entries.firstOrNull { it.name == raw } ?: N5
    }
}

enum class AppLanguage(val code: String, val nativeName: String, val isRtl: Boolean = false) {
    EN("en", "English"),
    AR("ar", "العربية", isRtl = true),
    FR("fr", "Français"),
    DE("de", "Deutsch"),
    ES("es", "Español"),
    ZH("zh", "简体中文");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: EN
    }
}

enum class ThemeMode {
    LIGHT, DARK, SYSTEM;

    companion object {
        fun fromName(raw: String?): ThemeMode =
            entries.firstOrNull { it.name == raw } ?: SYSTEM
    }
}

enum class NavPosition {
    BOTTOM, TOP, LEFT, RIGHT;

    companion object {
        fun fromName(raw: String?): NavPosition =
            entries.firstOrNull { it.name == raw } ?: BOTTOM
    }
}

enum class AppRoute(val route: String) {
    DASHBOARD("dashboard"),
    REVIEW("review"),
    VOCAB("vocab"),
    KANJI("kanji"),
    GRAMMAR("grammar"),
    DICTIONARY("dictionary"),
    READING("reading"),
    PRONUNCIATION("pronunciation"),
    QUIZ("quiz"),
    STATS("stats"),
    TOOLS("tools"),
    MOCK_EXAM("mock_exam"),
    SETTINGS("settings");

    companion object {
        fun fromRoute(route: String?): AppRoute =
            entries.firstOrNull { it.route == route } ?: DASHBOARD
    }
}

enum class SrsStatus {
    NEW, LEARNING, REVIEW, RELEARNING, MASTERED, SUSPENDED, BURIED;

    companion object {
        fun fromName(raw: String?): SrsStatus =
            entries.firstOrNull { it.name == raw } ?: NEW
    }
}

enum class SrsTrack(val labelEn: String, val labelAr: String) {
    VOCAB("Vocabulary", "المفردات"),
    KANJI("Kanji", "الكانجي"),
    GRAMMAR("Grammar", "القواعد"),
    EXPRESSIONS("Expressions & Collocations", "التعبيرات والتراكيب"),
    LISTENING("Listening Recognition", "الاستماع"),
    READING("Sentence Comprehension", "الفهم القرائي");

    companion object {
        fun fromName(raw: String?): SrsTrack =
            entries.firstOrNull { it.name == raw } ?: VOCAB
    }
}

enum class SrsCardType(val track: SrsTrack, val labelEn: String, val labelAr: String) {
    // Vocabulary
    VOCAB_JP_TO_MEANING(SrsTrack.VOCAB, "Japanese → Meaning", "ياباني ← معنى"),
    VOCAB_MEANING_TO_JP(SrsTrack.VOCAB, "Meaning → Japanese", "معنى ← ياباني"),
    VOCAB_KANJI_TO_READING(SrsTrack.VOCAB, "Kanji → Reading", "كانجي ← قراءة"),
    VOCAB_READING_TO_KANJI(SrsTrack.VOCAB, "Reading → Kanji", "قراءة ← كانجي"),
    VOCAB_AUDIO_TO_WORD(SrsTrack.VOCAB, "Audio → Word", "صوت ← كلمة"),
    VOCAB_SENTENCE_CLOZE(SrsTrack.VOCAB, "Sentence Completion", "إكمال الجملة"),
    // Kanji
    KANJI_TO_MEANING(SrsTrack.KANJI, "Kanji → Meaning", "كانجي ← معنى"),
    KANJI_TO_ONYOMI(SrsTrack.KANJI, "Kanji → On'yomi", "كانجي ← قراءة صوتية"),
    KANJI_TO_KUNYOMI(SrsTrack.KANJI, "Kanji → Kun'yomi", "كانجي ← قراءة يابانية"),
    MEANING_TO_KANJI(SrsTrack.KANJI, "Meaning → Kanji", "معنى ← كانجي"),
    KANJI_TO_VOCAB(SrsTrack.KANJI, "Kanji → Vocab Examples", "كانجي ← أمثلة مفردات"),
    KANJI_STROKE_PRACTICE(SrsTrack.KANJI, "Stroke Practice", "تدريب الكتابة"),
    // Grammar
    GRAMMAR_TO_EXPLANATION(SrsTrack.GRAMMAR, "Pattern → Explanation", "قاعدة ← شرح"),
    SENTENCE_TO_GRAMMAR(SrsTrack.GRAMMAR, "Sentence → Pattern", "جملة ← قاعدة"),
    GRAMMAR_FILL_BLANK(SrsTrack.GRAMMAR, "Fill Missing Grammar", "املأ الفراغ"),
    GRAMMAR_CORRECT_CHECK(SrsTrack.GRAMMAR, "Correct or Incorrect", "صحيح أم خاطئ"),
    GRAMMAR_NATURAL_CHOICE(SrsTrack.GRAMMAR, "Choose Natural Sentence", "اختر الجملة الطبيعية"),
    // Expressions
    EXPR_JP_TO_MEANING(SrsTrack.EXPRESSIONS, "Expression → Meaning", "تعبير ← معنى"),
    EXPR_CONTEXT_USE(SrsTrack.EXPRESSIONS, "Context Usage", "استخدام في سياق"),
    // Listening (only shown when verified human recording exists)
    LISTEN_AUDIO_TO_WORD(SrsTrack.LISTENING, "Audio → Word Recognition", "صوت ← تمييز الكلمة"),
    LISTEN_AUDIO_TO_SENTENCE(SrsTrack.LISTENING, "Audio → Sentence", "صوت ← فهم الجملة"),
    LISTEN_AUDIO_TO_MEANING(SrsTrack.LISTENING, "Audio → Meaning", "صوت ← المعنى"),
    // Reading
    READ_SENTENCE_COMP(SrsTrack.READING, "Sentence Comprehension", "فهم الجملة"),
    READ_VOCAB_CONTEXT(SrsTrack.READING, "Vocab in Context", "مفردات في السياق"),
    READ_GRAMMAR_RECOG(SrsTrack.READING, "Grammar Recognition", "تمييز القاعدة");

    companion object {
        fun fromName(raw: String?): SrsCardType =
            entries.firstOrNull { it.name == raw } ?: VOCAB_JP_TO_MEANING
    }
}

data class FsrsWeightsBackup(
    val id: String,
    val weightsCsv: String,
    val weightsVersion: String,
    val optimizedAtMillis: Long,
    val reviewCountUsed: Int,
    val logLossBefore: Double,
    val logLossAfter: Double,
    val brierBefore: Double,
    val brierAfter: Double,
    val note: String = ""
)

enum class ReadingDisplayMode(val labelEn: String, val labelAr: String) {
    FURIGANA_ONLY("Furigana Only", "الفوريغانا فقط"),
    ROMAJI_ONLY("Romaji Only", "الروماجي فقط"),
    BOTH("Both Furigana & Romaji", "الفوريغانا والروماجي معاً"),
    NEITHER("Neither", "بدون قراءة");

    val showsFurigana: Boolean
        get() = this == FURIGANA_ONLY || this == BOTH

    val showsRomaji: Boolean
        get() = this == ROMAJI_ONLY || this == BOTH

    companion object {
        fun fromName(raw: String?): ReadingDisplayMode? =
            entries.firstOrNull { it.name == raw }

        fun fromLegacyFlags(showFurigana: Boolean, showRomaji: Boolean): ReadingDisplayMode = when {
            showFurigana && showRomaji -> BOTH
            showFurigana -> FURIGANA_ONLY
            showRomaji -> ROMAJI_ONLY
            else -> NEITHER
        }
    }
}

enum class GrammarStatus(val labelEn: String, val labelAr: String) {
    NOT_STARTED("Not started", "لم يبدأ"),
    LEARNING("Learning", "قيد التعلم"),
    PRACTICING("Practicing", "قيد التدريب"),
    UNDER_REVIEW("Under review", "قيد المراجعة"),
    MASTERED("Mastered", "متقن");

    val isKnown: Boolean
        get() = this == UNDER_REVIEW || this == MASTERED

    companion object {
        fun fromName(raw: String?): GrammarStatus =
            entries.firstOrNull { it.name == raw } ?: NOT_STARTED
    }
}

enum class GrammarClassification(val labelEn: String, val labelAr: String) {
    JLPT_ESTABLISHED("JLPT Standard", "معيار JLPT"),
    PEDAGOGICAL("Pedagogical", "تصنيف تعليمي");

    companion object {
        fun fromName(raw: String?): GrammarClassification =
            entries.firstOrNull { it.name == raw } ?: JLPT_ESTABLISHED
    }
}

enum class ReviewRating(val value: Int) {
    AGAIN(1), HARD(2), GOOD(3), EASY(4)
}

enum class BookmarkKind {
    VOCAB, KANJI, GRAMMAR, GRAMMAR_DIFF, WORD_DIFF, READING;

    companion object {
        fun fromName(raw: String?): BookmarkKind =
            entries.firstOrNull { it.name == raw } ?: VOCAB
    }
}

enum class QuizMode {
    VOCAB, KANJI, GRAMMAR, CONJUGATION, SENTENCES, SENTENCE_LISTENING, SENTENCE_ORDER, MIXED, READING, LISTENING, FILL_BLANK, MATCHING, DICTATION, ERROR_CORRECTION, TRANSLATION
}

enum class QuizPool {
    ALL_LEVEL, KNOWN, UNKNOWN, DUE, WEAK, MASTERED, CUSTOM_LIST
}

data class MultiText(
    val en: String,
    val ar: String,
    val fr: String,
    val de: String,
    val es: String,
    val zh: String
) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.EN -> en
        AppLanguage.AR -> ar.ifBlank { en }
        AppLanguage.FR -> fr.ifBlank { en }
        AppLanguage.DE -> de.ifBlank { en }
        AppLanguage.ES -> es.ifBlank { en }
        AppLanguage.ZH -> zh.ifBlank { en }
    }
}

data class ExampleSentence(
    val japanese: String,
    val furigana: String,
    val romaji: String,
    val translations: MultiText
)

enum class VocabVerificationStatus(val labelEn: String, val labelAr: String) {
    VERIFIED("Verified", "تم التحقق"),
    PARTIAL("Partial translations", "ترجمات جزئية"),
    PENDING_REVIEW("Awaiting verification", "بانتظار المراجعة");

    companion object {
        fun fromName(raw: String?): VocabVerificationStatus =
            entries.firstOrNull { it.name == raw } ?: VERIFIED
    }
}

data class VocabEntry(
    val id: String,
    val word: String,
    val reading: String,
    val furigana: String,
    val romaji: String,
    val meanings: MultiText,
    val partOfSpeech: String,
    val jlptLevel: JlptLevel,
    val topic: String,
    val example: ExampleSentence,
    val relatedWords: List<String> = emptyList(),
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList(),
    val collocations: List<String> = emptyList(),
    val usageNote: MultiText,
    val mnemonic: String,
    val commonMistake: String,
    val kanjiIds: List<String> = emptyList(),
    val tags: List<String> = emptyList(),
    val kanjiSpelling: String = word,
    val katakanaSpelling: String? = null,
    val difficulty: Int = when (jlptLevel) {
        JlptLevel.N5 -> 1
        JlptLevel.N4 -> 2
        JlptLevel.N3 -> 3
        JlptLevel.N2 -> 4
        JlptLevel.N1 -> 5
        JlptLevel.BEYOND_N1 -> 5
    },
    val categories: List<String> = listOf(topic),
    val subcategories: List<String> = emptyList(),
    val additionalExamples: List<ExampleSentence> = emptyList(),
    val audioUrl: String? = null,
    val jlptEstimated: Boolean = false,
    val verificationStatus: VocabVerificationStatus = VocabVerificationStatus.VERIFIED
) {
    val allCategories: List<String>
        get() = (categories.ifEmpty { listOf(topic) }).distinct()

    val allExamples: List<ExampleSentence>
        get() = listOf(example) + additionalExamples
}

data class StrokePoint(val x: Float, val y: Float)

data class KanjiStroke(
    val points: List<StrokePoint>
)

data class KanjiEntry(
    val id: String,
    val character: String,
    val meanings: MultiText,
    val onyomi: List<String>,
    val kunyomi: List<String>,
    val strokeCount: Int,
    val radical: String,
    val components: List<String>,
    val jlptLevel: JlptLevel,
    val mnemonic: MultiText,
    val commonConfusions: List<String>,
    val exampleVocabIds: List<String>,
    val exampleSentence: ExampleSentence,
    val strokes: List<KanjiStroke>,
    val isJoyo: Boolean = false,
    val schoolGrade: String? = null,
    val jlptEstimated: Boolean = true,
    val relatedKanji: List<String> = emptyList(),
    val frequencyRank: Int? = null,
    val hasHandTracedStrokes: Boolean = strokes.isNotEmpty()
)

data class ConjugationRow(
    val form: String,
    val polite: String,
    val casual: String
)

data class GrammarExercise(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: MultiText
)

data class GrammarLesson(
    val id: String,
    val name: String,
    val structure: String,
    val formation: String,
    val jlptLevel: JlptLevel,
    val topic: String,
    val meaning: MultiText,
    val explanation: MultiText,
    val politeForm: String,
    val casualForm: String,
    val positiveForm: String,
    val negativeForm: String,
    val conjugations: List<ConjugationRow>,
    val examples: List<ExampleSentence>,
    val usageSituations: MultiText,
    val commonMistakes: String,
    val exceptions: String,
    val similarPatterns: List<String>,
    val memoryTip: String,
    val timelineNote: String? = null,
    val exercise: GrammarExercise,
    val orderIndex: Int = 0,
    val prerequisites: List<String> = emptyList(),
    val relatedIds: List<String> = emptyList(),
    val classification: GrammarClassification = GrammarClassification.JLPT_ESTABLISHED,
    val detailedComparison: String = ""
)

data class GrammarComparison(
    val id: String,
    val left: String,
    val right: String,
    val jlptLevel: JlptLevel,
    val sharedMeaning: MultiText,
    val mainDifference: MultiText,
    val whenLeft: MultiText,
    val whenRight: MultiText,
    val interchangeable: String,
    val notInterchangeable: String,
    val examples: List<ExampleSentence>,
    val commonMistakes: String
)

data class WordComparison(
    val id: String,
    val left: String,
    val leftReading: String,
    val right: String,
    val rightReading: String,
    val jlptLevel: JlptLevel,
    val meaningSummary: MultiText,
    val nuanceExplanation: MultiText,
    val contextNotes: String,
    val formalityNote: String,
    val examples: List<ExampleSentence>,
    val commonMistakes: String
)

data class ReadingVocabToken(
    val surface: String,
    val reading: String,
    val meaningEn: String,
    val meaningAr: String,
    val linkedVocabId: String? = null,
    val linkedKanjiId: String? = null
)

data class ReadingSentence(
    val japanese: String,
    val furigana: String,
    val translation: MultiText
)

data class ComprehensionQuestion(
    val question: MultiText,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: MultiText
)

data class ReadingPassage(
    val id: String,
    val title: String,
    val jlptLevel: JlptLevel,
    val difficulty: String,
    val topic: String,
    val estimatedMinutes: Int,
    val sentences: List<ReadingSentence>,
    val vocabTokens: List<ReadingVocabToken>,
    val questions: List<ComprehensionQuestion>
)

data class UserProfile(
    val displayName: String = "Learner",
    val email: String? = null,
    val photoUrl: String? = null,
    val jlptLevel: JlptLevel = JlptLevel.N5,
    val uiLanguage: AppLanguage = AppLanguage.EN,
    val explanationLanguage: AppLanguage = AppLanguage.EN,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val accentHex: String = "#FF6500",
    val navPosition: NavPosition = NavPosition.BOTTOM,
    val startDestination: AppRoute = AppRoute.DASHBOARD,
    val continueLastPage: Boolean = true,
    val lastRoute: AppRoute = AppRoute.DASHBOARD,
    val dailyNewVocab: Int = 15,
    val dailyReviews: Int = 60,
    val dailyNewKanji: Int = 5,
    val sessionMinutes: Int = 20,
    val readingDisplayMode: ReadingDisplayMode = ReadingDisplayMode.FURIGANA_ONLY,
    val showRomaji: Boolean = false,
    val showFurigana: Boolean = true,
    val fontScale: Float = 1.0f,
    val reducedMotion: Boolean = false,
    val streakDays: Int = 0,
    val longestStreak: Int = 0,
    val lastStudyDate: String = "",
    val onboardingDone: Boolean = false,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val dailyNewGrammar: Int = 3,
    val dailyNewExpressions: Int = 5,
    val maxReviewsPerDay: Int = 200,
    val desiredRetention: Double = 0.90,
    val maxIntervalDays: Int = 36500,
    val learningStepsCsv: String = "1,10",
    val relearningStepsCsv: String = "10",
    val enableFsrs: Boolean = true,
    val enableFuzzing: Boolean = true,
    val fsrsWeightsCsv: String = "",
    val previousFsrsWeightsCsv: String = "",
    val fsrsWeightsVersion: String = "fsrs6-default",
    val lastFsrsOptimizedAtMillis: Long = 0L,
    val enabledTracksCsv: String = "VOCAB,KANJI,GRAMMAR,EXPRESSIONS,LISTENING,READING",
    val enabledCardTypesCsv: String = "",
    val recoveryModeEnabled: Boolean = false,
    val studyDaysMask: Int = 0b1111111, // Mon..Sun all active
    val audioOfflineOnly: Boolean = false,
    val newCardOrder: String = "SEQUENTIAL",
    val reviewOrder: String = "DUE_DATE"
) {
    fun toSrsConfig(): SrsConfig = SrsConfig(
        desiredRetention = desiredRetention.coerceIn(0.70, 0.97),
        learningStepsMinutes = learningStepsCsv.split(",").mapNotNull { it.trim().toIntOrNull()?.coerceIn(1, 1440) }.ifEmpty { listOf(1, 10) },
        relearningStepsMinutes = relearningStepsCsv.split(",").mapNotNull { it.trim().toIntOrNull()?.coerceIn(1, 1440) }.ifEmpty { listOf(10) },
        maxIntervalDays = maxIntervalDays.coerceIn(7, 36500),
        maxReviewsPerDay = maxReviewsPerDay.coerceIn(10, 2000),
        dailyNewVocab = dailyNewVocab.coerceIn(0, 200),
        dailyNewKanji = dailyNewKanji.coerceIn(0, 100),
        dailyNewGrammar = dailyNewGrammar.coerceIn(0, 50),
        dailyNewExpressions = dailyNewExpressions.coerceIn(0, 100),
        maxSessionMinutes = sessionMinutes.coerceIn(5, 240),
        newCardOrder = CardOrder.fromName(newCardOrder),
        reviewOrder = ReviewOrder.fromName(reviewOrder),
        enableFsrs = enableFsrs,
        enableFuzzing = enableFuzzing,
        weightsCsv = fsrsWeightsCsv,
        weightsVersion = fsrsWeightsVersion,
        enabledTracks = enabledTracksCsv.split(",")
            .mapNotNull { raw -> raw.trim().takeIf { it.isNotEmpty() }?.let { SrsTrack.fromName(it) } }
            .toSet()
            .ifEmpty { SrsTrack.entries.toSet() },
        enabledCardTypes = enabledCardTypesCsv.split(",")
            .mapNotNull { raw -> raw.trim().takeIf { it.isNotEmpty() }?.let { SrsCardType.fromName(it) } }
            .toSet(),
        recoveryMode = recoveryModeEnabled,
        studyDaysMask = studyDaysMask
    )
}

enum class ReviewDirection(val labelEn: String, val labelAr: String) {
    JP_TO_MEANING("JP → Meaning", "ياباني ← معنى"),
    MEANING_TO_JP("Meaning → JP", "معنى ← ياباني"),
    AUDIO_TO_WORD("Audio → Word", "صوت ← كلمة"),
    KANJI_TO_READING("Kanji → Reading", "كانجي ← قراءة"),
    READING_TO_MEANING("Reading → Meaning", "قراءة ← معنى"),
    GRAMMAR_TO_USAGE("Grammar → Usage", "قواعد ← استخدام"),
    CONTEXT_SENTENCE("Context Recall", "استدعاء بالسياق");

    companion object {
        fun fromName(raw: String?): ReviewDirection =
            entries.firstOrNull { it.name == raw } ?: JP_TO_MEANING
    }
}

enum class CardEntityType {
    VOCAB, KANJI, GRAMMAR, SENTENCE, LISTENING;

    companion object {
        fun fromName(raw: String?): CardEntityType =
            entries.firstOrNull { it.name == raw } ?: VOCAB
    }
}

enum class CardOrder {
    SEQUENTIAL, RANDOM, DIFFICULTY_ASC;

    companion object {
        fun fromName(raw: String?): CardOrder =
            entries.firstOrNull { it.name == raw } ?: SEQUENTIAL
    }
}

enum class ReviewOrder {
    DUE_DATE, RANDOM, LOWEST_RETENTION;

    companion object {
        fun fromName(raw: String?): ReviewOrder =
            entries.firstOrNull { it.name == raw } ?: DUE_DATE
    }
}

data class SrsConfig(
    val desiredRetention: Double = 0.90,
    val learningStepsMinutes: List<Int> = listOf(1, 10),
    val relearningStepsMinutes: List<Int> = listOf(10),
    val maxIntervalDays: Int = 36500,
    val maxReviewsPerDay: Int = 200,
    val dailyNewVocab: Int = 15,
    val dailyNewKanji: Int = 5,
    val dailyNewGrammar: Int = 3,
    val dailyNewExpressions: Int = 5,
    val maxSessionMinutes: Int = 20,
    val newCardOrder: CardOrder = CardOrder.SEQUENTIAL,
    val reviewOrder: ReviewOrder = ReviewOrder.DUE_DATE,
    val enableFsrs: Boolean = true,
    val enableFuzzing: Boolean = true,
    val weightsCsv: String = "",
    val weightsVersion: String = "fsrs6-default",
    val enabledTracks: Set<SrsTrack> = SrsTrack.entries.toSet(),
    val enabledCardTypes: Set<SrsCardType> = emptySet(),
    val recoveryMode: Boolean = false,
    val studyDaysMask: Int = 0b1111111
)

data class SrsCardRecord(
    val cardKey: String,
    val entityId: String,
    val entityType: CardEntityType,
    val direction: ReviewDirection,
    val status: SrsStatus = SrsStatus.NEW,
    val difficulty: Double = 5.0,
    val stability: Double = 0.0,
    val intervalDays: Int = 0,
    val easeFactor: Double = 2.5,
    val reps: Int = 0,
    val lapses: Int = 0,
    val learningStepIndex: Int = 0,
    val dueAtMillis: Long = 0L,
    val lastReviewAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L,
    val step: Int? = null,
    val buriedUntilMillis: Long = 0L,
    val track: SrsTrack = when (entityType) {
        CardEntityType.VOCAB -> SrsTrack.VOCAB
        CardEntityType.KANJI -> SrsTrack.KANJI
        CardEntityType.GRAMMAR -> SrsTrack.GRAMMAR
        CardEntityType.LISTENING -> SrsTrack.LISTENING
        CardEntityType.SENTENCE -> SrsTrack.READING
    },
    val cardType: SrsCardType = SrsCardType.VOCAB_JP_TO_MEANING,
    val createdAtMillis: Long = 0L,
    val fsrsVersion: Int = 6
)

data class ReviewLogRecord(
    val id: String,
    val entityId: String,
    val entityType: CardEntityType,
    val direction: ReviewDirection,
    val rating: ReviewRating,
    val stateBefore: SrsStatus,
    val stabilityBefore: Double,
    val stabilityAfter: Double,
    val difficultyBefore: Double,
    val difficultyAfter: Double,
    val elapsedDays: Double,
    val scheduledDays: Int,
    val responseTimeMillis: Long,
    val reviewedAtMillis: Long,
    val scheduledAtMillis: Long = 0L,
    val desiredRetention: Double = 0.90,
    val weightsVersion: String = "fsrs6-default"
)

data class ReadingNoteRecord(
    val passageId: String,
    val completed: Boolean = false,
    val timeSpentSeconds: Int = 0,
    val wordsEncountered: Int = 0,
    val wordsUnderstood: Int = 0,
    val note: String = "",
    val highlightedSentencesCsv: String = "",
    val updatedAtMillis: Long = 0L
)

data class JournalEntryRecord(
    val id: String,
    val title: String,
    val bodyJapanese: String,
    val translationNote: String = "",
    val jlptLevel: JlptLevel = JlptLevel.N5,
    val createdAtMillis: Long = 0L,
    val updatedAtMillis: Long = 0L
)

data class VocabProgress(
    val entryId: String,
    val status: SrsStatus = SrsStatus.NEW,
    val difficulty: Double = 5.0,
    val stability: Double = 0.0,
    val intervalDays: Int = 0,
    val easeFactor: Double = 2.5,
    val reps: Int = 0,
    val lapses: Int = 0,
    val dueAtMillis: Long = 0L,
    val lastReviewAtMillis: Long = 0L,
    val favorite: Boolean = false,
    val known: Boolean = false,
    val note: String = "",
    val updatedAtMillis: Long = 0L
)

data class KanjiProgress(
    val entryId: String,
    val status: SrsStatus = SrsStatus.NEW,
    val difficulty: Double = 5.0,
    val stability: Double = 0.0,
    val intervalDays: Int = 0,
    val easeFactor: Double = 2.5,
    val reps: Int = 0,
    val lapses: Int = 0,
    val dueAtMillis: Long = 0L,
    val lastReviewAtMillis: Long = 0L,
    val practicedCount: Int = 0,
    val favorite: Boolean = false,
    val note: String = "",
    val updatedAtMillis: Long = 0L
)

data class GrammarProgress(
    val entryId: String,
    val completed: Boolean = false,
    val masteryPercent: Int = 0,
    val favorite: Boolean = false,
    val note: String = "",
    val updatedAtMillis: Long = 0L,
    val status: GrammarStatus = if (completed) GrammarStatus.MASTERED else GrammarStatus.NOT_STARTED,
    val known: Boolean = completed || status.isKnown
)

data class BookmarkItem(
    val id: String,
    val entryId: String,
    val kind: BookmarkKind,
    val favorite: Boolean = true,
    val note: String = "",
    val updatedAtMillis: Long = 0L
)

data class CustomList(
    val id: String,
    val title: String,
    val description: String = "",
    val category: String = "VOCAB",
    val itemIds: List<String> = emptyList(),
    val updatedAtMillis: Long = 0L
)

data class QuizRecord(
    val id: String,
    val mode: String,
    val jlptLevel: JlptLevel,
    val score: Int,
    val total: Int,
    val accuracy: Double,
    val weakIds: List<String>,
    val durationSeconds: Int,
    val completedAtMillis: Long
)

data class StudyLog(
    val dateKey: String,
    val reviewsCompleted: Int = 0,
    val newWordsLearned: Int = 0,
    val kanjiPracticed: Int = 0,
    val grammarCompleted: Int = 0,
    val studyMinutes: Int = 0,
    val quizzesTaken: Int = 0,
    val updatedAtMillis: Long = 0L
)

data class QuizQuestion(
    val id: String,
    val entryId: String,
    val promptTitle: String,
    val promptSubtitle: String = "",
    val audioText: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val isFillBlank: Boolean = false,
    val annotatedPrompt: String? = null,
    val romajiPrompt: String? = null,
    val sentenceFragments: List<String> = emptyList(),
    val correctOrderSentence: String? = null
)

data class MatchingPair(
    val entryId: String,
    val japanese: String,
    val meaning: String,
    val annotated: String = "",
    val romaji: String = ""
)

enum class SyncState {
    IDLE, SYNCING, SYNCED, OFFLINE, LOCAL_ONLY, ERROR
}

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
