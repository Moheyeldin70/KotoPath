package com.example

import com.example.domain.CardEntityType
import com.example.domain.KanjiProgress
import com.example.domain.ReviewDirection
import com.example.domain.ReviewLogRecord
import com.example.domain.ReviewRating
import com.example.domain.SrsConfig
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
import com.example.domain.VocabProgress
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FsrsAlgorithmTest {

    private val now = 1_750_000_000_000L

    @Test
    fun forgettingCurveMatchesFsrs6ReferenceIdentities() {
        assertEquals(1.0, SrsEngine.recallProbability(stabilityDays = 10.0, elapsedDays = 0.0), 1e-9)
        assertEquals(0.90, SrsEngine.recallProbability(stabilityDays = 10.0, elapsedDays = 10.0), 1e-6)
        assertEquals(0.90, SrsEngine.recallProbability(stabilityDays = 42.5, elapsedDays = 42.5), 1e-6)
        assertEquals(0.0, SrsEngine.recallProbability(stabilityDays = 0.0, elapsedDays = 5.0), 1e-9)
    }

    @Test
    fun nextIntervalDaysRespectsDesiredRetentionAndCap() {
        val at90 = SrsEngine.nextIntervalDays(stabilityDays = 20.0, desiredRetention = 0.90)
        val at80 = SrsEngine.nextIntervalDays(stabilityDays = 20.0, desiredRetention = 0.80)
        val at95 = SrsEngine.nextIntervalDays(stabilityDays = 20.0, desiredRetention = 0.95)
        assertEquals(20, at90)
        assertTrue("Lower retention should schedule further out ($at80 vs $at90)", at80 > at90)
        assertTrue("Higher retention should schedule sooner ($at95 vs $at90)", at95 < at90)

        val capped = SrsEngine.nextIntervalDays(stabilityDays = 5000.0, desiredRetention = 0.80, maxIntervalDays = 365)
        assertEquals(365, capped)
    }

    @Test
    fun reviewPureFsrs6HandlesAllRatingsAndElapsedIntervals() {
        val firstRatings = ReviewRating.entries.associateWith { rating ->
            SrsEngine.reviewPureFsrs6(0.0, 5.0, 0.0, rating)
        }

        assertTrue(firstRatings[ReviewRating.AGAIN]!!.first < firstRatings[ReviewRating.HARD]!!.first)
        assertTrue(firstRatings[ReviewRating.HARD]!!.first < firstRatings[ReviewRating.GOOD]!!.first)
        assertTrue(firstRatings[ReviewRating.GOOD]!!.first < firstRatings[ReviewRating.EASY]!!.first)
        assertTrue(firstRatings[ReviewRating.AGAIN]!!.second > firstRatings[ReviewRating.EASY]!!.second)

        val recalledGood = SrsEngine.reviewPureFsrs6(stability = 10.0, difficulty = 5.0, elapsedDays = 10.0, rating = ReviewRating.GOOD)
        val lapsed = SrsEngine.reviewPureFsrs6(stability = 10.0, difficulty = 5.0, elapsedDays = 10.0, rating = ReviewRating.AGAIN)
        assertTrue(recalledGood.first > 10.0)
        assertTrue(recalledGood.third > 10)
        assertTrue("Lapse stability must drop sharply", lapsed.first < 10.0)
        assertTrue(lapsed.third < recalledGood.third)
    }

    @Test
    fun repeatedFailuresPreventExcessiveIntervalJumps() {
        var s = 15.0
        var d = 6.0
        var lapses = 0
        var reps = 5
        var status = SrsStatus.REVIEW
        val cfg = SrsConfig(relearningStepsMinutes = listOf(10), enableFuzzing = false)
        repeat(4) {
            val res = SrsEngine.review(
                currentStatus = status,
                difficulty = d,
                stability = s,
                easeFactor = 2.0,
                reps = reps,
                lapses = lapses,
                lastReviewAtMillis = now - 3 * SrsEngine.DAY_MILLIS,
                rating = ReviewRating.AGAIN,
                nowMillis = now,
                config = cfg,
                dueAtMillis = now,
                disableFuzzing = true
            )
            s = res.stability
            d = res.difficulty
            lapses = res.lapses
            reps = res.reps
            status = res.status
            assertEquals(SrsStatus.RELEARNING, res.status)
            assertEquals(0, res.intervalDays)
        }
        assertEquals(1, lapses) // 1 lapse from REVIEW -> RELEARNING; subsequent AGAIN stay in RELEARNING
        assertTrue("Repeated failures should keep stability low (was $s)", s < 10.0)
    }

    @Test
    fun customLearningStepsAndMaxIntervalConfigAreApplied() {
        val cfg = SrsConfig(
            desiredRetention = 0.92,
            maxIntervalDays = 180,
            learningStepsMinutes = listOf(3, 15, 30),
            relearningStepsMinutes = listOf(5, 20),
            enableFuzzing = false
        )
        val again = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.AGAIN, now, cfg, disableFuzzing = true)
        val good = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.GOOD, now, cfg, disableFuzzing = true)
        assertEquals(3L * SrsEngine.MINUTE_MILLIS, again.dueAtMillis - now)
        assertEquals(15L * SrsEngine.MINUTE_MILLIS, good.dueAtMillis - now)

        val mature = SrsEngine.review(
            SrsStatus.MASTERED, 3.0, 400.0, 2.5, 10, 0, now - 400L * SrsEngine.DAY_MILLIS,
            ReviewRating.EASY, now, cfg, dueAtMillis = now, disableFuzzing = true
        )
        assertTrue(mature.intervalDays <= 180)
    }

    @Test
    fun migrateLegacyRecordPreservesProgressWithoutResetting() {
        val (s1, d1) = SrsEngine.migrateLegacyRecord(SrsStatus.MASTERED, intervalDays = 30, difficulty = 0.0, stability = 0.0, reps = 6)
        assertEquals(30.0, s1, 1e-6)
        assertEquals(5.0, d1, 1e-6)

        val (s2, d2) = SrsEngine.migrateLegacyRecord(SrsStatus.REVIEW, intervalDays = 0, difficulty = 6.2, stability = 8.4, reps = 3)
        assertEquals(8.4, s2, 1e-6)
        assertEquals(6.2, d2, 1e-6)

        val (s3, _) = SrsEngine.migrateLegacyRecord(SrsStatus.MASTERED, intervalDays = 0, difficulty = 4.0, stability = 0.0, reps = 0)
        assertEquals(21.0, s3, 1e-6)
    }

    @Test
    fun computeAnalyticsSeparatesObservedAndPredictedRetention() {
        val vocab = listOf(
            VocabProgress("v1", SrsStatus.LEARNING, 5.0, 0.5, 0, 2.5, 1, 0, now - 1000L, now - SrsEngine.HOUR_MILLIS),
            VocabProgress("v2", SrsStatus.REVIEW, 4.5, 8.0, 8, 2.5, 4, 1, now + 2L * SrsEngine.DAY_MILLIS, now - 2L * SrsEngine.DAY_MILLIS),
            VocabProgress("v3", SrsStatus.MASTERED, 3.2, 35.0, 35, 2.7, 9, 0, now + 5L * SrsEngine.DAY_MILLIS, now - 5L * SrsEngine.DAY_MILLIS),
            VocabProgress("v4", SrsStatus.SUSPENDED, 5.0, 0.0, 0, 2.5, 0, 0, 0L, 0L)
        )
        val kanji = listOf(
            KanjiProgress("k1", SrsStatus.REVIEW, 5.0, 4.0, 4, 2.5, 3, 2, now + 10L * SrsEngine.DAY_MILLIS, now - SrsEngine.DAY_MILLIS)
        )
        val logs = listOf(
            ReviewLogRecord("r1", "v2", CardEntityType.VOCAB, ReviewDirection.JP_TO_MEANING, ReviewRating.GOOD, SrsStatus.REVIEW, 6.0, 8.0, 4.5, 4.5, 6.0, 8, 1200L, now - 1000L),
            ReviewLogRecord("r2", "v3", CardEntityType.VOCAB, ReviewDirection.JP_TO_MEANING, ReviewRating.EASY, SrsStatus.REVIEW, 20.0, 35.0, 3.5, 3.2, 18.0, 35, 800L, now - 2000L),
            ReviewLogRecord("r3", "k1", CardEntityType.KANJI, ReviewDirection.KANJI_TO_READING, ReviewRating.AGAIN, SrsStatus.REVIEW, 7.0, 4.0, 4.8, 5.2, 7.0, 0, 2500L, now - 3000L),
            ReviewLogRecord("r4", "v1", CardEntityType.VOCAB, ReviewDirection.JP_TO_MEANING, ReviewRating.HARD, SrsStatus.LEARNING, 0.3, 0.5, 5.0, 5.0, 0.1, 0, 1500L, now - 4000L)
        )

        val snap = SrsEngine.computeAnalytics(
            totalCatalogSize = 10,
            vocabProgress = vocab,
            kanjiProgress = kanji,
            reviewLogs = logs,
            nowMillis = now
        )
        assertEquals(5, snap.totalTracked)
        assertEquals(5, snap.newCount)
        assertEquals(1, snap.learningCount)
        assertEquals(2, snap.youngCount)
        assertEquals(1, snap.matureCount)
        assertEquals(1, snap.suspendedCount)
        assertEquals(1, snap.dueNowCount)
        assertEquals(2, snap.lapsedCardCount)
        assertEquals(3, snap.totalLapses)
        // Observed retention strictly from REVIEW/MASTERED/RELEARNING logs (r1=GOOD, r2=EASY, r3=AGAIN -> 2/3 = 66.67%)
        assertEquals(66.67, snap.observedRetentionPercent!!, 0.05)
        assertTrue(snap.predictedRetentionPercent in 0.0..100.0)
        assertEquals(50.0, snap.reviewAccuracyPercent, 0.01)
        assertEquals(1500L, snap.averageResponseTimeMs)
        assertEquals(7, snap.forecastNext7Days.size)
        assertEquals(14, snap.forecastNext14Days.size)
        assertTrue(snap.forecastNext7Days.sum() >= 3)
        assertTrue(snap.forecastNext14Days.sum() >= 4)
        assertEquals(6, snap.trackBreakdown.size)
    }
}
