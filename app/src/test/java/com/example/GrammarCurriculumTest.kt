package com.example

import com.example.data.curriculum.GrammarSeed
import com.example.domain.AppLanguage
import com.example.domain.GrammarCurriculumAudit
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GrammarCurriculumTest {

    @Test
    fun curriculumAuditPassesWithZeroIntegrityErrors() {
        val report = GrammarCurriculumAudit.audit(GrammarSeed.lessons)

        assertEquals("Expected 228 lessons across N5..BEYOND_N1", 228, report.totalLessons)
        assertTrue("Duplicate IDs: ${report.duplicateIds}", report.duplicateIds.isEmpty())
        assertTrue("Duplicate patterns: ${report.duplicatePatterns}", report.duplicatePatterns.isEmpty())
        assertTrue("Broken prereqs: ${report.brokenPrerequisiteIds}", report.brokenPrerequisiteIds.isEmpty())
        assertTrue("Broken related: ${report.brokenRelatedIds}", report.brokenRelatedIds.isEmpty())
        assertTrue("Order inversions: ${report.orderInversions}", report.orderInversions.isEmpty())
        assertTrue("Missing translations/furigana/romaji: ${report.missingTranslations}", report.missingTranslations.isEmpty())
        assertTrue("Missing exercises: ${report.missingExercises}", report.missingExercises.isEmpty())
        assertTrue("Audit must be clean", report.isClean)

        JlptLevel.entries.forEach { lvl ->
            assertTrue("Expected lessons for $lvl", (report.countsByLevel[lvl] ?: 0) > 0)
        }
        assertTrue(report.establishedCount > 0)
        assertTrue(report.pedagogicalCount > 0)
    }

    @Test
    fun prerequisiteGraphAndRecommendedLessonsProgressProperly() {
        val initialNext = GrammarCurriculumAudit.nextRecommendedLessons(
            lessons = GrammarSeed.lessons,
            progress = emptyMap(),
            levelFilter = JlptLevel.N5,
            limit = 3
        )
        assertTrue(initialNext.isNotEmpty())
        assertEquals("g_n5_001", initialNext.first().id)

        val progress = mapOf(
            "g_n5_001" to GrammarProgress(
                entryId = "g_n5_001",
                status = GrammarStatus.MASTERED,
                completed = true,
                known = true,
                masteryPercent = 100
            )
        )
        val afterFirst = GrammarCurriculumAudit.nextRecommendedLessons(
            lessons = GrammarSeed.lessons,
            progress = progress,
            levelFilter = JlptLevel.N5,
            limit = 5
        )
        assertFalse(afterFirst.any { it.id == "g_n5_001" })

        val dependents = GrammarCurriculumAudit.dependentsOf("g_n5_001", GrammarSeed.lessons)
        assertTrue("First N5 lesson should unlock downstream patterns", dependents.isNotEmpty())
    }

    @Test
    fun fiveStatusGrammarProgressFiltersPersonalizedQuizzes() {
        val progress = mapOf(
            "g_n5_001" to GrammarProgress(entryId = "g_n5_001", status = GrammarStatus.MASTERED, completed = true, known = true),
            "g_n5_002" to GrammarProgress(entryId = "g_n5_002", status = GrammarStatus.UNDER_REVIEW, known = true),
            "g_n5_003" to GrammarProgress(entryId = "g_n5_003", status = GrammarStatus.LEARNING),
            "g_n5_004" to GrammarProgress(entryId = "g_n5_004", status = GrammarStatus.PRACTICING)
        )

        val mastered = QuizEngine.generateQuiz(
            mode = QuizMode.GRAMMAR, pool = QuizPool.MASTERED, level = JlptLevel.N5,
            count = 5, lang = AppLanguage.EN,
            vocab = emptyList(), kanji = emptyList(), grammar = GrammarSeed.lessons, readings = emptyList(),
            vocabProgress = emptyMap(), kanjiProgress = emptyMap(), grammarProgress = progress
        )
        assertEquals(listOf("g_n5_001"), mastered.map { it.entryId })

        val due = QuizEngine.generateQuiz(
            mode = QuizMode.GRAMMAR, pool = QuizPool.DUE, level = JlptLevel.N5,
            count = 5, lang = AppLanguage.EN,
            vocab = emptyList(), kanji = emptyList(), grammar = GrammarSeed.lessons, readings = emptyList(),
            vocabProgress = emptyMap(), kanjiProgress = emptyMap(), grammarProgress = progress
        )
        assertEquals(listOf("g_n5_002"), due.map { it.entryId })

        val weak = QuizEngine.generateQuiz(
            mode = QuizMode.GRAMMAR, pool = QuizPool.WEAK, level = JlptLevel.N5,
            count = 5, lang = AppLanguage.EN,
            vocab = emptyList(), kanji = emptyList(), grammar = GrammarSeed.lessons, readings = emptyList(),
            vocabProgress = emptyMap(), kanjiProgress = emptyMap(), grammarProgress = progress
        )
        assertEquals(setOf("g_n5_003", "g_n5_004"), weak.map { it.entryId }.toSet())

        val known = QuizEngine.generateQuiz(
            mode = QuizMode.GRAMMAR, pool = QuizPool.KNOWN, level = JlptLevel.N5,
            count = 5, lang = AppLanguage.EN,
            vocab = emptyList(), kanji = emptyList(), grammar = GrammarSeed.lessons, readings = emptyList(),
            vocabProgress = emptyMap(), kanjiProgress = emptyMap(), grammarProgress = progress
        )
        assertEquals(setOf("g_n5_001", "g_n5_002"), known.map { it.entryId }.toSet())
    }
}
