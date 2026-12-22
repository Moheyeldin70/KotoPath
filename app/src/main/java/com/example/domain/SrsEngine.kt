package com.example.domain

import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * FSRS-inspired Spaced Repetition Engine tracking Difficulty (1..10),
 * Stability (days to 90% recall), Retrievability/Recall probability,
 * ease factor, lapses, and persistent SRS learning state.
 */
object SrsEngine {

    private const val DAY_MILLIS = 86_400_000L
    private const val TEN_MIN_MILLIS = 600_000L
    private const val TARGET_RETENTION = 0.90

    data class SrsResult(
        val status: SrsStatus,
        val difficulty: Double,
        val stability: Double,
        val intervalDays: Int,
        val easeFactor: Double,
        val reps: Int,
        val lapses: Int,
        val dueAtMillis: Long,
        val lastReviewAtMillis: Long,
        val recallProbability: Double
    )

    /**
     * Computes current recall probability (retrievability) using FSRS power decay:
     * R(t, S) = (1 + t / (9 * S))^-1
     */
    fun recallProbability(stabilityDays: Double, elapsedDays: Double): Double {
        if (stabilityDays <= 0.0) return 0.0
        val safeElapsed = max(0.0, elapsedDays)
        return (1.0 + safeElapsed / (9.0 * stabilityDays)).pow(-1.0).coerceIn(0.0, 1.0)
    }

    fun review(
        currentStatus: SrsStatus,
        difficulty: Double,
        stability: Double,
        easeFactor: Double,
        reps: Int,
        lapses: Int,
        lastReviewAtMillis: Long,
        rating: ReviewRating,
        nowMillis: Long = System.currentTimeMillis()
    ): SrsResult {
        val elapsedDays = if (lastReviewAtMillis > 0L) {
            max(0.0, (nowMillis - lastReviewAtMillis).toDouble() / DAY_MILLIS)
        } else {
            0.0
        }

        val currentR = if (stability > 0.0) recallProbability(stability, elapsedDays) else 0.0

        val newDifficulty = when (rating) {
            ReviewRating.AGAIN -> (difficulty + 0.95).coerceIn(1.0, 10.0)
            ReviewRating.HARD -> (difficulty + 0.35).coerceIn(1.0, 10.0)
            ReviewRating.GOOD -> (difficulty - 0.15).coerceIn(1.0, 10.0)
            ReviewRating.EASY -> (difficulty - 0.55).coerceIn(1.0, 10.0)
        }

        val newEase = when (rating) {
            ReviewRating.AGAIN -> max(1.3, easeFactor - 0.20)
            ReviewRating.HARD -> max(1.3, easeFactor - 0.15)
            ReviewRating.GOOD -> easeFactor
            ReviewRating.EASY -> min(3.5, easeFactor + 0.15)
        }

        val isFirstReview = reps == 0 || stability <= 0.0

        var nextReps = reps
        var nextLapses = lapses
        val nextStability: Double
        val nextIntervalDays: Int
        val nextDueAtMillis: Long
        val nextStatus: SrsStatus

        when (rating) {
            ReviewRating.AGAIN -> {
                nextLapses = lapses + 1
                nextReps = 0
                nextStability = if (isFirstReview) 0.4 else max(0.5, stability * 0.32)
                nextIntervalDays = 0
                nextDueAtMillis = nowMillis + TEN_MIN_MILLIS
                nextStatus = SrsStatus.LEARNING
            }

            ReviewRating.HARD -> {
                nextReps = reps + 1
                nextStability = if (isFirstReview) {
                    0.9
                } else {
                    max(1.0, stability * (1.18 + (10.0 - newDifficulty) * 0.03))
                }
                nextIntervalDays = max(1, (nextStability * 0.85).roundToInt())
                nextDueAtMillis = nowMillis + nextIntervalDays * DAY_MILLIS
                nextStatus = if (nextIntervalDays >= 21) SrsStatus.MASTERED else SrsStatus.LEARNING
            }

            ReviewRating.GOOD -> {
                nextReps = reps + 1
                nextStability = if (isFirstReview) {
                    2.5
                } else {
                    val recallBoost = 1.0 + (1.0 - currentR) * 0.6
                    max(1.5, stability * newEase * recallBoost * 0.85)
                }
                nextIntervalDays = max(1, intervalFromStability(nextStability))
                nextDueAtMillis = nowMillis + nextIntervalDays * DAY_MILLIS
                nextStatus = when {
                    nextIntervalDays >= 21 -> SrsStatus.MASTERED
                    nextReps >= 2 -> SrsStatus.REVIEW
                    else -> SrsStatus.LEARNING
                }
            }

            ReviewRating.EASY -> {
                nextReps = reps + 1
                nextStability = if (isFirstReview) {
                    5.5
                } else {
                    val recallBoost = 1.15 + (1.0 - currentR) * 0.7
                    max(4.0, stability * newEase * recallBoost * 1.15)
                }
                nextIntervalDays = max(4, intervalFromStability(nextStability))
                nextDueAtMillis = nowMillis + nextIntervalDays * DAY_MILLIS
                nextStatus = if (nextIntervalDays >= 21) SrsStatus.MASTERED else SrsStatus.REVIEW
            }
        }

        val finalStatus = if (currentStatus == SrsStatus.SUSPENDED) SrsStatus.SUSPENDED else nextStatus
        val safeInterval = nextIntervalDays.coerceIn(0, 36500)
        val safeStability = nextStability.coerceIn(0.0, 36500.0)

        return SrsResult(
            status = finalStatus,
            difficulty = (newDifficulty * 100.0).roundToInt() / 100.0,
            stability = (safeStability * 100.0).roundToInt() / 100.0,
            intervalDays = safeInterval,
            easeFactor = (newEase * 100.0).roundToInt() / 100.0,
            reps = nextReps,
            lapses = nextLapses,
            dueAtMillis = nextDueAtMillis,
            lastReviewAtMillis = nowMillis,
            recallProbability = recallProbability(safeStability, 0.0)
        )
    }

