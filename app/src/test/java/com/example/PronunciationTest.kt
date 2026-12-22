package com.example

import com.example.audio.CharMatchStatus
import com.example.audio.PitchAccentData
import com.example.audio.PitchPatternType
import com.example.audio.SpeechComparisonEngine
import com.example.data.curriculum.VocabSeed
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PronunciationTest {

    @Test
    fun moraSplitterCombinesPalatalizedDigraphs() {
        val morae = PitchAccentData.splitMorae("べんきょう")
        assertEquals(listOf("べ", "ん", "きょ", "う"), morae)
    }

    @Test
    fun pitchContourMatchesTokyoStandardPatterns() {
        // Heiban [0]: L H H (particle stays H -> particleDrops = false)
        val (heiban, hDrops) = PitchAccentData.buildContour(3, 0)
        assertEquals(listOf(false, true, true), heiban)
        assertEquals(false, hDrops)
        assertEquals(PitchPatternType.HEIBAN, PitchAccentData.classifyPattern(3, 0))

        // Atamadaka [1]: H L L
        val (atama, _) = PitchAccentData.buildContour(3, 1)
        assertEquals(listOf(true, false, false), atama)
        assertEquals(PitchPatternType.ATAMADAKA, PitchAccentData.classifyPattern(3, 1))

        // Nakadaka [2] on 3 morae: L H L
        val (naka, _) = PitchAccentData.buildContour(3, 2)
        assertEquals(listOf(false, true, false), naka)
        assertEquals(PitchPatternType.NAKADAKA, PitchAccentData.classifyPattern(3, 2))

        // Odaka [2] on 2 morae: L H (particle drops -> true)
        val (odaka, oDrops) = PitchAccentData.buildContour(2, 2)
        assertEquals(listOf(false, true), odaka)
        assertEquals(true, oDrops)
        assertEquals(PitchPatternType.ODAKA, PitchAccentData.classifyPattern(2, 2))
    }

    @Test
    fun pitchAccentDataProvidesVerifiedEntriesForCoreVocab() {
        val taberu = PitchAccentData.forVocab("v_n5_001")
        assertNotNull(taberu)
        assertEquals(2, taberu?.downstep)
        assertTrue(VocabSeed.entries.count { PitchAccentData.forVocab(it.id) != null } >= 30)
    }

    @Test
    fun kanjiReadingExamplesExistForCoreKanji() {
        val hiExamples = PitchAccentData.readingExamplesFor("k_n5_001", listOf("ニチ"), listOf("ひ"))
        assertTrue(hiExamples.size >= 3)
        assertTrue(hiExamples.any { it.word == "日本" })
    }

    @Test
    fun speechComparisonNormalizesKatakanaAndPunctuation() {
        assertEquals("たべる", SpeechComparisonEngine.normalize("タベル。"))
        val exact = SpeechComparisonEngine.compare("食べる", "たべる", "タベル")
        assertEquals(100, exact.matchPercent)
        assertTrue(exact.mismatchedChars.isEmpty())
    }

    @Test
    fun speechComparisonHighlightsMismatchedCharacters() {
        val partial = SpeechComparisonEngine.compare("たべる", "たべる", "たまる")
        assertTrue(partial.matchPercent in 40..90)
        assertTrue(partial.tokens.any { it.status == CharMatchStatus.MISMATCH || it.status == CharMatchStatus.MISSING })
        assertTrue(partial.mismatchedChars.isNotEmpty())
    }
}
