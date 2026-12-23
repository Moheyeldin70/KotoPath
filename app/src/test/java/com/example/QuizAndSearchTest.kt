package com.example

import com.example.data.curriculum.ComparisonSeed
import com.example.data.curriculum.GrammarSeed
import com.example.data.curriculum.KanjiSeed
import com.example.data.curriculum.ReadingSeed
import com.example.data.curriculum.VocabSeed
import com.example.domain.AppLanguage
import com.example.domain.JlptLevel
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import com.example.domain.SrsStatus
import com.example.domain.VocabProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizAndSearchTest {

    @Test
    fun comparisonSeedsIncludeAllRequestedPairs() {
        assertEquals(24, ComparisonSeed.grammarComparisons.size)
        assertEquals(16, ComparisonSeed.wordComparisons.size)
        assertTrue(ComparisonSeed.grammarComparisons.any { it.left.contains("は") && it.right.contains("が") })
        assertTrue(ComparisonSeed.wordComparisons.any { it.left.contains("聞く") && it.right.contains("聴く") })
    }

    @Test
    fun curriculumCoversAllJlptLevelsThroughBeyondN1() {
        val vocabLevels = VocabSeed.entries.map { it.jlptLevel }.toSet()
        assertTrue(JlptLevel.N5 in vocabLevels)
        assertTrue(JlptLevel.N4 in vocabLevels)
        assertTrue(JlptLevel.N3 in vocabLevels)
        assertTrue(JlptLevel.N2 in vocabLevels)
        assertTrue(JlptLevel.N1 in vocabLevels)
        assertTrue(JlptLevel.BEYOND_N1 in vocabLevels)
        assertTrue(KanjiSeed.entries.size >= 115)
        assertEquals(KanjiSeed.entries.size, KanjiSeed.entries.map { it.character }.toSet().size)
        assertTrue(GrammarSeed.lessons.size >= 200)
        assertTrue(ReadingSeed.passages.size >= 45)
        assertEquals(ReadingSeed.passages.size, ReadingSeed.passages.map { it.id }.toSet().size)
        val readingLevels = ReadingSeed.passages.map { it.jlptLevel }.toSet()
        JlptLevel.entries.forEach { lvl ->
            assertTrue("Missing reading passages for $lvl", lvl in readingLevels)
        }
        ReadingSeed.passages.forEach { p ->
            assertTrue("Empty sentences in ${p.id}", p.sentences.isNotEmpty())
            assertTrue("Expected at least 2 questions in ${p.id}", p.questions.size >= 2)
            p.sentences.forEach { s ->
                assertTrue("Missing furigana in ${p.id}", s.furigana.isNotBlank())
                assertTrue("Missing AR translation in ${p.id}", s.translation.ar.isNotBlank())
                assertTrue("Missing FR translation in ${p.id}", s.translation.fr.isNotBlank())
                assertTrue("Missing DE translation in ${p.id}", s.translation.de.isNotBlank())
                assertTrue("Missing ES translation in ${p.id}", s.translation.es.isNotBlank())
                assertTrue("Missing ZH translation in ${p.id}", s.translation.zh.isNotBlank())
            }
            p.questions.forEach { q ->
                assertTrue("Invalid correctIndex in ${p.id}", q.correctIndex in q.options.indices)
                assertTrue("Missing AR explanation in ${p.id}", q.explanation.ar.isNotBlank())
            }
        }
    }

    @Test
    fun quizGeneratorExcludesSuspendedItems() {
        val n5 = VocabSeed.entries.filter { it.jlptLevel == JlptLevel.N5 }
        val suspendedId = n5.first().id
        val progress = mapOf(suspendedId to VocabProgress(entryId = suspendedId, status = SrsStatus.SUSPENDED))

        val questions = QuizEngine.generateQuiz(
            mode = QuizMode.VOCAB,
            pool = QuizPool.ALL_LEVEL,
            level = JlptLevel.N5,
            count = 10,
            lang = AppLanguage.EN,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = progress,
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap()
        )
        assertTrue(questions.isNotEmpty())
        assertFalse(questions.any { it.entryId == suspendedId })
    }

    @Test
    fun quizGeneratorRespectsCustomListPool() {
        val targetIds = VocabSeed.entries.take(3).map { it.id }.toSet()
        val questions = QuizEngine.generateQuiz(
            mode = QuizMode.VOCAB,
            pool = QuizPool.CUSTOM_LIST,
            level = null,
            count = 5,
            lang = AppLanguage.AR,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            customListItemIds = targetIds
        )
        assertTrue(questions.isNotEmpty())
        assertTrue(questions.all { it.entryId in targetIds })
    }

    @Test
    fun matchingPairsProducesUniqueEntries() {
        val n5 = VocabSeed.entries.filter { it.jlptLevel == JlptLevel.N5 }
        val pairs = QuizEngine.buildMatchingPairs(
            vocab = n5,
            lang = AppLanguage.FR,
            count = 5
        )
        assertTrue(pairs.isNotEmpty())
        assertEquals(pairs.size, pairs.map { it.entryId }.toSet().size)
    }

    @Test
    fun sentenceAndSentenceListeningQuizzesGenerateValidItems() {
        val sentenceQuiz = QuizEngine.generateQuiz(
            mode = QuizMode.SENTENCES,
            pool = QuizPool.ALL_LEVEL,
            level = JlptLevel.N5,
            count = 12,
            lang = AppLanguage.AR,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = 42L
        )
        assertEquals(12, sentenceQuiz.size)
        sentenceQuiz.forEach { q ->
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.correctIndex in q.options.indices)
            assertTrue(!q.audioText.isNullOrBlank())
            assertTrue(!q.annotatedPrompt.isNullOrBlank())
        }

        val listeningQuiz = QuizEngine.generateQuiz(
            mode = QuizMode.SENTENCE_LISTENING,
            pool = QuizPool.ALL_LEVEL,
            level = JlptLevel.N4,
            count = 10,
            lang = AppLanguage.EN,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = 99L
        )
        assertEquals(10, listeningQuiz.size)
        listeningQuiz.forEach { q ->
            assertEquals(4, q.options.size)
            assertTrue(q.annotatedPrompt == null)
            assertTrue(!q.audioText.isNullOrBlank())
            assertTrue(q.explanation.contains(q.audioText!!))
        }
    }

    @Test
    fun readingAndMixedQuizzesIncludePassagesAndSentences() {
        val readingQuiz = QuizEngine.generateQuiz(
            mode = QuizMode.READING,
            pool = QuizPool.ALL_LEVEL,
            level = null,
            count = 20,
            lang = AppLanguage.EN,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = 7L
        )
        assertEquals(20, readingQuiz.size)
        assertTrue(readingQuiz.all { !it.annotatedPrompt.isNullOrBlank() && !it.audioText.isNullOrBlank() })

        val mixedQuiz = QuizEngine.generateQuiz(
            mode = QuizMode.MIXED,
            pool = QuizPool.ALL_LEVEL,
            level = null,
            count = 10,
            lang = AppLanguage.AR,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = 123L
        )
        assertEquals(10, mixedQuiz.size)
        assertTrue("Mixed quiz should include sentence questions", mixedQuiz.any { it.id.startsWith("sq_") })
        assertTrue("Mixed quiz should include reading questions", mixedQuiz.any { it.id.endsWith("_mix") })
    }

    @Test
    fun conjugationAndSentenceOrderQuizzesGenerateValidItems() {
        val conjQuiz = QuizEngine.generateQuiz(
            mode = QuizMode.CONJUGATION,
            pool = QuizPool.ALL_LEVEL,
            level = JlptLevel.N5,
            count = 10,
            lang = AppLanguage.EN,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = 55L
        )
        assertEquals(10, conjQuiz.size)
        conjQuiz.forEach { q ->
            assertEquals(4, q.options.size)
            assertEquals(4, q.options.toSet().size)
            assertTrue(q.correctIndex in q.options.indices)
            assertTrue(!q.audioText.isNullOrBlank())
        }

        val orderQuiz = QuizEngine.generateQuiz(
            mode = QuizMode.SENTENCE_ORDER,
            pool = QuizPool.ALL_LEVEL,
            level = null,
            count = 10,
            lang = AppLanguage.AR,
            vocab = VocabSeed.entries,
            kanji = KanjiSeed.entries,
            grammar = GrammarSeed.lessons,
            readings = ReadingSeed.passages,
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap(),
            seed = 77L
        )
        assertEquals(10, orderQuiz.size)
        orderQuiz.forEach { q ->
            assertTrue(q.sentenceFragments.size >= 3)
            assertTrue(!q.correctOrderSentence.isNullOrBlank())
            assertEquals(q.correctOrderSentence!!.length, q.sentenceFragments.sumOf { it.length })
        }
    }
}
