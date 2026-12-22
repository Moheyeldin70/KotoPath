package com.example

import com.example.domain.HepburnRomanizer
import com.example.domain.ReadingDisplayMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ReadingDisplayModeTest {

    @Test
    fun allFourModesExposeCorrectVisibilityFlags() {
        assertTrue(ReadingDisplayMode.FURIGANA_ONLY.showsFurigana)
        assertFalse(ReadingDisplayMode.FURIGANA_ONLY.showsRomaji)

        assertFalse(ReadingDisplayMode.ROMAJI_ONLY.showsFurigana)
        assertTrue(ReadingDisplayMode.ROMAJI_ONLY.showsRomaji)

        assertTrue(ReadingDisplayMode.BOTH.showsFurigana)
        assertTrue(ReadingDisplayMode.BOTH.showsRomaji)

        assertFalse(ReadingDisplayMode.NEITHER.showsFurigana)
        assertFalse(ReadingDisplayMode.NEITHER.showsRomaji)
    }

    @Test
    fun legacyFlagsMigrateSafelyToGlobalMode() {
        assertEquals(
            ReadingDisplayMode.FURIGANA_ONLY,
            ReadingDisplayMode.fromLegacyFlags(showFurigana = true, showRomaji = false)
        )
        assertEquals(
            ReadingDisplayMode.ROMAJI_ONLY,
            ReadingDisplayMode.fromLegacyFlags(showFurigana = false, showRomaji = true)
        )
        assertEquals(
            ReadingDisplayMode.BOTH,
            ReadingDisplayMode.fromLegacyFlags(showFurigana = true, showRomaji = true)
        )
        assertEquals(
            ReadingDisplayMode.NEITHER,
            ReadingDisplayMode.fromLegacyFlags(showFurigana = false, showRomaji = false)
        )
    }

    @Test
    fun fromNameParsesValidAndRejectsInvalidValues() {
        ReadingDisplayMode.entries.forEach { mode ->
            assertEquals(mode, ReadingDisplayMode.fromName(mode.name))
        }
        assertNull(ReadingDisplayMode.fromName("UNKNOWN_MODE"))
        assertNull(ReadingDisplayMode.fromName(null))
    }

    @Test
    fun hepburnRomanizerHandlesLongVowelsGeminationNasalAndKatakana() {
        assertEquals("tōkyō", HepburnRomanizer.romanizeKana("とうきょう"))
        assertEquals("kōhī", HepburnRomanizer.romanizeKana("コーヒー"))
        assertEquals("gakkō", HepburnRomanizer.romanizeKana("がっこう"))
        assertEquals("matcha", HepburnRomanizer.romanizeKana("まっちゃ"))
        assertEquals("ren'ai", HepburnRomanizer.romanizeKana("れんあい"))
        assertEquals("shin'yū", HepburnRomanizer.romanizeKana("しんゆう"))
        assertEquals("kūki", HepburnRomanizer.romanizeKana("くうき"))
        assertEquals("okāsan", HepburnRomanizer.romanizeKana("おかあさん"))
    }

    @Test
    fun annotatedRubyTokenizerHandlesMixedScriptsAndOkurigana() {
        val annotated = "毎朝[まいあさ]パンを食[た]べます。"
        val tokens = HepburnRomanizer.parseRubyTokens(annotated)
        assertEquals("毎朝", tokens[0].base)
        assertEquals("まいあさ", tokens[0].ruby)
        assertEquals("パンを", tokens[1].base)
        assertNull(tokens[1].ruby)
        assertEquals("食", tokens[2].base)
        assertEquals("た", tokens[2].ruby)
        assertEquals("べます。", tokens[3].base)
        assertNull(tokens[3].ruby)

        assertEquals("毎朝パンを食べます。", HepburnRomanizer.stripAnnotations(annotated))
        assertEquals("まいあさパンをたべます。", HepburnRomanizer.toPureKana(annotated))
        assertEquals("maiasapan'otabemasu.", HepburnRomanizer.fromAnnotated(annotated))
    }
}
