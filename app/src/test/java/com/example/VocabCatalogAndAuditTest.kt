package com.example

import com.example.data.curriculum.VocabJsonImporter
import com.example.data.curriculum.VocabSeed
import com.example.domain.AppLanguage
import com.example.domain.JlptLevel
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import com.example.domain.VocabCurriculumAudit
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
class VocabCatalogAndAuditTest {

    private fun resolveAssetsDir(): File {
        val candidates = listOf(
            File("src/main/assets/vocab"),
            File("app/src/main/assets/vocab")
        )
        return candidates.firstOrNull { it.exists() && File(it, "manifest.json").exists() }
            ?: error("Could not locate assets/vocab directory from ${File(".").absolutePath}")
    }

    @Test
    fun jsonCatalogLoadsCleanlyAndPassesFullAudit() {
        val loaded = VocabJsonImporter.loadFromDirectory(resolveAssetsDir())
        assertEquals("Expected zero skipped rows: ${loaded.warnings}", 0, loaded.skippedCount)
        assertTrue("Expected zero warnings: ${loaded.warnings}", loaded.warnings.isEmpty())
        assertTrue("Expected substantial catalog", loaded.entries.size >= 190)

        // All 40 legacy IDs must be preserved
        val loadedIds = loaded.entries.map { it.id }.toSet()
        val missingLegacy = VocabSeed.entries.map { it.id }.filterNot { it in loadedIds }
        assertTrue("Missing legacy IDs: $missingLegacy", missingLegacy.isEmpty())

        // Audit checks
        val report = VocabCurriculumAudit.audit(loaded.entries)
        assertTrue("Integrity issues found: $report", report.isIntegrityClean)
        assertTrue("Duplicate IDs: ${report.duplicateIds}", report.duplicateIds.isEmpty())
        assertTrue("Duplicate word+reading: ${report.duplicateWordReadings}", report.duplicateWordReadings.isEmpty())
        assertTrue("Duplicate examples: ${report.duplicateExamples}", report.duplicateExamples.isEmpty())
        assertTrue("Missing readings: ${report.missingReadings}", report.missingReadings.isEmpty())
        assertTrue("Missing meanings: ${report.missingMeanings}", report.missingMeanings.isEmpty())
        assertTrue("Missing examples: ${report.missingExamples}", report.missingExamples.isEmpty())
        assertTrue("Incomplete 6-lang entries: ${report.incompleteTranslations}", report.incompleteTranslations.isEmpty())

        // All 6 JLPT levels present and N5-N3 prioritized
        JlptLevel.entries.forEach { lvl ->
            assertTrue("Expected entries for $lvl", (report.countsByLevel[lvl] ?: 0) > 0)
        }
        val n5ToN3 = (report.countsByLevel[JlptLevel.N5] ?: 0) +
            (report.countsByLevel[JlptLevel.N4] ?: 0) +
            (report.countsByLevel[JlptLevel.N3] ?: 0)
        assertTrue("Expected N5–N3 to be the clear priority", n5ToN3 > report.totalEntries * 0.8)

        // All 36 standard categories covered
        val uncovered = VocabCurriculumAudit.standardCategories.filter { (report.countsByCategory[it] ?: 0) == 0 }
        assertTrue("Uncovered standard categories: $uncovered", uncovered.isEmpty())

        // Multi-category words remain single canonical records
        val multiCatEntry = loaded.entries.first { it.id == "v_n5_001" }
        assertTrue(multiCatEntry.allCategories.size >= 2)
        assertEquals(1, loaded.entries.count { it.id == "v_n5_001" })
    }

    @Test
    fun entryCodecRoundTripsAccurately() {
        val loaded = VocabJsonImporter.loadFromDirectory(resolveAssetsDir())
        val sample = loaded.entries.first { it.id == "v_n5_040" }
        val encoded = VocabJsonImporter.encodeEntryJson(sample)
        val decoded = VocabJsonImporter.decodeEntryJson(encoded)
        assertNotNull(decoded)
        assertEquals(sample.id, decoded!!.id)
        assertEquals(sample.word, decoded.word)
        assertEquals(sample.jlptLevel, decoded.jlptLevel)
        assertEquals(sample.jlptEstimated, decoded.jlptEstimated)
        assertEquals(sample.allCategories, decoded.allCategories)
        assertEquals(sample.meanings.ar, decoded.meanings.ar)
    }

    @Test
    fun parsePackJsonSkipsMalformedRowsWithoutCrashing() {
        val raw = """
            {
              "contentVersion": "2.1.0",
              "entries": [
                "not_an_object",
                {"id": "bad_no_reading", "word": "テスト"},
                {
                  "id": "custom_test_001",
                  "word": "テスト",
                  "reading": "てすと",
                  "furigana": "テスト",
                  "romaji": "tesuto",
                  "meanings": {"en": "test", "ar": "اختبار", "fr": "test", "de": "Test", "es": "prueba", "zh": "测试"},
                  "jlptLevel": "N5",
                  "topic": "Education & School",
                  "categories": ["Education & School", "Programming & Software"],
                  "example": {
                    "japanese": "明日は日本語のテストがあります。",
                    "furigana": "明日[あした]は日本語[にほんご]のテストがあります。",
                    "romaji": "Ashita wa Nihongo no tesuto ga arimasu.",
                    "translations": {"en": "There is a Japanese test tomorrow.", "ar": "هناك اختبار يابانية غداً.", "fr": "Il y a un test de japonais demain.", "de": "Morgen ist ein Japanischtest.", "es": "Mañana hay un examen de japonés.", "zh": "明天有日语考试。"}
                  }
                }
              ]
            }
        """.trimIndent()
        val parsed = VocabJsonImporter.parsePackJson(raw)
        assertEquals(1, parsed.entries.size)
        assertEquals(2, parsed.skippedCount)
        assertEquals("2.1.0", parsed.contentVersion)
        assertEquals(2, parsed.entries.first().allCategories.size)
    }

    @Test
    fun quizEngineGeneratesFromExpandedJsonCatalog() {
        val loaded = VocabJsonImporter.loadFromDirectory(resolveAssetsDir())
        val questions = QuizEngine.generateQuiz(
            mode = QuizMode.VOCAB,
            pool = QuizPool.ALL_LEVEL,
            level = JlptLevel.N5,
            count = 10,
            lang = AppLanguage.EN,
            vocab = loaded.entries,
            kanji = emptyList(),
            grammar = emptyList(),
            readings = emptyList(),
            vocabProgress = emptyMap(),
            kanjiProgress = emptyMap(),
            grammarProgress = emptyMap()
        )
        assertEquals(10, questions.size)
        assertTrue(questions.all { it.options.size == 4 && it.correctIndex in 0..3 })
    }
}
