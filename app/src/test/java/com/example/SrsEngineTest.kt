package com.example

import com.example.domain.ReviewRating
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SrsEngineTest {

    private val now = 1_700_000_000_000L

    @Test
    fun newCardRatedGoodSchedulesOneDayReview() {
        val res = SrsEngine.review(
            currentStatus = SrsStatus.NEW,
            difficulty = 5.0,
            stability = 0.0,
            easeFactor = 2.5,
            reps = 0,
            lapses = 0,
            lastReviewAtMillis = 0L,
            rating = ReviewRating.GOOD,
            nowMillis = now
        )
        assertEquals(SrsStatus.LEARNING, res.status)
        assertEquals(1, res.reps)
        assertTrue(res.intervalDays >= 1)
        assertTrue(res.dueAtMillis > now)
    }

    @Test
    fun newCardRatedEasySchedulesLongerThanGood() {
        val good = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.GOOD, now)
        val easy = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.EASY, now)
        assertTrue(easy.intervalDays > good.intervalDays)
        assertTrue(easy.stability > good.stability)
        assertTrue(easy.difficulty < good.difficulty)
    }

    @Test
    fun againRatingResetsRepsAndIncrementsLapses() {
        val res = SrsEngine.review(
            currentStatus = SrsStatus.REVIEW,
            difficulty = 5.0,
            stability = 12.0,
            easeFactor = 2.5,
            reps = 4,
            lapses = 1,
            lastReviewAtMillis = now - 5 * 86_400_000L,
            rating = ReviewRating.AGAIN,
            nowMillis = now
        )
        assertEquals(SrsStatus.LEARNING, res.status)
        assertEquals(0, res.reps)
        assertEquals(2, res.lapses)
        assertEquals(0, res.intervalDays)
        assertTrue(res.difficulty > 5.0)
    }

    @Test
    fun repeatedGoodRatingsPromoteCardToMastered() {
        var status = SrsStatus.NEW
        var diff = 5.0
        var stab = 0.0
        var ease = 2.5
        var reps = 0
        var lapses = 0
        var last = 0L
        var t = now

        repeat(4) {
            val res = SrsEngine.review(status, diff, stab, ease, reps, lapses, last, ReviewRating.GOOD, t)
            status = res.status
            diff = res.difficulty
            stab = res.stability
            ease = res.easeFactor
            reps = res.reps
            lapses = res.lapses
            last = res.lastReviewAtMillis
            t = res.dueAtMillis
        }
        assertEquals(SrsStatus.MASTERED, status)
        assertTrue(stab >= 21.0)
    }

    @Test
    fun suspendedCardIsNeverDue() {
        assertFalse(SrsEngine.isDue(SrsStatus.SUSPENDED, 0L, now))
        assertTrue(SrsEngine.isDue(SrsStatus.NEW, 0L, now))
        assertTrue(SrsEngine.isDue(SrsStatus.REVIEW, now - 1000L, now))
        assertFalse(SrsEngine.isDue(SrsStatus.REVIEW, now + 86_400_000L, now))
    }

    @Test
    fun recallProbabilityDecaysOverElapsedTime() {
        val fresh = SrsEngine.recallProbability(stabilityDays = 10.0, elapsedDays = 0.5)
        val stale = SrsEngine.recallProbability(stabilityDays = 10.0, elapsedDays = 30.0)
        assertTrue(fresh > stale)
        assertTrue(fresh in 0.0..1.0)
        assertTrue(stale in 0.0..1.0)
    }
}
