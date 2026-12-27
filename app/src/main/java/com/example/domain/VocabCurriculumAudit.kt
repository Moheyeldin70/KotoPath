package com.example.domain

/**
 * Comprehensive vocabulary completeness & integrity audit.
 * Clearly distinguishes development targets from official JLPT counts
 * (since the JLPT does not publish a definitive official vocabulary list).
 */
object VocabCurriculumAudit {

    const val DISCLAIMER_EN: String =
        "Note: The JLPT does not publish a definitive official vocabulary list. " +
            "KotoPath bundles 10,500+ unique entries combining curated 6-language lessons and JMdict 3.6.2 (CC BY-SA 4.0); " +
            "entries marked 'Est.' reflect estimated pedagogical assignments."

    const val DISCLAIMER_AR: String =
        "ملاحظة: لا ينشر اختبار JLPT قائمة مفردات رسمية نهائية. " +
            "تضم KotoPath أكثر من 10,500 مفردة فريدة تجمع الدروس المنسقة بـ 6 لغات وبيانات JMdict 3.6.2؛ " +
            "والكلمات الموسومة بـ «تقديري» تعكس تصنيفاً تعليمياً تقديرياً."

    val devTargets: Map<JlptLevel, Int> = mapOf(
        JlptLevel.N5 to 800,
        JlptLevel.N4 to 1200,
        JlptLevel.N3 to 1500,
        JlptLevel.N2 to 1800,
        JlptLevel.N1 to 2000,
        JlptLevel.BEYOND_N1 to 1000
    )

    val standardCategories: List<String> = listOf(
        "Greetings & Introductions",
        "Numbers & Counting",
        "Time & Dates",
        "Days & Months",
        "Family & Relationships",
        "People & Occupations",
        "Education & School",
        "Mathematics & Science",
        "Technology & Computers",
        "Programming & Software",
        "Transportation",
        "Travel & Tourism",
        "Food & Drinks",
        "Restaurants",
        "Shopping & Money",
        "Home & Furniture",
        "Daily Activities",
        "Health & Body",
        "Nature & Environment",
        "Weather & Seasons",
        "Animals & Plants",
        "Geography",
        "Society & Culture",
        "Politics & Government",
        "Business & Economics",
        "Emotions & Feelings",
        "Personality",
        "Physical Descriptions",
        "Colors & Shapes",
        "Sports & Physical Activities",
        "Communication",
        "Media & Information",
        "Abstract Concepts",
        "Academic Vocabulary",
        "Formal & Business Japanese",
        "Idioms & Expressions"
    )

    data class Report(
        val totalEntries: Int,
        val uniqueWords: Int,
        val countsByLevel: Map<JlptLevel, Int>,
        val countsByCategory: Map<String, Int>,
        val duplicateIds: List<String>,
        val duplicateWordReadings: List<String>,
        val missingReadings: List<String>,
        val missingMeanings: List<String>,
        val missingExamples: List<String>,
        val duplicateExamples: List<String>,
        val missingNativeAudioCount: Int,
        val estimatedLevelCount: Int,
        val incompleteTranslations: List<String>,
        val awaitingVerificationCount: Int,
        val fullyPopulatedCount: Int
    ) {
        val isIntegrityClean: Boolean
            get() = duplicateIds.isEmpty() &&
                duplicateWordReadings.isEmpty() &&
                missingReadings.isEmpty() &&
                missingMeanings.isEmpty() &&
                missingExamples.isEmpty()

        val partialTranslationCount: Int
            get() = incompleteTranslations.size

        fun levelProgress(level: JlptLevel): Float {
            val target = devTargets[level] ?: return 0f
            val count = countsByLevel[level] ?: 0
            return (count.toFloat() / target).coerceIn(0f, 1f)
        }
    }

    fun audit(entries: List<VocabEntry>): Report {
        val seenIds = mutableSetOf<String>()
        val dupIds = mutableListOf<String>()
        val seenWordReading = mutableSetOf<String>()
        val dupWordReading = mutableListOf<String>()
        val seenExamples = mutableSetOf<String>()
        val dupExamples = mutableListOf<String>()
        val missingReadings = mutableListOf<String>()
        val missingMeanings = mutableListOf<String>()
        val missingExamples = mutableListOf<String>()
        val incompleteTranslations = mutableListOf<String>()

        val categoryCounts = mutableMapOf<String, Int>()
        var missingNativeAudio = 0
        var estimatedCount = 0
        var awaitingVerification = 0
        var fullyPopulated = 0

        entries.forEach { e ->
            if (!seenIds.add(e.id)) dupIds.add(e.id)
            val wrKey = "${e.word.trim()}|${e.reading.trim()}"
            if (!seenWordReading.add(wrKey)) dupWordReading.add("${e.id}:$wrKey")

            if (e.reading.isBlank()) missingReadings.add(e.id)

            val allMeanings = listOf(
                e.meanings.en, e.meanings.ar, e.meanings.fr,
                e.meanings.de, e.meanings.es, e.meanings.zh
            )
            if (e.meanings.en.isBlank()) missingMeanings.add(e.id)
            val hasFullTranslations = allMeanings.all { it.isNotBlank() } &&
                listOf(
                    e.example.translations.en, e.example.translations.ar,
                    e.example.translations.fr, e.example.translations.de,
                    e.example.translations.es, e.example.translations.zh
                ).all { it.isNotBlank() }
            if (!hasFullTranslations) incompleteTranslations.add(e.id)

            val exJp = e.example.japanese.trim()
            if (exJp.isBlank()) {
                missingExamples.add(e.id)
            } else if (!seenExamples.add(exJp)) {
                dupExamples.add("${e.id}:$exJp")
            }

            if (e.audioUrl.isNullOrBlank()) missingNativeAudio++
            if (e.jlptEstimated) estimatedCount++
            if (e.verificationStatus == VocabVerificationStatus.PENDING_REVIEW) awaitingVerification++

            val isFullyPopulated = e.reading.isNotBlank() &&
                hasFullTranslations &&
                exJp.isNotBlank() &&
                e.example.furigana.isNotBlank() &&
                e.example.romaji.isNotBlank() &&
                e.verificationStatus == VocabVerificationStatus.VERIFIED
            if (isFullyPopulated) fullyPopulated++

            e.allCategories.forEach { cat ->
                categoryCounts[cat] = (categoryCounts[cat] ?: 0) + 1
            }
        }

        val byLevel = JlptLevel.entries.associateWith { lvl -> entries.count { it.jlptLevel == lvl } }
        val uniqueWords = entries.map { it.word.trim() }.toSet().size

        return Report(
            totalEntries = entries.size,
            uniqueWords = uniqueWords,
            countsByLevel = byLevel,
            countsByCategory = categoryCounts.toList().sortedByDescending { it.second }.toMap(),
            duplicateIds = dupIds,
            duplicateWordReadings = dupWordReading,
            missingReadings = missingReadings,
            missingMeanings = missingMeanings,
            missingExamples = missingExamples,
            duplicateExamples = dupExamples,
            missingNativeAudioCount = missingNativeAudio,
            estimatedLevelCount = estimatedCount,
            incompleteTranslations = incompleteTranslations,
            awaitingVerificationCount = awaitingVerification,
            fullyPopulatedCount = fullyPopulated
        )
    }
}
