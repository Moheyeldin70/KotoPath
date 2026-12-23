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
    SETTINGS("settings");

    companion object {
        fun fromRoute(route: String?): AppRoute =
            entries.firstOrNull { it.route == route } ?: DASHBOARD
    }
}

enum class SrsStatus {
    NEW, LEARNING, REVIEW, MASTERED, SUSPENDED;

    companion object {
        fun fromName(raw: String?): SrsStatus =
            entries.firstOrNull { it.name == raw } ?: NEW
    }
}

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
    VOCAB, KANJI, GRAMMAR, CONJUGATION, SENTENCES, SENTENCE_LISTENING, SENTENCE_ORDER, MIXED, READING, LISTENING, FILL_BLANK, MATCHING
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
        AppLanguage.AR -> ar
        AppLanguage.FR -> fr
        AppLanguage.DE -> de
        AppLanguage.ES -> es
        AppLanguage.ZH -> zh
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
    val strokes: List<KanjiStroke>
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
    val reminderMinute: Int = 0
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
