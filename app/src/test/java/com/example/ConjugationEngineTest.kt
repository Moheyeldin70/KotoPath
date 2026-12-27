package com.example

import com.example.domain.ConjugationEngine
import com.example.domain.ConjugationForm
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class ConjugationEngineTest {

    private fun verbByDict(dict: String) =
        ConjugationEngine.verbs.first { it.dictionary == dict }

    @Test
    fun godanVerbsConjugateAllTwelveFormsAccurately() {
        val kaku = verbByDict("書く")
        assertEquals("書きます", ConjugationEngine.conjugate(kaku, ConjugationForm.MASU).value)
        assertEquals("書かない", ConjugationEngine.conjugate(kaku, ConjugationForm.NEGATIVE).value)
        assertEquals("書いて", ConjugationEngine.conjugate(kaku, ConjugationForm.TE).value)
        assertEquals("書いた", ConjugationEngine.conjugate(kaku, ConjugationForm.TA).value)
        assertEquals("書ける", ConjugationEngine.conjugate(kaku, ConjugationForm.POTENTIAL).value)
        assertEquals("書かれる", ConjugationEngine.conjugate(kaku, ConjugationForm.PASSIVE).value)
        assertEquals("書かせる", ConjugationEngine.conjugate(kaku, ConjugationForm.CAUSATIVE).value)
        assertEquals("書かされる", ConjugationEngine.conjugate(kaku, ConjugationForm.CAUSATIVE_PASSIVE).value)
        assertEquals("書こう", ConjugationEngine.conjugate(kaku, ConjugationForm.VOLITIONAL).value)
        assertEquals("書け", ConjugationEngine.conjugate(kaku, ConjugationForm.IMPERATIVE).value)
        assertEquals("書けば", ConjugationEngine.conjugate(kaku, ConjugationForm.CONDITIONAL_BA).value)

        // Special te/ta forms
        assertEquals("行って", ConjugationEngine.conjugate(verbByDict("行く"), ConjugationForm.TE).value)
        assertEquals("行った", ConjugationEngine.conjugate(verbByDict("行く"), ConjugationForm.TA).value)
        assertEquals("泳いで", ConjugationEngine.conjugate(verbByDict("泳ぐ"), ConjugationForm.TE).value)
        assertEquals("読んで", ConjugationEngine.conjugate(verbByDict("読む"), ConjugationForm.TE).value)
        assertEquals("話して", ConjugationEngine.conjugate(verbByDict("話す"), ConjugationForm.TE).value)
        assertEquals("話させられる", ConjugationEngine.conjugate(verbByDict("話す"), ConjugationForm.CAUSATIVE_PASSIVE).value)
        assertEquals("待って", ConjugationEngine.conjugate(verbByDict("待つ"), ConjugationForm.TE).value)
        assertEquals("死んで", ConjugationEngine.conjugate(verbByDict("死ぬ"), ConjugationForm.TE).value)
        assertEquals("遊んで", ConjugationEngine.conjugate(verbByDict("遊ぶ"), ConjugationForm.TE).value)
        assertEquals("買って", ConjugationEngine.conjugate(verbByDict("買う"), ConjugationForm.TE).value)
        assertEquals("帰って", ConjugationEngine.conjugate(verbByDict("帰る"), ConjugationForm.TE).value)
    }

    @Test
    fun ichidanAndIrregularVerbsConjugateAccurately() {
        val taberu = verbByDict("食べる")
        assertEquals(12, ConjugationEngine.conjugateAll(taberu).size)
        assertEquals("食べます", ConjugationEngine.conjugate(taberu, ConjugationForm.MASU).value)
        assertEquals("食べない", ConjugationEngine.conjugate(taberu, ConjugationForm.NEGATIVE).value)
        assertEquals("食べて", ConjugationEngine.conjugate(taberu, ConjugationForm.TE).value)
        assertEquals("食べられる", ConjugationEngine.conjugate(taberu, ConjugationForm.POTENTIAL).value)
        assertEquals("食べさせる", ConjugationEngine.conjugate(taberu, ConjugationForm.CAUSATIVE).value)
        assertEquals("食べさせられる", ConjugationEngine.conjugate(taberu, ConjugationForm.CAUSATIVE_PASSIVE).value)
        assertEquals("食べよう", ConjugationEngine.conjugate(taberu, ConjugationForm.VOLITIONAL).value)
        assertEquals("食べろ", ConjugationEngine.conjugate(taberu, ConjugationForm.IMPERATIVE).value)
        assertEquals("食べれば", ConjugationEngine.conjugate(taberu, ConjugationForm.CONDITIONAL_BA).value)

        val miru = verbByDict("見る")
        assertEquals("見て", ConjugationEngine.conjugate(miru, ConjugationForm.TE).value)
        assertEquals("見ない", ConjugationEngine.conjugate(miru, ConjugationForm.NEGATIVE).value)

        val suru = verbByDict("する")
        assertEquals("して", ConjugationEngine.conjugate(suru, ConjugationForm.TE).value)
        assertEquals("できる", ConjugationEngine.conjugate(suru, ConjugationForm.POTENTIAL).value)
        assertEquals("される", ConjugationEngine.conjugate(suru, ConjugationForm.PASSIVE).value)
        assertEquals("しよう", ConjugationEngine.conjugate(suru, ConjugationForm.VOLITIONAL).value)

        val kuru = verbByDict("来る")
        assertEquals("きます", ConjugationEngine.conjugate(kuru, ConjugationForm.MASU).reading)
        assertEquals("こない", ConjugationEngine.conjugate(kuru, ConjugationForm.NEGATIVE).reading)
        assertEquals("きて", ConjugationEngine.conjugate(kuru, ConjugationForm.TE).reading)
        assertEquals("こい", ConjugationEngine.conjugate(kuru, ConjugationForm.IMPERATIVE).reading)
        assertEquals("くれば", ConjugationEngine.conjugate(kuru, ConjugationForm.CONDITIONAL_BA).reading)

        val benkyou = verbByDict("勉強する")
        assertEquals("勉強して", ConjugationEngine.conjugate(benkyou, ConjugationForm.TE).value)
        assertEquals("勉強できる", ConjugationEngine.conjugate(benkyou, ConjugationForm.POTENTIAL).value)
    }

    @Test
    fun distractorsAreUniqueAndExcludeCorrectAnswer() {
        val rng = Random(1234L)
        ConjugationEngine.verbs.forEach { verb ->
            val target = ConjugationForm.TE
            val correct = ConjugationEngine.conjugate(verb, target).value
            val distractors = ConjugationEngine.generateDistractors(verb, target, rng)
            assertEquals("Expected 3 distractors for ${verb.dictionary}", 3, distractors.size)
            assertEquals("Distractors must be unique for ${verb.dictionary}", 3, distractors.toSet().size)
            assertFalse("Distractors must not include correct answer for ${verb.dictionary}", correct in distractors)
        }
    }

    @Test
    fun sentenceOrderItemsJoinToExactFullSentenceWithAllTranslations() {
        assertEquals(130, ConjugationEngine.sentenceOrderItems.size)
        assertEquals(130, ConjugationEngine.sentenceOrderItems.map { it.id }.toSet().size)
        ConjugationEngine.sentenceOrderItems.forEach { item ->
            assertTrue("Need at least 3 fragments in ${item.id}", item.fragments.size >= 3)
            assertEquals("Fragments mismatch fullSentence in ${item.id}", item.fullSentence, item.fragments.joinToString(""))
            assertTrue("Missing furigana in ${item.id}", item.furigana.isNotBlank())
            assertTrue("Missing romaji in ${item.id}", item.romaji.isNotBlank())
            assertTrue("Missing EN translation in ${item.id}", item.translation.en.isNotBlank())
            assertTrue("Missing AR translation in ${item.id}", item.translation.ar.isNotBlank())
            assertTrue("Missing FR translation in ${item.id}", item.translation.fr.isNotBlank())
            assertTrue("Missing DE translation in ${item.id}", item.translation.de.isNotBlank())
            assertTrue("Missing ES translation in ${item.id}", item.translation.es.isNotBlank())
            assertTrue("Missing ZH translation in ${item.id}", item.translation.zh.isNotBlank())
        }
    }
}
