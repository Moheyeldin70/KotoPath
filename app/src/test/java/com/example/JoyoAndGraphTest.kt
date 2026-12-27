package com.example

import com.example.data.curriculum.KanjiJsonImporter
import com.example.data.curriculum.KanjiSeed
import com.example.data.curriculum.VocabJsonImporter
import com.example.domain.AppLanguage
import com.example.domain.MultiText
import com.example.domain.VocabKanjiGraph
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class JoyoAndGraphTest {

    private fun resolveVocabDir(): File {
        val candidates = listOf(File("src/main/assets/vocab"), File("app/src/main/assets/vocab"))
        return candidates.firstOrNull { it.exists() && File(it, "manifest.json").exists() }
            ?: error("Could not locate assets/vocab from ${File(".").absolutePath}")
    }

    private fun resolveJoyoFile(): File {
        val candidates = listOf(
            File("src/main/assets/kanji/joyo_kanji.json"),
            File("app/src/main/assets/kanji/joyo_kanji.json")
        )
        return candidates.firstOrNull { it.exists() }
            ?: error("Could not locate assets/kanji/joyo_kanji.json from ${File(".").absolutePath}")
    }

    @Test
    fun joyoKanjiAssetLoadsExactly2136AndPreservesAllSeedIds() {
        val result = KanjiJsonImporter.loadFromFile(resolveJoyoFile(), KanjiSeed.entries)
        assertEquals(2136, result.officialJoyoCount)
        val kanji = result.entries
        val joyo = kanji.filter { it.isJoyo }
        assertEquals("Official Joyo Kanji count must be exactly 2,136", 2136, joyo.size)

        // Zero duplicate characters or IDs
        assertEquals(kanji.size, kanji.map { it.id }.toSet().size)
        assertEquals(kanji.size, kanji.map { it.character }.toSet().size)

        // All KanjiSeed IDs preserved
        val loadedIds = kanji.map { it.id }.toSet()
        val missingSeed = KanjiSeed.entries.map { it.id }.filterNot { it in loadedIds }
        assertTrue("Missing KanjiSeed IDs: $missingSeed", missingSeed.isEmpty())

        // Every Joyo kanji has valid educational metadata
        val validGrades = setOf("1", "2", "3", "4", "5", "6", "S")
        val invalid = joyo.filter { k ->
            k.meanings.en.isBlank() ||
                (k.onyomi.isEmpty() && k.kunyomi.isEmpty()) ||
                k.strokeCount < 1 ||
                k.radical.isBlank() ||
                k.schoolGrade !in validGrades
        }
        assertTrue("Invalid Joyo entries: ${invalid.map { it.character }}", invalid.isEmpty())
    }

    @Test
    fun bidirectionalGraphLinksAll2136JoyoAnd10kVocabWithZeroBrokenRefs() {
        val vocab = VocabJsonImporter.loadFromDirectory(resolveVocabDir()).entries
        val kanji = KanjiJsonImporter.loadFromFile(resolveJoyoFile(), KanjiSeed.entries).entries
        val graph = VocabKanjiGraph(vocab, kanji)
        val stats = graph.computeStats()

        assertTrue("Expected >= 10,000 vocab, got ${stats.totalVocab}", stats.totalVocab >= 10000)
        assertEquals(2136, stats.joyoCount)
        assertEquals("Every Joyo kanji must link to at least one vocab entry", 2136, stats.joyoWithVocabCount)
        assertEquals("Zero broken kanjiIds expected across vocab", 0, stats.brokenKanjiRefs)
        assertEquals("Zero broken exampleVocabIds expected across kanji", 0, stats.brokenVocabRefsInKanji)
        assertTrue(stats.vocabWithKanjiLinks > 5000)
    }

    @Test
    fun variantGlyphMappingResolvesBothDirections() {
        val vocab = VocabJsonImporter.loadFromDirectory(resolveVocabDir()).entries
        val kanji = KanjiJsonImporter.loadFromFile(resolveJoyoFile(), KanjiSeed.entries).entries
        val graph = VocabKanjiGraph(vocab, kanji)

        val variantPairs = listOf('塡' to '填', '頰' to '頬')
        variantPairs.forEach { (joyoVar, commonVar) ->
            assertEquals(commonVar, VocabKanjiGraph.normalizeVariant(joyoVar))
            assertEquals(joyoVar, VocabKanjiGraph.normalizeVariant(commonVar))
            val k = graph.findKanjiByChar(joyoVar)
            assertNotNull("Expected to resolve variant $joyoVar", k)
            assertTrue("Expected vocab for $joyoVar", graph.vocabForKanji(k!!, limit = 1).isNotEmpty())
        }
    }

    @Test
    fun multiTextFallsBackToEnglishWhenPartialLanguageIsBlank() {
        val partial = MultiText(en = "integrity", ar = "", fr = "intégrité", de = "Integrität", es = "", zh = "")
        assertEquals("integrity", partial.get(AppLanguage.AR))
        assertEquals("integrity", partial.get(AppLanguage.ES))
        assertEquals("integrity", partial.get(AppLanguage.ZH))
        assertEquals("intégrité", partial.get(AppLanguage.FR))

        val full = MultiText(en = "water", ar = "ماء", fr = "eau", de = "Wasser", es = "agua", zh = "水")
        assertEquals("ماء", full.get(AppLanguage.AR))
        assertEquals("水", full.get(AppLanguage.ZH))
    }
}