    private fun intervalFromStability(stability: Double): Int {
        // Solving R = TARGET_RETENTION => t = 9 * S * (1/R - 1)
        val factor = 9.0 * (1.0 / TARGET_RETENTION - 1.0)
        return (stability * factor).roundToInt().coerceIn(1, 36500)
    }

    fun formatIntervalPreview(progress: VocabProgress, rating: ReviewRating, nowMillis: Long = System.currentTimeMillis()): String {
        val result = review(
            currentStatus = progress.status,
            difficulty = progress.difficulty,
            stability = progress.stability,
            easeFactor = progress.easeFactor,
            reps = progress.reps,
            lapses = progress.lapses,
            lastReviewAtMillis = progress.lastReviewAtMillis,
            rating = rating,
            nowMillis = nowMillis
        )
        return formatDays(result.intervalDays)
    }

    fun formatKanjiIntervalPreview(progress: KanjiProgress, rating: ReviewRating, nowMillis: Long = System.currentTimeMillis()): String {
        val result = review(
            currentStatus = progress.status,
            difficulty = progress.difficulty,
            stability = progress.stability,
            easeFactor = progress.easeFactor,
            reps = progress.reps,
            lapses = progress.lapses,
            lastReviewAtMillis = progress.lastReviewAtMillis,
            rating = rating,
            nowMillis = nowMillis
        )
        return formatDays(result.intervalDays)
    }

    private fun formatDays(days: Int): String = when {
        days <= 0 -> "10m"
        days < 30 -> "${days}d"
        days < 365 -> "${(days / 30.0).roundToInt()}mo"
        else -> "${(days / 365.0).roundToInt()}y"
    }

    fun isDue(status: SrsStatus, dueAtMillis: Long, nowMillis: Long = System.currentTimeMillis()): Boolean {
        if (status == SrsStatus.SUSPENDED) return false
        return status == SrsStatus.NEW || dueAtMillis <= nowMillis
    }
}
