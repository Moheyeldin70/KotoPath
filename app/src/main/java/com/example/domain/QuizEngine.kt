package com.example.domain

import kotlin.random.Random

object QuizEngine {

    fun generateQuiz(
        mode: QuizMode,
        pool: QuizPool,
        level: JlptLevel?,
        count: Int,
        lang: AppLanguage,
        vocab: List<VocabEntry>,
        kanji: List<KanjiEntry>,
        grammar: List<GrammarLesson>,
        readings: List<ReadingPassage>,
        vocabProgress: Map<String, VocabProgress>,
        kanjiProgress: Map<String, KanjiProgress>,
        grammarProgress: Map<String, GrammarProgress>,
        excludedIds: Set<String> = emptySet(),
        customListItemIds: Set<String> = emptySet(),
        nowMillis: Long = System.currentTimeMillis(),
        seed: Long = nowMillis
    ): List<QuizQuestion> {
        val rng = Random(seed)
        val filteredVocab = filterVocab(vocab, vocabProgress, pool, level, excludedIds, customListItemIds, nowMillis)
        val filteredKanji = filterKanji(kanji, kanjiProgress, pool, level, excludedIds, customListItemIds, nowMillis)
        val filteredGrammar = filterGrammar(grammar, grammarProgress, pool, level, excludedIds)

        val questions = mutableListOf<QuizQuestion>()

        when (mode) {
            QuizMode.VOCAB, QuizMode.MATCHING -> {
                questions += buildVocabQuestions(filteredVocab, vocab, lang, count, rng)
            }
            QuizMode.LISTENING -> {
                questions += buildVocabQuestions(filteredVocab, vocab, lang, count, rng, listening = true)
            }
            QuizMode.FILL_BLANK -> {
                questions += buildFillBlankQuestions(filteredVocab, vocab, lang, count, rng)
            }
            QuizMode.KANJI -> {
                questions += buildKanjiQuestions(filteredKanji, kanji, lang, count, rng)
            }
            QuizMode.GRAMMAR -> {
                questions += buildGrammarQuestions(filteredGrammar, lang, count, rng)
            }
            QuizMode.READING -> {
                val eligibleReadings = readings.filter {
                    (level == null || it.jlptLevel == level) && it.id !in excludedIds
                }.ifEmpty { readings.filter { it.id !in excludedIds } }
                eligibleReadings.shuffled(rng).forEach { passage ->
                    passage.questions.forEachIndexed { idx, q ->
                        if (questions.size < count) {
                            questions += QuizQuestion(
                                id = "${passage.id}_q$idx",
                                entryId = passage.id,
                                promptTitle = passage.title,
                                promptSubtitle = q.question.get(lang),
                                audioText = passage.sentences.joinToString(" ") { it.japanese },
                                options = q.options,
                                correctIndex = q.correctIndex,
                                explanation = q.explanation.get(lang)
                            )
                        }
                    }
                }
            }
            QuizMode.MIXED -> {
                val vCount = maxOf(1, count / 2)
                val kCount = maxOf(1, count / 4)
                val gCount = maxOf(1, count - vCount - kCount)
                questions += buildVocabQuestions(filteredVocab, vocab, lang, vCount, rng)
                questions += buildKanjiQuestions(filteredKanji, kanji, lang, kCount, rng)
                questions += buildGrammarQuestions(filteredGrammar, lang, gCount, rng)
                questions.shuffle(rng)
            }
        }
        return questions.take(count)
    }

