package com.example

import com.example.audio.PitchAccentData
import com.example.data.curriculum.GrammarSeed
import com.example.data.curriculum.KanjiSeed
import com.example.data.curriculum.ReadingSeed
import com.example.data.curriculum.VocabSeed
import com.example.domain.AppLanguage
import com.example.domain.ConjugationEngine
import com.example.domain.ConversationEngine
import com.example.domain.JapaneseToolsData
import com.example.domain.JlptLevel
import com.example.domain.JlptMockExamEngine
import com.example.domain.MockExamSectionType
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class UltimateFeaturesTest {

    @Test
    fun conversationAcademyHas20ValidScenariosAndDeterministicEvaluator() {
        assertEquals(20, ConversationEngine.scenarios.size)
        assertEquals(20, ConversationEngine.scenarios.map { it.id }.toSet().size)

        ConversationEngine.scenarios.forEach { scenario ->
            assertTrue("Missing title in ${scenario.id}", scenario.title.en.isNotBlank() && scenario.title.ar.isNotBlank())
            assertTrue("Missing vocab in ${scenario.id}", scenario.keyVocabulary.isNotEmpty())
            assertTrue("Missing turns in ${scenario.id}", scenario.turns.isNotEmpty())
            scenario.turns.forEach { turn ->
                assertTrue(turn.speakerJapanese.isNotBlank())
                assertTrue(turn.suggestedPolite.isNotBlank())
                assertTrue(turn.suggestedCasual.isNotBlank())
                assertTrue(turn.keyKeywords.isNotEmpty())
            }
        }

        val introTurn = ConversationEngine.scenarios.first().turns.first()
        val politeEval = ConversationEngine.evaluateLearnerReply(introTurn, introTurn.suggestedPolite)
        assertEquals(100, politeEval.matchPercent)
        assertEquals("POLITE", politeEval.registerDetected)
        assertTrue(politeEval.registerMatchesTarget)

        val casualEval = ConversationEngine.evaluateLearnerReply(introTurn, "やあ、アレックスだよ")
        assertEquals("CASUAL", casualEval.registerDetected)
        assertFalse(casualEval.registerMatchesTarget)

        val keigoEval = ConversationEngine.evaluateLearnerReply(introTurn, "よろしくお願いいたします")
        assertEquals("KEIGO", keigoEval.registerDetected)
    }

    @Test
    fun pitchAccentMinimalPairsHaveIdenticalReadingsAndDistinctDownsteps() {
        assertEquals(12, PitchAccentData.minimalPairs.size)
        PitchAccentData.minimalPairs.forEach { pair ->
            assertEquals("Reading mismatch in ${pair.id}", pair.reading, pair.first.reading)
            assertEquals("Reading mismatch in ${pair.id}", pair.reading, pair.second.reading)
            assertNotEquals("Downstep must differ in ${pair.id}", pair.first.pitch.downstep, pair.second.pitch.downstep)
            assertTrue(pair.first.carrierSentence.isNotBlank())
            assertTrue(pair.second.carrierSentence.isNotBlank())
        }
    }

    @Test
    fun mockExamGeneratorCoversN5ToN1AndScoresCorrectly() {
        assertEquals(
            listOf(JlptLevel.N5, JlptLevel.N4, JlptLevel.N3, JlptLevel.N2, JlptLevel.N1),
            JlptMockExamEngine.supportedLevels
        )

        JlptMockExamEngine.supportedLevels.forEach { level ->
            val paper = JlptMockExamEngine.generateExam(
                level = level,
                lang = AppLanguage.EN,
                vocab = VocabSeed.entries,
                kanji = KanjiSeed.entries,
                grammar = GrammarSeed.lessons,
                readings = ReadingSeed.passages,
                seed = 42L
            )
            assertEquals(level, paper.level)
            assertTrue(paper.disclaimer.contains("NOT", ignoreCase = true))
            val presentSections = paper.questions.map { it.section }.toSet()
            assertEquals(MockExamSectionType.entries.toSet(), presentSections)
            paper.questions.forEach { q ->
                assertTrue("Invalid correctIndex in ${q.id}", q.correctIndex in q.options.indices)
            }

            val allCorrectAnswers = paper.questions.associate { it.id to it.correctIndex }
            val perfectResult = JlptMockExamEngine.scoreExam(paper, allCorrectAnswers)
            assertEquals(100, perfectResult.percent)
            assertTrue(perfectResult.passed)
            assertTrue(perfectResult.weakEntryIds.isEmpty())

            val allWrongResult = JlptMockExamEngine.scoreExam(paper, emptyMap())
            assertEquals(0, allWrongResult.percent)
            assertFalse(allWrongResult.passed)
            assertTrue(allWrongResult.recommendations.isNotEmpty())
        }
    }

    @Test
    fun newQuizModesGenerateValidQuestions() {
        listOf(QuizMode.DICTATION, QuizMode.ERROR_CORRECTION, QuizMode.TRANSLATION).forEach { mode ->
            val questions = QuizEngine.generateQuiz(
                mode = mode,
                pool = QuizPool.ALL_LEVEL,
                level = JlptLevel.N5,
                count = 6,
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
            assertEquals("Unexpected count for $mode", 6, questions.size)
            questions.forEach { q ->
                assertTrue("Invalid correctIndex for $mode", q.correctIndex in q.options.indices)
                assertTrue("Options must be non-empty for $mode", q.options.size >= 2)
            }
        }
    }

    @Test
    fun toolsHubDataHasCompleteParticlesCountersTemplatesCultureAndKana() {
        assertEquals(16, JapaneseToolsData.particles.size)
        assertEquals(16, JapaneseToolsData.counters.size)
        assertEquals(6, JapaneseToolsData.sentenceTemplates.size)
        assertEquals(12, JapaneseToolsData.cultureModules.size)
        assertEquals(10, JapaneseToolsData.hiraganaRows.size)
        assertEquals(10, JapaneseToolsData.katakanaRows.size)
        assertEquals(46, JapaneseToolsData.hiraganaRows.sumOf { it.second.size })
        assertEquals(46, JapaneseToolsData.katakanaRows.sumOf { it.second.size })
        JapaneseToolsData.cultureModules.forEach { mod ->
            assertTrue("Missing keyPhraseJp in ${mod.id}", mod.keyPhraseJp.isNotBlank())
            assertTrue("Missing keyPhraseMeaning in ${mod.id}", mod.keyPhraseMeaning.isNotBlank())
        }
    }

    @Test
    fun extended15FormsReturns15NonEmptyFormsForAllVerbGroups() {
        val sampleVerbs = listOf(
            ConjugationEngine.verbs.first { it.dictionary == "書く" },
            ConjugationEngine.verbs.first { it.dictionary == "食べる" },
            ConjugationEngine.verbs.first { it.dictionary == "する" },
            ConjugationEngine.verbs.first { it.dictionary == "来る" }
        )
        sampleVerbs.forEach { verb ->
            val forms = ConjugationEngine.extended15Forms(verb)
            assertEquals("Expected 15 forms for ${verb.dictionary}", 15, forms.size)
            forms.forEach { entry ->
                assertTrue("Empty label for ${verb.dictionary}", entry.label.isNotBlank())
                assertTrue("Empty value for ${verb.dictionary} ${entry.label}", entry.value.isNotBlank())
            }
        }
    }
}
