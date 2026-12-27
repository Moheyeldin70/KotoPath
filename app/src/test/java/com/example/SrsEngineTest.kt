package com.example

import com.example.domain.CardEntityType
import com.example.domain.FsrsOptimizer
import com.example.domain.JlptLevel
import com.example.domain.MultiText
import com.example.domain.ReviewDirection
import com.example.domain.ReviewLogRecord
import com.example.domain.ReviewRating
import com.example.domain.SrsConfig
import com.example.domain.SrsEngine
import com.example.domain.SrsSessionPlanner
import com.example.domain.SrsStatus
import com.example.domain.ExampleSentence
import com.example.domain.VocabEntry
import com.example.domain.VocabProgress
import io.github.openspacedrepetition.Card
import io.github.openspacedrepetition.Rating
import io.github.openspacedrepetition.Scheduler
import io.github.openspacedrepetition.State
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Duration
import java.time.Instant
import java.time.ZoneId

class SrsEngineTest {

    private val now = 1_750_000_000_000L

    @Test
    fun matchesOfficialFsrs6SchedulerReferenceDirectly() {
        val official = Scheduler.builder()
            .desiredRetention(0.90)
            .learningSteps(arrayOf(Duration.ofMinutes(1), Duration.ofMinutes(10)))
            .relearningSteps(arrayOf(Duration.ofMinutes(10)))
            .enableFuzzing(false)
            .build()

        val officialCard = Card.builder()
            .cardId(1)
            .state(State.LEARNING)
            .step(0)
            .due(Instant.ofEpochMilli(now))
            .build()

        val refOut = official.reviewCard(officialCard, Rating.GOOD, Instant.ofEpochMilli(now)).card()
        val kotoOut = SrsEngine.review(
            currentStatus = SrsStatus.NEW,
            difficulty = 5.0,
            stability = 0.0,
            easeFactor = 2.5,
            reps = 0,
            lapses = 0,
            lastReviewAtMillis = 0L,
            rating = ReviewRating.GOOD,
            nowMillis = now,
            config = SrsConfig(
                desiredRetention = 0.90,
                learningStepsMinutes = listOf(1, 10),
                relearningStepsMinutes = listOf(10),
                enableFuzzing = false
            ),
            disableFuzzing = true
        )

        assertEquals(refOut.state, kotoOut.fsrsState)
        assertEquals(refOut.stability!!, kotoOut.stability, 0.02)
        assertEquals(refOut.difficulty!!, kotoOut.difficulty, 0.02)
        assertEquals(refOut.due.toEpochMilli(), kotoOut.dueAtMillis)
        assertEquals(refOut.step, kotoOut.step)
    }

