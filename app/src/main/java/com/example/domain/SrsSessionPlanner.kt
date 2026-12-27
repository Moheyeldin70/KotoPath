package com.example.domain

import java.time.Instant
import java.time.ZoneId

/**
 * Smart daily SRS session planner enforcing:
 * 1. Overdue reviews first (never silently discarded!)
 * 2. Reviews due today
 * 3. Learning & relearning steps
 * 4. New cards (automatically reduced/paused during backlog overload or Recovery Mode)
 *
 * Also respects enabled learning tracks, study-day schedule, daily caps,
 * buried-until timestamps, and estimated session duration.
 */
object SrsSessionPlanner {

    enum class QueueBucket {
        OVERDUE, DUE_TODAY, LEARNING, NEW
    }

    data class PlannedItem(
        val entityId: String,
        val track: SrsTrack,
        val cardType: SrsCardType,
        val bucket: QueueBucket,
        val dueAtMillis: Long,
        val retrievability: Double
    )

    data class SessionPlan(
        val items: List<PlannedItem>,
        val overdueTotal: Int,
        val dueTodayTotal: Int,
        val learningTotal: Int,
        val newAllowedToday: Int,
        val newPausedReason: String?,
        val recoveryModeActive: Boolean,
        val isRestDay: Boolean
    )

