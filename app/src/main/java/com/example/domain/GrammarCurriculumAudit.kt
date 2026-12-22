package com.example.domain

/**
 * Automated integrity audit and prerequisite-graph navigation helpers
 * for the KotoPath Japanese Grammar Curriculum.
 */
object GrammarCurriculumAudit {

    data class AuditReport(
        val totalLessons: Int,
        val countsByLevel: Map<JlptLevel, Int>,
        val duplicateIds: List<String>,
        val duplicatePatterns: List<String>,
        val brokenPrerequisiteIds: List<String>,
        val brokenRelatedIds: List<String>,
        val orderInversions: List<String>,
        val missingTranslations: List<String>,
        val missingExercises: List<String>,
        val pedagogicalCount: Int,
        val establishedCount: Int
    ) {
        val isClean: Boolean
            get() = duplicateIds.isEmpty() &&
                duplicatePatterns.isEmpty() &&
                brokenPrerequisiteIds.isEmpty() &&
                brokenRelatedIds.isEmpty() &&
                orderInversions.isEmpty() &&
                missingTranslations.isEmpty() &&
                missingExercises.isEmpty()
    }

    fun audit(lessons: List<GrammarLesson>): AuditReport {
        val idSet = mutableSetOf<String>()
        val dupIds = mutableListOf<String>()
        val patternMap = mutableMapOf<String, String>()
        val dupPatterns = mutableListOf<String>()
        val indexById = mutableMapOf<String, Int>()

        lessons.forEachIndexed { idx, l ->
            if (!idSet.add(l.id)) dupIds.add(l.id)
            val normPattern = l.name.trim().lowercase()
            if (patternMap.containsKey(normPattern)) {
                dupPatterns.add("${l.id}:${l.name}")
            } else {
                patternMap[normPattern] = l.id
            }
            indexById[l.id] = idx
        }

        val brokenPrereqs = mutableListOf<String>()
        val brokenRelated = mutableListOf<String>()
        val inversions = mutableListOf<String>()
        val missingTrans = mutableListOf<String>()
        val missingEx = mutableListOf<String>()

        lessons.forEachIndexed { idx, l ->
            l.prerequisites.forEach { prereq ->
                val pIdx = indexById[prereq]
                if (pIdx == null) {
                    brokenPrereqs.add("${l.id}->$prereq")
                } else if (pIdx >= idx) {
                    inversions.add("${l.id}(#$idx) requires $prereq(#$pIdx)")
                }
            }
            l.relatedIds.forEach { rel ->
                if (!indexById.containsKey(rel)) {
                    brokenRelated.add("${l.id}->$rel")
                }
            }
            val langsOk = listOf(
                l.meaning, l.explanation, l.usageSituations, l.exercise.explanation
            ).all { m ->
                m.en.isNotBlank() && m.ar.isNotBlank() && m.fr.isNotBlank() &&
                    m.de.isNotBlank() && m.es.isNotBlank() && m.zh.isNotBlank()
            } && l.examples.isNotEmpty() && l.examples.all { ex ->
                ex.translations.en.isNotBlank() && ex.translations.ar.isNotBlank() &&
                    ex.translations.fr.isNotBlank() && ex.translations.de.isNotBlank() &&
                    ex.translations.es.isNotBlank() && ex.translations.zh.isNotBlank() &&
                    ex.furigana.isNotBlank() && ex.romaji.isNotBlank()
            }
            if (!langsOk) missingTrans.add(l.id)
            if (l.exercise.options.size < 2 || l.exercise.correctIndex !in l.exercise.options.indices) {
                missingEx.add(l.id)
            }
        }

        val byLevel = JlptLevel.entries.associateWith { lvl -> lessons.count { it.jlptLevel == lvl } }
        val pedagogical = lessons.count { it.classification == GrammarClassification.PEDAGOGICAL }

        return AuditReport(
            totalLessons = lessons.size,
            countsByLevel = byLevel,
            duplicateIds = dupIds,
            duplicatePatterns = dupPatterns,
            brokenPrerequisiteIds = brokenPrereqs,
            brokenRelatedIds = brokenRelated,
            orderInversions = inversions,
            missingTranslations = missingTrans,
            missingExercises = missingEx,
            pedagogicalCount = pedagogical,
            establishedCount = lessons.size - pedagogical
        )
    }

    fun isKnown(entryId: String, progress: Map<String, GrammarProgress>): Boolean {
        val p = progress[entryId] ?: return false
        return p.completed || p.known || p.status.isKnown
    }

    fun effectiveStatus(entryId: String, progress: Map<String, GrammarProgress>): GrammarStatus {
        val p = progress[entryId] ?: return GrammarStatus.NOT_STARTED
        return when {
            p.status != GrammarStatus.NOT_STARTED -> p.status
            p.completed -> GrammarStatus.MASTERED
            p.known -> GrammarStatus.UNDER_REVIEW
            else -> GrammarStatus.NOT_STARTED
        }
    }

    /** Returns lessons whose prerequisites are all known/mastered and which are not yet mastered. */
    fun nextRecommendedLessons(
        lessons: List<GrammarLesson>,
        progress: Map<String, GrammarProgress>,
        levelFilter: JlptLevel? = null,
        limit: Int = 5
    ): List<GrammarLesson> {
        val pool = if (levelFilter != null) lessons.filter { it.jlptLevel == levelFilter } else lessons
        val ready = pool.filter { l ->
            val st = effectiveStatus(l.id, progress)
            st != GrammarStatus.MASTERED && l.prerequisites.all { isKnown(it, progress) }
        }
        return if (ready.isNotEmpty()) {
            ready.sortedWith(compareBy({ effectiveStatus(it.id, progress) == GrammarStatus.NOT_STARTED }, { it.jlptLevel.rank }, { it.orderIndex }))
                .take(limit)
        } else {
            pool.filter { effectiveStatus(it.id, progress) != GrammarStatus.MASTERED }
                .sortedWith(compareBy({ it.jlptLevel.rank }, { it.orderIndex }))
                .take(limit)
        }
    }

    /** Returns lessons that directly depend on [lessonId] as a prerequisite. */
    fun dependentsOf(lessonId: String, lessons: List<GrammarLesson>): List<GrammarLesson> =
        lessons.filter { lessonId in it.prerequisites }
}