    @Test
    fun newCardSchedulesOrderedDelaysAcrossFourRatings() {
        val cfg = SrsConfig(learningStepsMinutes = listOf(1, 10), enableFuzzing = false)
        val again = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.AGAIN, now, cfg, disableFuzzing = true)
        val hard = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.HARD, now, cfg, disableFuzzing = true)
        val good = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.GOOD, now, cfg, disableFuzzing = true)
        val easy = SrsEngine.review(SrsStatus.NEW, 5.0, 0.0, 2.5, 0, 0, 0L, ReviewRating.EASY, now, cfg, disableFuzzing = true)

        assertEquals(SrsStatus.LEARNING, again.status)
        assertEquals(SrsStatus.LEARNING, hard.status)
        assertEquals(SrsStatus.LEARNING, good.status)
        assertEquals(SrsStatus.REVIEW, easy.status)

        assertTrue(again.dueAtMillis < hard.dueAtMillis)
        assertTrue(hard.dueAtMillis < good.dueAtMillis)
        assertTrue(good.dueAtMillis < easy.dueAtMillis)

        assertTrue(easy.stability > good.stability)
        assertTrue(easy.difficulty < good.difficulty)
    }

    @Test
    fun reviewCardAgainTransitionsToRelearningAndIncrementsLapses() {
        val cfg = SrsConfig(relearningStepsMinutes = listOf(10), enableFuzzing = false)
        val res = SrsEngine.review(
            currentStatus = SrsStatus.REVIEW,
            difficulty = 5.0,
            stability = 12.0,
            easeFactor = 2.5,
            reps = 4,
            lapses = 1,
            lastReviewAtMillis = now - 12 * SrsEngine.DAY_MILLIS,
            rating = ReviewRating.AGAIN,
            nowMillis = now,
            config = cfg,
            dueAtMillis = now,
            disableFuzzing = true
        )
        assertEquals(SrsStatus.RELEARNING, res.status)
        assertEquals(State.RELEARNING, res.fsrsState)
        assertEquals(2, res.lapses)
        assertEquals(5, res.reps)
        assertEquals(10L * SrsEngine.MINUTE_MILLIS, res.dueAtMillis - now)
        assertTrue("Lapse stability must drop sharply", res.stability < 12.0)
        assertTrue("Difficulty must rise on lapse", res.difficulty > 5.0)
    }

    @Test
    fun repeatedGoodRatingsGraduateToReviewThenMasteredDisplayTier() {
        val cfg = SrsConfig(learningStepsMinutes = listOf(1, 10), relearningStepsMinutes = listOf(10), enableFuzzing = false)
        var status = SrsStatus.NEW
        var diff = 5.0
        var stab = 0.0
        var reps = 0
        var lapses = 0
        var last = 0L
        var step: Int? = 0
        var due = now
        var t = now

        repeat(6) {
            val res = SrsEngine.review(
                currentStatus = status,
                difficulty = diff,
                stability = stab,
                easeFactor = 2.5,
                reps = reps,
                lapses = lapses,
                lastReviewAtMillis = last,
                rating = ReviewRating.GOOD,
                nowMillis = t,
                config = cfg,
                step = step,
                dueAtMillis = due,
                disableFuzzing = true
            )
            status = res.status
            diff = res.difficulty
            stab = res.stability
            reps = res.reps
            lapses = res.lapses
            last = res.lastReviewAtMillis
            step = res.step
            due = res.dueAtMillis
            t = res.dueAtMillis
        }

        assertEquals(SrsStatus.MASTERED, status)
        assertTrue("Expected stability >= 21d, got $stab", stab >= 21.0)
        // Confirm MASTERED still maps back to State.REVIEW inside FSRS-6
        val card = SrsEngine.toOfficialCard(status, stab, diff, reps, last, due, step, t)
        assertEquals(State.REVIEW, card.state)
    }

    @Test
    fun suspendedAndBuriedCardsAreRespectingDueChecks() {
        assertFalse(SrsEngine.isDue(SrsStatus.SUSPENDED, 0L, now))
        assertFalse(SrsEngine.isDue(SrsStatus.BURIED, now - 1000L, now, buriedUntilMillis = now + SrsEngine.HOUR_MILLIS))
        assertTrue(SrsEngine.isDue(SrsStatus.BURIED, now - 1000L, now, buriedUntilMillis = now - 1000L))
        assertTrue(SrsEngine.isDue(SrsStatus.NEW, 0L, now))
        assertTrue(SrsEngine.isDue(SrsStatus.REVIEW, now - 1000L, now))
        assertFalse(SrsEngine.isDue(SrsStatus.REVIEW, now + SrsEngine.DAY_MILLIS, now))
    }

    @Test
    fun markAsKnownCreatesMatureReviewCard() {
        val known = SrsEngine.markAsKnown(nowMillis = now)
        assertEquals(SrsStatus.MASTERED, known.status)
        assertEquals(State.REVIEW, known.fsrsState)
        assertTrue(known.intervalDays >= 21)
        assertTrue(known.dueAtMillis > now)
    }

    @Test
    fun nextLocalMidnightRespectsTimeZoneBoundary() {
        val tokyo = ZoneId.of("Asia/Tokyo")
        val midnight = SrsEngine.nextLocalMidnightMillis(now, tokyo)
        val local = Instant.ofEpochMilli(midnight).atZone(tokyo)
        assertEquals(0, local.hour)
        assertEquals(0, local.minute)
        assertTrue(midnight > now)
        assertTrue(midnight - now <= SrsEngine.DAY_MILLIS)
    }

    @Test
    fun sessionPlannerPausesNewCardsOnOverloadWithoutDroppingOverdue() {
        val dummyText = MultiText("ex", "مثال", "ex", "Bsp", "ej", "例")
        val dummyEx = ExampleSentence("例文", "例文", "reibun", dummyText)
        val catalog = (1..60).map { i ->
            VocabEntry(
                id = "v_$i",
                word = "語$i",
                reading = "ご$i",
                furigana = "語$i",
                romaji = "go$i",
                meanings = MultiText("word $i", "كلمة $i", "mot $i", "Wort $i", "palabra $i", "词 $i"),
                partOfSpeech = "Noun",
                jlptLevel = JlptLevel.N5,
                topic = "Daily",
                example = dummyEx,
                usageNote = dummyText,
                mnemonic = "",
                commonMistake = ""
            )
        }
        val progress = (1..40).associate { i ->
            "v_$i" to VocabProgress(
                entryId = "v_$i",
                status = SrsStatus.REVIEW,
                difficulty = 5.0,
                stability = 5.0,
                intervalDays = 5,
                reps = 3,
                dueAtMillis = now - (i + 2) * SrsEngine.DAY_MILLIS,
                lastReviewAtMillis = now - (i + 7) * SrsEngine.DAY_MILLIS
            )
        }
        val plan = SrsSessionPlanner.planDailyVocabSession(
            catalog = catalog,
            progressMap = progress,
            config = SrsConfig(maxReviewsPerDay = 40, dailyNewVocab = 15),
            nowMillis = now
        )
        assertTrue(plan.recoveryModeActive)
        assertEquals(40, plan.overdueTotal)
        assertEquals(0, plan.newAllowedToday)
        assertTrue(plan.items.isNotEmpty())
        assertTrue(plan.items.all { it.bucket == SrsSessionPlanner.QueueBucket.OVERDUE })
    }

    @Test
    fun optimizerGatesInsufficientHistoryAndOptimizesSyntheticHistory() {
        val tooFew = (1..20).map { i ->
            ReviewLogRecord(
                id = "r_$i", entityId = "v_$i", entityType = CardEntityType.VOCAB,
                direction = ReviewDirection.JP_TO_MEANING, rating = ReviewRating.GOOD,
                stateBefore = SrsStatus.REVIEW, stabilityBefore = 10.0, stabilityAfter = 15.0,
                difficultyBefore = 5.0, difficultyAfter = 5.0, elapsedDays = 10.0,
                scheduledDays = 10, responseTimeMillis = 900L, reviewedAtMillis = now - i * 1000L
            )
        }
        val blocked = FsrsOptimizer.optimize(tooFew)
        assertFalse(blocked.succeeded)
        assertEquals(20, blocked.reviewCountUsed)

        // 80 synthetic logs with higher lapse rate than default FSRS-6 predicts -> optimizer should lower loss or report valid run
        val synthetic = (1..80).map { i ->
            val forgot = i % 2 == 0
            ReviewLogRecord(
                id = "s_$i", entityId = "v_$i", entityType = CardEntityType.VOCAB,
                direction = ReviewDirection.JP_TO_MEANING,
                rating = if (forgot) ReviewRating.AGAIN else ReviewRating.GOOD,
                stateBefore = SrsStatus.REVIEW, stabilityBefore = 12.0, stabilityAfter = if (forgot) 2.0 else 18.0,
                difficultyBefore = 5.0, difficultyAfter = 5.0, elapsedDays = 12.0,
                scheduledDays = 12, responseTimeMillis = 1000L, reviewedAtMillis = now - i * 60_000L
            )
        }
        val out = FsrsOptimizer.optimize(synthetic)
        assertTrue(out.succeeded)
        assertEquals(80, out.reviewCountUsed)
        assertEquals(21, out.optimizedWeights.size)
        assertTrue(out.logLossAfter <= out.logLossBefore)
    }

    @Test
    fun formatIntervalPreviewReflectsFsrs6Steps() {
        val fresh = VocabProgress(entryId = "v_n5_001")
        val cfg = SrsConfig(learningStepsMinutes = listOf(1, 10), enableFuzzing = false)
        assertEquals("1m", SrsEngine.formatIntervalPreview(fresh, ReviewRating.AGAIN, now, cfg))
        assertEquals("6m", SrsEngine.formatIntervalPreview(fresh, ReviewRating.HARD, now, cfg))
        assertEquals("10m", SrsEngine.formatIntervalPreview(fresh, ReviewRating.GOOD, now, cfg))
        assertTrue(SrsEngine.formatIntervalPreview(fresh, ReviewRating.EASY, now, cfg).endsWith("d"))
    }
}