    private fun filterVocab(
        all: List<VocabEntry>,
        progress: Map<String, VocabProgress>,
        pool: QuizPool,
        level: JlptLevel?,
        excludedIds: Set<String>,
        customListIds: Set<String>,
        nowMillis: Long
    ): List<VocabEntry> {
        val base = all.filter { entry ->
            val p = progress[entry.id]
            entry.id !in excludedIds &&
                p?.status != SrsStatus.SUSPENDED &&
                (level == null || entry.jlptLevel == level)
        }
        val poolFiltered = when (pool) {
            QuizPool.ALL_LEVEL -> base
            QuizPool.KNOWN -> base.filter { pIsKnown(progress[it.id]) }
            QuizPool.UNKNOWN -> base.filter { !pIsKnown(progress[it.id]) }
            QuizPool.DUE -> base.filter {
                val p = progress[it.id]
                p == null || SrsEngine.isDue(p.status, p.dueAtMillis, nowMillis)
            }
            QuizPool.WEAK -> base.filter { (progress[it.id]?.lapses ?: 0) > 0 || (progress[it.id]?.difficulty ?: 5.0) >= 6.0 }
            QuizPool.MASTERED -> base.filter { progress[it.id]?.status == SrsStatus.MASTERED }
            QuizPool.CUSTOM_LIST -> base.filter { it.id in customListIds }
        }
        return poolFiltered
    }

    private fun pIsKnown(p: VocabProgress?): Boolean =
        p != null && (p.known || p.status == SrsStatus.MASTERED || p.status == SrsStatus.REVIEW)

    private fun filterKanji(
        all: List<KanjiEntry>,
        progress: Map<String, KanjiProgress>,
        pool: QuizPool,
        level: JlptLevel?,
        excludedIds: Set<String>,
        customListIds: Set<String>,
        nowMillis: Long
    ): List<KanjiEntry> {
        val base = all.filter { entry ->
            val p = progress[entry.id]
            entry.id !in excludedIds &&
                p?.status != SrsStatus.SUSPENDED &&
                (level == null || entry.jlptLevel == level)
        }
        return when (pool) {
            QuizPool.ALL_LEVEL -> base
            QuizPool.KNOWN -> base.filter { val p = progress[it.id]; p != null && (p.reps > 0 || p.practicedCount > 0) }
            QuizPool.UNKNOWN -> base.filter { val p = progress[it.id]; p == null || (p.reps == 0 && p.practicedCount == 0) }
            QuizPool.DUE -> base.filter { val p = progress[it.id]; p == null || SrsEngine.isDue(p.status, p.dueAtMillis, nowMillis) }
            QuizPool.WEAK -> base.filter { (progress[it.id]?.lapses ?: 0) > 0 || (progress[it.id]?.difficulty ?: 5.0) >= 6.0 }
            QuizPool.MASTERED -> base.filter { progress[it.id]?.status == SrsStatus.MASTERED }
            QuizPool.CUSTOM_LIST -> base.filter { it.id in customListIds }
        }
    }

    private fun filterGrammar(
        all: List<GrammarLesson>,
        progress: Map<String, GrammarProgress>,
        pool: QuizPool,
        level: JlptLevel?,
        excludedIds: Set<String>
    ): List<GrammarLesson> {
        val base = all.filter { it.id !in excludedIds && (level == null || it.jlptLevel == level) }
        return when (pool) {
            QuizPool.ALL_LEVEL -> base
            QuizPool.KNOWN -> base.filter { GrammarCurriculumAudit.isKnown(it.id, progress) }
            QuizPool.MASTERED -> base.filter {
                GrammarCurriculumAudit.effectiveStatus(it.id, progress) == GrammarStatus.MASTERED
            }
            QuizPool.UNKNOWN -> base.filter { !GrammarCurriculumAudit.isKnown(it.id, progress) }
            QuizPool.DUE -> base.filter {
                GrammarCurriculumAudit.effectiveStatus(it.id, progress) == GrammarStatus.UNDER_REVIEW
            }
            QuizPool.WEAK -> base.filter {
                val st = GrammarCurriculumAudit.effectiveStatus(it.id, progress)
                st == GrammarStatus.LEARNING || st == GrammarStatus.PRACTICING
            }
            else -> base
        }
    }

