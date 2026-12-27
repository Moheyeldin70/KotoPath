package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.curriculum.ComparisonSeed
import com.example.data.curriculum.GrammarSeed
import com.example.data.curriculum.KanjiSeed
import com.example.data.curriculum.ReadingSeed
import com.example.data.curriculum.VocabJsonImporter
import com.example.data.curriculum.VocabSeed
import com.example.data.local.KotoPathDatabase
import com.example.data.local.VocabCatalogEntity
import com.example.domain.AppLanguage
import com.example.domain.ConjugationEngine
import com.example.domain.JlptLevel
import com.example.domain.PartOfSpeechCategory
import com.example.domain.PartOfSpeechClassifier
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import kotlinx.coroutines.runBlocking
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
        assertTrue("Expected at least 10,000 unique vocab entries, got ${loaded.entries.size}", loaded.entries.size >= 10000)

        // All 40 legacy IDs must be preserved
        val loadedIds = loaded.entries.map { it.id }.toSet()
        val missingLegacy = VocabSeed.entries.map { it.id }.filterNot { it in loadedIds }
        assertTrue("Missing legacy IDs: $missingLegacy", missingLegacy.isEmpty())

        // Audit checks
        val report = VocabCurriculumAudit.audit(loaded.entries)
        assertTrue("Duplicate IDs: ${report.duplicateIds}", report.duplicateIds.isEmpty())
        assertTrue("Duplicate word+reading: ${report.duplicateWordReadings}", report.duplicateWordReadings.isEmpty())
        assertTrue("Missing readings: ${report.missingReadings}", report.missingReadings.isEmpty())
        assertTrue("Missing meanings: ${report.missingMeanings}", report.missingMeanings.isEmpty())
        assertTrue("Missing examples: ${report.missingExamples}", report.missingExamples.isEmpty())
        val verifiedIncomplete = loaded.entries
            .filter { it.verificationStatus == com.example.domain.VocabVerificationStatus.VERIFIED }
            .filter { e ->
                AppLanguage.entries.any { lang -> e.meanings.get(lang).isBlank() }
            }
        assertTrue("Verified entries missing 6-lang meanings: ${verifiedIncomplete.map { it.id }}", verifiedIncomplete.isEmpty())
        // All legacy curated IDs remain 100% 6-language complete
        val legacySet = VocabSeed.entries.map { it.id }.toSet()
        val legacyIncomplete = loaded.entries.filter { it.id in legacySet && it.id in report.incompleteTranslations }
        assertTrue("Legacy entries incomplete: $legacyIncomplete", legacyIncomplete.isEmpty())

        // All 6 JLPT levels present and N5–N2 comprehensively expanded
        JlptLevel.entries.forEach { lvl ->
            assertTrue("Expected entries for $lvl", (report.countsByLevel[lvl] ?: 0) > 0)
        }
        val n5ToN1 = (report.countsByLevel[JlptLevel.N5] ?: 0) +
            (report.countsByLevel[JlptLevel.N4] ?: 0) +
            (report.countsByLevel[JlptLevel.N3] ?: 0) +
            (report.countsByLevel[JlptLevel.N2] ?: 0) +
            (report.countsByLevel[JlptLevel.N1] ?: 0)
        assertTrue("Expected N5–N1 to comprise the core catalog", n5ToN1 > report.totalEntries * 0.78)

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

    @Test
    fun allModulesStartWithN5AndFollowLevelProgression() {
        fun assertNonDecreasing(label: String, levels: List<JlptLevel>) {
            assertTrue("$label should not be empty", levels.isNotEmpty())
            assertEquals("$label should start with N5", JlptLevel.N5, levels.first())
            val ranks = levels.map { it.rank }
            assertEquals("$label should be ordered N5..N1+", ranks.sorted(), ranks)
        }

        val loaded = VocabJsonImporter.loadFromDirectory(resolveAssetsDir())
        assertNonDecreasing("VocabJsonImporter", loaded.entries.map { it.jlptLevel })
        assertNonDecreasing("VocabSeed", VocabSeed.entries.map { it.jlptLevel })
        assertNonDecreasing("KanjiSeed", KanjiSeed.entries.map { it.jlptLevel })
        assertNonDecreasing("GrammarSeed", GrammarSeed.lessons.map { it.jlptLevel })
        assertNonDecreasing("ReadingSeed", ReadingSeed.passages.map { it.jlptLevel })
        assertNonDecreasing("GrammarComparisons", ComparisonSeed.grammarComparisons.map { it.jlptLevel })
        assertNonDecreasing("WordComparisons", ComparisonSeed.wordComparisons.map { it.jlptLevel })
        assertNonDecreasing("ConjugationVerbs", ConjugationEngine.verbs.map { it.jlptLevel })
        assertNonDecreasing("SentenceOrderItems", ConjugationEngine.sentenceOrderItems.map { it.jlptLevel })

        // Verify Room SQLite ORDER BY places N5 first and BEYOND_N1 last (not alphabetical)
        val context = ApplicationProvider.getApplicationContext<Context>()
        val db = Room.inMemoryDatabaseBuilder(context, KotoPathDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        try {
            val dao = db.dao()
            runBlocking {
                val entities = listOf(
                    VocabCatalogEntity("v_n1p_001", "木漏れ日", "こもれび", "komorebi", "BEYOND_N1", "Aesthetics", "VERIFIED", "2.5.0", "{}"),
                    VocabCatalogEntity("v_n1_001", "顕著", "けんちょ", "kencho", "N1", "Academic", "VERIFIED", "2.5.0", "{}"),
                    VocabCatalogEntity("v_n4_001", "約束", "やくそく", "yakusoku", "N4", "Daily", "VERIFIED", "2.5.0", "{}"),
                    VocabCatalogEntity("v_n5_001", "食べる", "たべる", "taberu", "N5", "Food", "VERIFIED", "2.5.0", "{}"),
                    VocabCatalogEntity("v_n2_001", "維持", "いじ", "iji", "N2", "Society", "VERIFIED", "2.5.0", "{}"),
                    VocabCatalogEntity("v_n3_001", "目的", "もくてき", "mokuteki", "N3", "General", "VERIFIED", "2.5.0", "{}")
                )
                dao.upsertCatalogItems(entities)
                val allRows = dao.getAllCatalogEntries()
                assertEquals(
                    listOf("N5", "N4", "N3", "N2", "N1", "BEYOND_N1"),
                    allRows.map { it.jlptLevel }
                )
                val pageRows = dao.getVocabPage(level = null, limit = 10, offset = 0)
                assertEquals("N5", pageRows.first().jlptLevel)
                assertEquals("BEYOND_N1", pageRows.last().jlptLevel)
            }
        } finally {
            db.close()
        }
    }

    @Test
    fun partOfSpeechClassifierCoversCatalogAndMultilingualSearch() {
        val loaded = VocabJsonImporter.loadFromDirectory(resolveAssetsDir())
        val primaryCounts = PartOfSpeechClassifier.countByPrimaryCategory(loaded.entries)
        assertEquals(
            "Primary category counts must sum to total catalog size",
            loaded.entries.size,
            primaryCounts.values.sum()
        )

        val matchingCounts = PartOfSpeechClassifier.countByMatchingCategory(loaded.entries)
        listOf(
            PartOfSpeechCategory.NOUN,
            PartOfSpeechCategory.VERB,
            PartOfSpeechCategory.SURU_VERB,
            PartOfSpeechCategory.I_ADJ,
            PartOfSpeechCategory.NA_ADJ,
            PartOfSpeechCategory.ADVERB,
            PartOfSpeechCategory.COUNTER_NUMBER,
            PartOfSpeechCategory.PRONOUN,
            PartOfSpeechCategory.EXPRESSION
        ).forEach { cat ->
            assertTrue("Expected positive count for $cat", (matchingCounts[cat] ?: 0) > 0)
        }

        val compound = PartOfSpeechClassifier.matchingCategories("Noun / Suru verb")
        assertTrue(PartOfSpeechCategory.NOUN in compound)
        assertTrue(PartOfSpeechCategory.VERB in compound)
        assertTrue(PartOfSpeechCategory.SURU_VERB in compound)

        val godanArabic = PartOfSpeechClassifier.displayLabel("Godan verb", AppLanguage.AR)
        assertTrue("Expected Arabic verb label, got: $godanArabic", godanArabic.contains("فعل"))
        assertTrue(PartOfSpeechClassifier.matchesSearch("Godan verb", "فعل"))
        assertTrue(PartOfSpeechClassifier.matchesSearch("i-adjective", "صفة"))
        assertTrue(PartOfSpeechClassifier.matchesSearch("Noun", "اسم"))
    }
}