    fun planDailyVocabSession(
        catalog: List<VocabEntry>,
        progressMap: Map<String, VocabProgress>,
        config: SrsConfig,
        reviewedTodayCount: Int = 0,
        nowMillis: Long = System.currentTimeMillis(),
        zoneId: ZoneId = ZoneId.systemDefault(),
        preferredCardType: SrsCardType? = null,
        hasHumanAudio: (String) -> Boolean = { true }
    ): SessionPlan {
        val localDate = Instant.ofEpochMilli(nowMillis).atZone(zoneId).toLocalDate()
        val dayBit = 1 shl (localDate.dayOfWeek.value - 1) // Mon=bit0 .. Sun=bit6
        val isRestDay = (config.studyDaysMask and dayBit) == 0

        if (SrsTrack.VOCAB !in config.enabledTracks && SrsTrack.EXPRESSIONS !in config.enabledTracks && SrsTrack.LISTENING !in config.enabledTracks) {
            return SessionPlan(emptyList(), 0, 0, 0, 0, "Vocabulary tracks are disabled in Settings.", false, isRestDay)
        }

        val startOfToday = localDate.atStartOfDay(zoneId).toInstant().toEpochMilli()
        val endOfToday = localDate.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli()
        val weights = SrsEngine.parseWeights(config.weightsCsv)

        val overdue = mutableListOf<PlannedItem>()
        val dueToday = mutableListOf<PlannedItem>()
        val learning = mutableListOf<PlannedItem>()
        val fresh = mutableListOf<PlannedItem>()

        catalog.forEach { entry ->
            val p = progressMap[entry.id]
            val cardType = chooseCardType(entry, config, preferredCardType, hasHumanAudio)
            if (p == null || p.status == SrsStatus.NEW) {
                fresh.add(PlannedItem(entry.id, SrsTrack.VOCAB, cardType, QueueBucket.NEW, 0L, 1.0))
            } else if (p.status == SrsStatus.SUSPENDED || p.status == SrsStatus.BURIED) {
                // Skip suspended/buried cards until explicitly restored or next local day
            } else {
                val elapsed = if (p.lastReviewAtMillis > 0L) ((nowMillis - p.lastReviewAtMillis).toDouble() / SrsEngine.DAY_MILLIS).coerceAtLeast(0.0) else 0.0
                val r = SrsEngine.recallProbability(p.stability, elapsed, weights)
                when {
                    p.status == SrsStatus.LEARNING || p.status == SrsStatus.RELEARNING -> {
                        if (p.dueAtMillis <= nowMillis) {
                            learning.add(PlannedItem(entry.id, SrsTrack.VOCAB, cardType, QueueBucket.LEARNING, p.dueAtMillis, r))
                        }
                    }
                    p.dueAtMillis < startOfToday -> {
                        overdue.add(PlannedItem(entry.id, SrsTrack.VOCAB, cardType, QueueBucket.OVERDUE, p.dueAtMillis, r))
                    }
                    p.dueAtMillis <= endOfToday && p.dueAtMillis <= nowMillis -> {
                        dueToday.add(PlannedItem(entry.id, SrsTrack.VOCAB, cardType, QueueBucket.DUE_TODAY, p.dueAtMillis, r))
                    }
                }
            }
        }

        // Apply review ordering within overdue & dueToday
        val comparator = when (config.reviewOrder) {
            ReviewOrder.DUE_DATE -> compareBy<PlannedItem> { it.dueAtMillis }
            ReviewOrder.LOWEST_RETENTION -> compareBy<PlannedItem> { it.retrievability }
            ReviewOrder.RANDOM -> compareBy<PlannedItem> { it.entityId.hashCode() }
        }
        val sortedOverdue = overdue.sortedWith(comparator)
        val sortedDueToday = dueToday.sortedWith(comparator)
        val sortedLearning = learning.sortedBy { it.dueAtMillis }

        // Overload detection & Recovery Mode: never discard overdue cards!
        val backlogThreshold = (config.maxReviewsPerDay * 0.75).toInt().coerceAtLeast(25)
        val recoveryActive = config.recoveryMode || overdue.size >= backlogThreshold
        val remainingDailyBudget = (config.maxReviewsPerDay - reviewedTodayCount).coerceAtLeast(0)
        // ~12 seconds per card -> cap session realistically to user's maxSessionMinutes
        val sessionTimeCap = (config.maxSessionMinutes * 5).coerceAtLeast(10)
        val effectiveCap = minOf(remainingDailyBudget.coerceAtLeast(if (overdue.isNotEmpty() || learning.isNotEmpty()) 15 else 0), sessionTimeCap)

        val (newQuota, pauseReason) = when {
            isRestDay -> 0 to "Rest day per your study schedule — overdue reviews remain available."
            recoveryActive && overdue.size >= backlogThreshold -> 0 to "Paused new cards to help clear ${overdue.size} overdue reviews."
            recoveryActive -> (config.dailyNewVocab / 3).coerceAtMost(3) to "Recovery mode active: new cards reduced."
            else -> config.dailyNewVocab to null
        }

        val orderedNew = when (config.newCardOrder) {
            CardOrder.SEQUENTIAL -> fresh
            CardOrder.DIFFICULTY_ASC -> fresh.sortedBy { it.entityId }
            CardOrder.RANDOM -> fresh.sortedBy { (it.entityId.hashCode() xor localDate.toEpochDay().toInt()) }
        }.take(newQuota)

        val finalQueue = buildList {
            // Strict priority order: Overdue -> Due Today -> Learning/Relearning -> New
            if (recoveryActive) {
                // Manageable recovery batch: cap overdue chunk per session while never dropping any from DB
                addAll(sortedOverdue.take((effectiveCap * 0.65).toInt().coerceAtLeast(10)))
            } else {
                addAll(sortedOverdue)
            }
            addAll(sortedDueToday)
            addAll(sortedLearning)
            addAll(orderedNew)
        }.take(effectiveCap.coerceAtLeast(if (orderedNew.isNotEmpty()) orderedNew.size else 0))

        return SessionPlan(
            items = finalQueue,
            overdueTotal = overdue.size,
            dueTodayTotal = dueToday.size,
            learningTotal = learning.size,
            newAllowedToday = orderedNew.size,
            newPausedReason = pauseReason,
            recoveryModeActive = recoveryActive,
            isRestDay = isRestDay
        )
    }

    private fun chooseCardType(
        entry: VocabEntry,
        config: SrsConfig,
        preferred: SrsCardType?,
        hasHumanAudio: (String) -> Boolean
    ): SrsCardType {
        if (preferred != null) {
            if (preferred == SrsCardType.VOCAB_AUDIO_TO_WORD && !hasHumanAudio(entry.id)) {
                return SrsCardType.VOCAB_JP_TO_MEANING
            }
            return preferred
        }
        val allowed = config.enabledCardTypes.filter { it.track == SrsTrack.VOCAB || it.track == SrsTrack.LISTENING }
        if (allowed.isEmpty()) return SrsCardType.VOCAB_JP_TO_MEANING
        val filtered = allowed.filter {
            it != SrsCardType.VOCAB_AUDIO_TO_WORD && it != SrsCardType.LISTEN_AUDIO_TO_WORD || hasHumanAudio(entry.id)
        }
        return filtered.firstOrNull() ?: SrsCardType.VOCAB_JP_TO_MEANING
    }
}
