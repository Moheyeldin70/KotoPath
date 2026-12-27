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
            QuizMode.CONJUGATION -> {
                questions += buildConjugationQuestions(level, count, lang, rng)
            }
            QuizMode.SENTENCE_ORDER -> {
                questions += buildSentenceOrderQuestions(level, count, lang, rng)
            }
            QuizMode.SENTENCES -> {
                questions += buildSentenceQuestions(
                    vocab = filteredVocab,
                    allVocab = vocab,
                    grammar = filteredGrammar,
                    allGrammar = grammar,
                    readings = readings,
                    level = level,
                    excludedIds = excludedIds,
                    lang = lang,
                    count = count,
                    rng = rng,
                    listening = false
                )
            }
            QuizMode.SENTENCE_LISTENING -> {
                questions += buildSentenceQuestions(
                    vocab = filteredVocab,
                    allVocab = vocab,
                    grammar = filteredGrammar,
                    allGrammar = grammar,
                    readings = readings,
                    level = level,
                    excludedIds = excludedIds,
                    lang = lang,
                    count = count,
                    rng = rng,
                    listening = true
                )
            }
            QuizMode.READING -> {
                val eligibleReadings = readings.filter {
                    (level == null || it.jlptLevel == level) && it.id !in excludedIds
                }.ifEmpty { readings.filter { it.id !in excludedIds } }
                eligibleReadings.shuffled(rng).forEach { passage ->
                    val passageText = passage.sentences.joinToString("\n") { it.japanese }
                    val passageFurigana = passage.sentences.joinToString("\n") { it.furigana }
                    passage.questions.forEachIndexed { idx, q ->
                        if (questions.size < count) {
                            questions += QuizQuestion(
                                id = "${passage.id}_q$idx",
                                entryId = passage.id,
                                promptTitle = passage.title,
                                promptSubtitle = q.question.get(lang),
                                audioText = passageText,
                                options = q.options,
                                correctIndex = q.correctIndex,
                                explanation = q.explanation.get(lang),
                                annotatedPrompt = passageFurigana
                            )
                        }
                    }
                }
            }
            QuizMode.MIXED -> {
                val sCount = if (count >= 5) maxOf(1, count / 4) else 0
                val rCount = if (count >= 5) 1 else 0
                val remaining = (count - sCount - rCount).coerceAtLeast(1)
                val vCount = maxOf(1, remaining / 2)
                val kCount = maxOf(1, remaining / 4)
                val gCount = maxOf(0, remaining - vCount - kCount)
                questions += buildVocabQuestions(filteredVocab, vocab, lang, vCount, rng)
                questions += buildKanjiQuestions(filteredKanji, kanji, lang, kCount, rng)
                if (gCount > 0) {
                    questions += buildGrammarQuestions(filteredGrammar, lang, gCount, rng)
                }
                if (sCount > 0) {
                    questions += buildSentenceQuestions(
                        vocab = filteredVocab,
                        allVocab = vocab,
                        grammar = filteredGrammar,
                        allGrammar = grammar,
                        readings = readings,
                        level = level,
                        excludedIds = excludedIds,
                        lang = lang,
                        count = sCount,
                        rng = rng,
                        listening = false
                    )
                }
                if (rCount > 0) {
                    val eligibleReadings = readings.filter {
                        (level == null || it.jlptLevel == level) && it.id !in excludedIds
                    }.ifEmpty { readings.filter { it.id !in excludedIds } }
                    eligibleReadings.shuffled(rng).firstOrNull()?.let { passage ->
                        val q = passage.questions.firstOrNull()
                        if (q != null) {
                            questions += QuizQuestion(
                                id = "${passage.id}_mix",
                                entryId = passage.id,
                                promptTitle = passage.title,
                                promptSubtitle = q.question.get(lang),
                                audioText = passage.sentences.joinToString("\n") { it.japanese },
                                options = q.options,
                                correctIndex = q.correctIndex,
                                explanation = q.explanation.get(lang),
                                annotatedPrompt = passage.sentences.joinToString("\n") { it.furigana }
                            )
                        }
                    }
                }
                questions.shuffle(rng)
            }
            QuizMode.DICTATION -> {
                questions += buildDictationQuestions(filteredVocab, vocab, lang, count, rng)
            }
            QuizMode.ERROR_CORRECTION -> {
                questions += buildErrorCorrectionQuestions(filteredGrammar, level, lang, count, rng)
            }
            QuizMode.TRANSLATION -> {
                questions += buildTranslationQuestions(filteredVocab, vocab, lang, count, rng)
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

    private data class SentenceCandidate(
        val id: String,
        val entryId: String,
        val japanese: String,
        val furigana: String,
        val romaji: String,
        val translation: String,
        val sourceLabel: String,
        val levelLabel: String
    )

    private fun buildSentenceQuestions(
        vocab: List<VocabEntry>,
        allVocab: List<VocabEntry>,
        grammar: List<GrammarLesson>,
        allGrammar: List<GrammarLesson>,
        readings: List<ReadingPassage>,
        level: JlptLevel?,
        excludedIds: Set<String>,
        lang: AppLanguage,
        count: Int,
        rng: Random,
        listening: Boolean
    ): List<QuizQuestion> {
        fun collectCandidates(
            vList: List<VocabEntry>,
            gList: List<GrammarLesson>,
            rList: List<ReadingPassage>
        ): List<SentenceCandidate> = buildList {
            rList.forEach { p ->
                p.sentences.forEachIndexed { i, s ->
                    add(
                        SentenceCandidate(
                            id = "${p.id}_s$i",
                            entryId = p.id,
                            japanese = s.japanese,
                            furigana = s.furigana,
                            romaji = "",
                            translation = s.translation.get(lang),
                            sourceLabel = p.title,
                            levelLabel = p.jlptLevel.label
                        )
                    )
                }
            }
            gList.forEach { g ->
                g.examples.forEachIndexed { i, ex ->
                    add(
                        SentenceCandidate(
                            id = "${g.id}_e$i",
                            entryId = g.id,
                            japanese = ex.japanese,
                            furigana = ex.furigana,
                            romaji = ex.romaji,
                            translation = ex.translations.get(lang),
                            sourceLabel = g.name.substringBefore(" ("),
                            levelLabel = g.jlptLevel.label
                        )
                    )
                }
            }
            vList.forEach { v ->
                if (v.example.japanese.isNotBlank()) {
                    add(
                        SentenceCandidate(
                            id = "${v.id}_ex",
                            entryId = v.id,
                            japanese = v.example.japanese,
                            furigana = v.example.furigana.ifBlank { v.example.japanese },
                            romaji = v.example.romaji,
                            translation = v.example.translations.get(lang),
                            sourceLabel = v.word,
                            levelLabel = v.jlptLevel.label
                        )
                    )
                }
            }
        }.filter { it.japanese.isNotBlank() && it.translation.isNotBlank() }
            .distinctBy { it.japanese }

        val eligibleReadings = readings.filter {
            (level == null || it.jlptLevel == level) && it.id !in excludedIds
        }
        val poolCandidates = collectCandidates(vocab, grammar, eligibleReadings)
            .ifEmpty { collectCandidates(allVocab, allGrammar, readings.filter { it.id !in excludedIds }) }
        if (poolCandidates.isEmpty()) return emptyList()

        val allTranslationsPool = collectCandidates(allVocab, allGrammar, readings)
        return poolCandidates.shuffled(rng).take(count).map { cand ->
            val distractors = allTranslationsPool
                .filter { it.translation != cand.translation }
                .shuffled(rng)
                .map { it.translation }
                .distinct()
                .take(3)
            val options = (distractors + cand.translation).shuffled(rng)
            QuizQuestion(
                id = (if (listening) "slq_" else "sq_") + cand.id,
                entryId = cand.entryId,
                promptTitle = if (listening) "🔊" else cand.japanese,
                promptSubtitle = if (listening) "${cand.levelLabel} · Listen & choose the meaning" else "${cand.levelLabel} · ${cand.sourceLabel}",
                audioText = cand.japanese,
                options = options,
                correctIndex = options.indexOf(cand.translation),
                explanation = buildString {
                    append(cand.japanese)
                    if (cand.romaji.isNotBlank()) append("\n${cand.romaji}")
                    append("\n${cand.translation}")
                },
                annotatedPrompt = if (listening) null else cand.furigana,
                romajiPrompt = if (listening || cand.romaji.isBlank()) null else cand.romaji
            )
        }
    }

    private fun buildConjugationQuestions(
        level: JlptLevel?,
        count: Int,
        lang: AppLanguage,
        rng: Random
    ): List<QuizQuestion> {
        val pool = ConjugationEngine.verbs.filter { level == null || it.jlptLevel == level }
            .ifEmpty { ConjugationEngine.verbs }
        val forms = ConjugationForm.entries.filter { it != ConjugationForm.DICTIONARY }
        val pairs = buildList {
            pool.forEach { verb ->
                forms.forEach { form -> add(verb to form) }
            }
        }
        return pairs.shuffled(rng).take(count).mapIndexed { idx, (verb, form) ->
            val correct = ConjugationEngine.conjugate(verb, form)
            val distractors = ConjugationEngine.generateDistractors(verb, form, rng)
            val options = (distractors + correct.value).shuffled(rng)
            val formLabel = if (lang == AppLanguage.AR) form.labelAr else form.labelEn
            QuizQuestion(
                id = "cjq_${verb.id}_${form.name}_$idx",
                entryId = verb.id,
                promptTitle = verb.dictionary,
                promptSubtitle = "${verb.jlptLevel.label} · ${verb.meaning.get(lang)} → $formLabel",
                audioText = correct.value,
                options = options,
                correctIndex = options.indexOf(correct.value),
                explanation = "${verb.dictionary} (${verb.reading}) → ${correct.value} (${correct.reading} / ${correct.romaji})\n${form.hint}",
                annotatedPrompt = verb.furigana,
                romajiPrompt = verb.meaning.get(lang)
            )
        }
    }

    private fun buildSentenceOrderQuestions(
        level: JlptLevel?,
        count: Int,
        lang: AppLanguage,
        rng: Random
    ): List<QuizQuestion> {
        val pool = ConjugationEngine.sentenceOrderItems.filter { level == null || it.jlptLevel == level }
            .ifEmpty { ConjugationEngine.sentenceOrderItems }
        val promptHint = if (lang == AppLanguage.AR) "رتّب المقاطع لتكوين الجملة" else "Arrange the phrases"
        return pool.shuffled(rng).take(count).map { item ->
            var shuffled = item.fragments.shuffled(rng)
            if (item.fragments.size > 1 && shuffled == item.fragments) {
                shuffled = item.fragments.drop(1) + item.fragments.first()
            }
            QuizQuestion(
                id = "soq_${item.id}",
                entryId = item.id,
                promptTitle = item.translation.get(lang),
                promptSubtitle = "${item.jlptLevel.label} · $promptHint",
                audioText = item.fullSentence,
                options = listOf(item.fullSentence),
                correctIndex = 0,
                explanation = "${item.fullSentence}\n${item.romaji}\n${item.translation.get(lang)}",
                annotatedPrompt = item.furigana,
                romajiPrompt = item.romaji,
                sentenceFragments = shuffled,
                correctOrderSentence = item.fullSentence
            )
        }
    }

    private fun buildDictationQuestions(
        pool: List<VocabEntry>,
        allVocab: List<VocabEntry>,
        lang: AppLanguage,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        val source = pool.ifEmpty { allVocab }
        if (source.isEmpty()) return emptyList()
        return source.shuffled(rng).take(count).map { entry ->
            val distractors = allVocab
                .filter { it.id != entry.id && it.reading != entry.reading }
                .shuffled(rng)
                .map { it.reading }
                .distinct()
                .take(3)
            val options = (distractors + entry.reading).shuffled(rng)
            QuizQuestion(
                id = "dict_${entry.id}",
                entryId = entry.id,
                promptTitle = "🎧 Dictation",
                promptSubtitle = "${entry.jlptLevel.label} · Listen and select the exact Japanese kana spelling",
                audioText = entry.word,
                options = options,
                correctIndex = options.indexOf(entry.reading),
                explanation = "${entry.word} (${entry.reading} / ${entry.romaji}) = ${entry.meanings.get(lang)}"
            )
        }
    }

    private fun buildErrorCorrectionQuestions(
        grammarPool: List<GrammarLesson>,
        level: JlptLevel?,
        lang: AppLanguage,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        val curated = listOf(
            Triple(JlptLevel.N5, "学校は行きます。(to school)", listOf("学校に行きます。", "学校は行きます。", "学校が行きます。", "学校で行きます。") to 0),
            Triple(JlptLevel.N5, "水は飲みます。(drink water)", listOf("水を飲みます。", "水に飲みます。", "水で飲みます。", "水へ飲みます。") to 0),
            Triple(JlptLevel.N5, "図書館に勉強します。(study at library)", listOf("図書館で勉強します。", "図書館を勉強します。", "図書館へ勉強します。", "図書館の勉強します。") to 0),
            Triple(JlptLevel.N4, "雨を降っています。(it is raining)", listOf("雨が降っています。", "雨で降っています。", "雨に降っています。", "雨へ降っています。") to 0),
            Triple(JlptLevel.N4, "日本語を話しますことができます。", listOf("日本語を話すことができます。", "日本語が話しますことができます。", "日本語に話すことができます。", "日本語で話したことができます。") to 0),
            Triple(JlptLevel.N4, "駅に行くのために走りました。", listOf("駅に行くために走りました。", "駅に行くのに走りました。", "駅に行きために走りました。", "駅に行けばために走りました。") to 0),
            Triple(JlptLevel.N3, "時間があるだのに遅れました。", listOf("時間があるのに遅れました。", "時間があるだのに遅れました。", "時間があらのに遅れました。", "時間があるのだから遅れました。") to 0),
            Triple(JlptLevel.N3, "努力するのによって成功した。", listOf("努力することによって成功した。", "努力するためによって成功した。", "努力したによって成功した。", "努力するをよって成功した。") to 0),
            Triple(JlptLevel.N2, "彼に会うのに対してお礼を言った。", listOf("彼に会った際にお礼を言った。", "彼に会うのに対してお礼を言った。", "彼に会うにわたってお礼を言った。", "彼に会うをめぐってお礼を言った。") to 0),
            Triple(JlptLevel.N1, "反対意見をよそに、彼は強行した。", listOf("反対意見をよそに、彼は強行した。", "反対意見をもろとも、彼は強行した。", "反対意見にかわらず、彼は強行した。", "反対意見にまつわり、彼は強行した。") to 0)
        ).filter { level == null || it.first == level }.ifEmpty {
            listOf(
                Triple(JlptLevel.N5, "学校は行きます。(to school)", listOf("学校に行きます。", "学校は行きます。", "学校が行きます。", "学校で行きます。") to 0),
                Triple(JlptLevel.N4, "雨を降っています。(it is raining)", listOf("雨が降っています。", "雨で降っています。", "雨に降っています。", "雨へ降っています。") to 0),
                Triple(JlptLevel.N3, "時間があるだのに遅れました。", listOf("時間があるのに遅れました。", "時間があるだのに遅れました。", "時間があらのに遅れました。", "時間があるのだから遅れました。") to 0)
            )
        }
        val items = mutableListOf<QuizQuestion>()
        curated.shuffled(rng).take(count).forEachIndexed { idx, (lvl, prompt, pair) ->
            val (rawOpts, correctIdx) = pair
            val correctText = rawOpts[correctIdx]
            val opts = rawOpts.shuffled(rng)
            items += QuizQuestion(
                id = "err_${lvl.name}_$idx",
                entryId = "err_${lvl.name}_$idx",
                promptTitle = "Find the Natural Sentence",
                promptSubtitle = "${lvl.label} · Fix: $prompt",
                audioText = correctText,
                options = opts,
                correctIndex = opts.indexOf(correctText),
                explanation = "Natural Japanese: $correctText"
            )
        }
        if (items.size < count) {
            items += buildGrammarQuestions(grammarPool, lang, count - items.size, rng)
        }
        return items.take(count)
    }

    private fun buildTranslationQuestions(
        pool: List<VocabEntry>,
        allVocab: List<VocabEntry>,
        lang: AppLanguage,
        count: Int,
        rng: Random
    ): List<QuizQuestion> {
        val source = pool.ifEmpty { allVocab }
        if (source.isEmpty()) return emptyList()
        return source.shuffled(rng).take(count).map { entry ->
            val promptMeaning = entry.meanings.get(lang)
            val distractors = allVocab
                .filter { it.id != entry.id && it.word != entry.word }
                .shuffled(rng)
                .map { it.word }
                .distinct()
                .take(3)
            val options = (distractors + entry.word).shuffled(rng)
            QuizQuestion(
                id = "tr_${entry.id}",
                entryId = entry.id,
                promptTitle = promptMeaning,
                promptSubtitle = "${entry.jlptLevel.label} · Translate into Japanese",
                audioText = entry.word,
                options = options,
                correctIndex = options.indexOf(entry.word),
                explanation = "$promptMeaning → ${entry.word} (${entry.reading} / ${entry.romaji})"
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
