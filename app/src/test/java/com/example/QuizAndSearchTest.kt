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
        assertEquals(10, ComparisonSeed.grammarComparisons.size)
        assertEquals(6, ComparisonSeed.wordComparisons.size)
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
        assertTrue(KanjiSeed.entries.size >= 15)
        assertTrue(GrammarSeed.lessons.size >= 6)
        assertTrue(ReadingSeed.passages.size >= 4)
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
}
