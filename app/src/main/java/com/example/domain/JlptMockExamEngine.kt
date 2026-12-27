package com.example.domain

/**
 * JLPT Practice Examination Simulator (N5–N1).
 *
 * IMPORTANT: These are practice simulations generated from KotoPath's curated
 * curriculum to mirror exam structure and pacing — they are NOT official JLPT papers.
 */
enum class MockExamSectionType(val label: String) {
    VOCAB_KANJI("Vocab & Kanji"),
    GRAMMAR("Grammar"),
    READING("Reading"),
    LISTENING("Listening")
}

data class MockExamQuestion(
    val id: String,
    val section: MockExamSectionType,
    val entryId: String,
    val promptTitle: String,
    val promptSubtitle: String,
    val passageText: String? = null,
    val audioText: String? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class MockExamPaper(
    val id: String,
    val level: JlptLevel,
    val title: String,
    val disclaimer: String,
    val timeLimitMinutes: Int,
    val passScorePercent: Int,
    val questions: List<MockExamQuestion>
)

data class MockExamResult(
    val level: JlptLevel,
    val totalScore: Int,
    val totalQuestions: Int,
    val percent: Int,
    val passed: Boolean,
    val sectionScores: Map<MockExamSectionType, Pair<Int, Int>>,
    val weakEntryIds: List<String>,
    val recommendations: List<String>
)

object JlptMockExamEngine {

    val supportedLevels: List<JlptLevel> = listOf(
        JlptLevel.N5, JlptLevel.N4, JlptLevel.N3, JlptLevel.N2, JlptLevel.N1
    )

    fun generateExam(
        level: JlptLevel,
        lang: AppLanguage,
        vocab: List<VocabEntry>,
        kanji: List<KanjiEntry>,
        grammar: List<GrammarLesson>,
        readings: List<ReadingPassage>,
        seed: Long = System.currentTimeMillis()
    ): MockExamPaper {
        val targetLevel = if (level == JlptLevel.BEYOND_N1) JlptLevel.N1 else level
        val timeMinutes = when (targetLevel) {
            JlptLevel.N5 -> 25
            JlptLevel.N4 -> 30
            JlptLevel.N3 -> 35
            JlptLevel.N2 -> 40
            else -> 45
        }
        val passThreshold = when (targetLevel) {
            JlptLevel.N5 -> 50
            JlptLevel.N4 -> 55
            JlptLevel.N3 -> 55
            JlptLevel.N2 -> 55
            else -> 60
        }

        val vocabQuestions = QuizEngine.generateQuiz(
            mode = QuizMode.VOCAB,
            pool = QuizPool.ALL_LEVEL,
            level = targetLevel,
            count = 5,
            lang = lang,
            vocab = vocab,
            kanji = kanji,
            grammar = grammar,
            readings = readings,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = seed + 1
        )
        val kanjiQuestions = QuizEngine.generateQuiz(
            mode = QuizMode.KANJI,
            pool = QuizPool.ALL_LEVEL,
            level = targetLevel,
            count = 4,
            lang = lang,
            vocab = vocab,
            kanji = kanji,
            grammar = grammar,
            readings = readings,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = seed + 2
        )
        val grammarQuestions = QuizEngine.generateQuiz(
            mode = QuizMode.GRAMMAR,
            pool = QuizPool.ALL_LEVEL,
            level = targetLevel,
            count = 6,
            lang = lang,
            vocab = vocab,
            kanji = kanji,
            grammar = grammar,
            readings = readings,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = seed + 3
        )
        val readingQuestions = QuizEngine.generateQuiz(
            mode = QuizMode.READING,
            pool = QuizPool.ALL_LEVEL,
            level = targetLevel,
            count = 4,
            lang = lang,
            vocab = vocab,
            kanji = kanji,
            grammar = grammar,
            readings = readings,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = seed + 4
        )
        val listeningQuestions = QuizEngine.generateQuiz(
            mode = QuizMode.SENTENCE_LISTENING,
            pool = QuizPool.ALL_LEVEL,
            level = targetLevel,
            count = 4,
            lang = lang,
            vocab = vocab,
            kanji = kanji,
            grammar = grammar,
            readings = readings,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = seed + 5
        )

        val questions = buildList {
            (vocabQuestions + kanjiQuestions).forEach { q ->
                add(
                    MockExamQuestion(
                        id = "mx_vk_${q.id}",
                        section = MockExamSectionType.VOCAB_KANJI,
                        entryId = q.entryId,
                        promptTitle = q.promptTitle,
                        promptSubtitle = q.promptSubtitle,
                        audioText = q.audioText,
                        options = q.options,
                        correctIndex = q.correctIndex,
                        explanation = q.explanation
                    )
                )
            }
            grammarQuestions.forEach { q ->
                add(
                    MockExamQuestion(
                        id = "mx_gr_${q.id}",
                        section = MockExamSectionType.GRAMMAR,
                        entryId = q.entryId,
                        promptTitle = q.promptTitle,
                        promptSubtitle = q.promptSubtitle,
                        audioText = q.audioText,
                        options = q.options,
                        correctIndex = q.correctIndex,
                        explanation = q.explanation
                    )
                )
            }
            readingQuestions.forEach { q ->
                add(
                    MockExamQuestion(
                        id = "mx_rd_${q.id}",
                        section = MockExamSectionType.READING,
                        entryId = q.entryId,
                        promptTitle = q.promptTitle,
                        promptSubtitle = q.promptSubtitle,
                        passageText = q.audioText,
                        audioText = q.audioText,
                        options = q.options,
                        correctIndex = q.correctIndex,
                        explanation = q.explanation
                    )
                )
            }
            listeningQuestions.forEach { q ->
                add(
                    MockExamQuestion(
                        id = "mx_ls_${q.id}",
                        section = MockExamSectionType.LISTENING,
                        entryId = q.entryId,
                        promptTitle = "Listen & Choose",
                        promptSubtitle = q.promptSubtitle,
                        audioText = q.audioText,
                        options = q.options,
                        correctIndex = q.correctIndex,
                        explanation = q.explanation
                    )
                )
            }
        }

        return MockExamPaper(
            id = "mock_${targetLevel.label}_$seed",
            level = targetLevel,
            title = "JLPT ${targetLevel.label} Practice Simulation",
            disclaimer = "Practice simulation built from KotoPath curriculum — NOT an official JLPT exam paper.",
            timeLimitMinutes = timeMinutes,
            passScorePercent = passThreshold,
            questions = questions
        )
    }

    fun scoreExam(paper: MockExamPaper, answers: Map<String, Int>): MockExamResult {
        val secStats = mutableMapOf<MockExamSectionType, Pair<Int, Int>>()
        val weak = mutableListOf<String>()
        var totalCorrect = 0

        paper.questions.forEach { q ->
            val picked = answers[q.id]
            val correct = picked == q.correctIndex
            if (correct) totalCorrect++ else weak.add(q.entryId)
            val (c, t) = secStats[q.section] ?: (0 to 0)
            secStats[q.section] = (c + if (correct) 1 else 0) to (t + 1)
        }

        val total = paper.questions.size.coerceAtLeast(1)
        val pct = (totalCorrect * 100) / total
        val recommendations = buildList {
            secStats.forEach { (sec, pair) ->
                val secPct = if (pair.second == 0) 100 else (pair.first * 100) / pair.second
                if (secPct < 70) {
                    add("Focus on ${sec.label} (${secPct}% accuracy) with targeted ${paper.level.label} drills.")
                }
            }
            if (isEmpty()) {
                add("Great pacing across all sections! Try the next JLPT level simulation when ready.")
            }
        }

        return MockExamResult(
            level = paper.level,
            totalScore = totalCorrect,
            totalQuestions = paper.questions.size,
            percent = pct,
            passed = pct >= paper.passScorePercent,
            sectionScores = secStats,
            weakEntryIds = weak.distinct(),
            recommendations = recommendations
        )
    }
}