    private fun buildVocabQuestions(
        pool: List<VocabEntry>,
        allVocab: List<VocabEntry>,
        lang: AppLanguage,
        count: Int,
        rng: Random,
        listening: Boolean = false
    ): List<QuizQuestion> {
        if (pool.isEmpty()) return emptyList()
        return pool.shuffled(rng).take(count).map { entry ->
            val correct = entry.meanings.get(lang)
            val distractors = allVocab
                .filter { it.id != entry.id && it.meanings.get(lang) != correct }
                .shuffled(rng)
                .map { it.meanings.get(lang) }
                .distinct()
                .take(3)
            val options = (distractors + correct).shuffled(rng)
            QuizQuestion(
                id = "vq_${entry.id}",
                entryId = entry.id,
                promptTitle = if (listening) "🔊" else entry.word,
                promptSubtitle = if (listening) "" else entry.jlptLevel.label,
                audioText = entry.word,
                options = options,
                correctIndex = options.indexOf(correct),
                explanation = "${entry.word} (${entry.reading}) = $correct\n${entry.example.japanese}\n${entry.example.translations.get(lang)}",
                annotatedPrompt = if (listening) null else entry.furigana,
                romajiPrompt = if (listening) null else entry.romaji
            )
        }
    }

    private fun buildFillBlankQuestions(
        pool: List<VocabEntry>,
        allVocab: List<VocabEntry>,
        lang: AppLanguage,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        if (pool.isEmpty()) return emptyList()
        return pool.shuffled(rng).take(count).map { entry ->
            val blanked = entry.example.japanese.replace(entry.word, "（＿＿＿）")
            val prompt = if (blanked.contains("＿＿＿")) blanked else "「＿＿＿」 — ${entry.meanings.get(lang)}"
            val distractors = allVocab
                .filter { it.id != entry.id }
                .shuffled(rng)
                .map { it.word }
                .distinct()
                .take(3)
            val options = (distractors + entry.word).shuffled(rng)
            QuizQuestion(
                id = "fb_${entry.id}",
                entryId = entry.id,
                promptTitle = prompt,
                promptSubtitle = entry.example.translations.get(lang),
                audioText = entry.example.japanese,
                options = options,
                correctIndex = options.indexOf(entry.word),
                explanation = "${entry.word} (${entry.reading}) — ${entry.meanings.get(lang)}\n${entry.example.japanese}",
                isFillBlank = true
            )
        }
    }

    private fun buildKanjiQuestions(
        pool: List<KanjiEntry>,
        allKanji: List<KanjiEntry>,
        lang: AppLanguage,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        if (pool.isEmpty()) return emptyList()
        return pool.shuffled(rng).take(count).map { entry ->
            val correct = entry.meanings.get(lang)
            val distractors = allKanji
                .filter { it.id != entry.id && it.meanings.get(lang) != correct }
                .shuffled(rng)
                .map { it.meanings.get(lang) }
                .distinct()
                .take(3)
            val options = (distractors + correct).shuffled(rng)
            QuizQuestion(
                id = "kq_${entry.id}",
                entryId = entry.id,
                promptTitle = entry.character,
                promptSubtitle = "On: ${entry.onyomi.joinToString("・")} | Kun: ${entry.kunyomi.joinToString("・")}",
                audioText = entry.kunyomi.firstOrNull() ?: entry.onyomi.firstOrNull(),
                options = options,
                correctIndex = options.indexOf(correct),
                explanation = "${entry.character} = $correct (${entry.strokeCount} strokes, radical ${entry.radical})\n${entry.mnemonic.get(lang)}"
            )
        }
    }

    private fun buildGrammarQuestions(
        pool: List<GrammarLesson>,
        lang: AppLanguage,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        if (pool.isEmpty()) return emptyList()
        return pool.shuffled(rng).take(count).map { lesson ->
            QuizQuestion(
                id = "gq_${lesson.id}",
                entryId = lesson.id,
                promptTitle = lesson.name,
                promptSubtitle = lesson.exercise.prompt,
                audioText = lesson.examples.firstOrNull()?.japanese,
                options = lesson.exercise.options,
                correctIndex = lesson.exercise.correctIndex,
                explanation = lesson.exercise.explanation.get(lang)
            )
        }
    }

    fun buildMatchingPairs(
        vocab: List<VocabEntry>,
        lang: AppLanguage,
        count: Int = 5,
        seed: Long = System.currentTimeMillis()
    ): List<MatchingPair> = vocab.shuffled(Random(seed)).take(count).map {
        MatchingPair(
            entryId = it.id,
            japanese = it.word,
            meaning = it.meanings.get(lang),
            annotated = it.furigana,
            romaji = it.romaji
        )
    }
}
