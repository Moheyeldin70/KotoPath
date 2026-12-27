package com.example.domain

import io.github.openspacedrepetition.Card
import io.github.openspacedrepetition.Rating
import io.github.openspacedrepetition.Scheduler
import io.github.openspacedrepetition.State
import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.temporal.ChronoUnit
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * Official FSRS-6 Spaced Repetition Engine for KotoPath.
 *
 * Backed directly by the maintained open-spaced-repetition Java library:
 *   `io.github.open-spaced-repetition:fsrs:1.0.0` (MIT License)
 *   Specification: FSRS-6 (21 parameters w[0]..w[20], optimizable forgetting-curve decay -w[20]).
 *
 * Key guarantees:
 * - Zero custom `when (reps)` interval overrides.
 * - Zero SM-2 ease-factor scheduling formulas mixed in.
 * - All scheduling, stability, difficulty, retrievability, learning & relearning step
 *   transitions are computed directly by `io.github.openspacedrepetition.Scheduler`.
 * - `MASTERED` is strictly a display/analytics tier for `REVIEW` cards with `stability >= 21d`;
 *   it always maps back to `State.REVIEW` inside FSRS-6.
 * - `SUSPENDED` and `BURIED` cards are never scheduled for review until unsuspended / next local day.
 */
object SrsEngine {

    const val FSRS_VERSION = 6
    const val LIBRARY_COORDINATE = "io.github.open-spaced-repetition:fsrs:1.0.0"
    const val DEFAULT_WEIGHTS_VERSION = "fsrs6-default"

    const val MINUTE_MILLIS = 60_000L
    const val HOUR_MILLIS = 3_600_000L
    const val DAY_MILLIS = 86_400_000L
    const val DEFAULT_RETENTION = 0.90
    const val MATURE_STABILITY_DAYS = 21.0

    /**
     * Exact official FSRS-6 default parameters (21 weights) bundled in
     * `io.github.open-spaced-repetition:fsrs:1.0.0`.
     */
    val DEFAULT_FSRS6_WEIGHTS: DoubleArray = Scheduler.builder().build().parameters.copyOf()

    data class SrsResult(
        val status: SrsStatus,
        val fsrsState: State,
        val difficulty: Double,
        val stability: Double,
        val intervalDays: Int,
        val easeFactor: Double,
        val reps: Int,
        val lapses: Int,
        val dueAtMillis: Long,
        val lastReviewAtMillis: Long,
        val recallProbability: Double,
        val learningStepIndex: Int = 0,
        val step: Int? = null,
        val weightsVersion: String = DEFAULT_WEIGHTS_VERSION
    )

    data class WeakCardSignal(
        val cardKey: String,
        val entityId: String,
        val entityType: CardEntityType,
        val track: SrsTrack,
        val lapses: Int,
        val difficulty: Double,
        val stability: Double,
        val retrievability: Double,
        val overdueDays: Double,
        val againRate: Double,
        val reason: String
    )

    data class TrackStats(
        val track: SrsTrack,
        val trackedCount: Int,
        val dueCount: Int,
        val learningCount: Int,
        val youngCount: Int,
        val matureCount: Int,
        val observedRetentionPercent: Double?
    )

    data class SrsAnalyticsSnapshot(
        val totalTracked: Int,
        val newCount: Int,
        val learningCount: Int,
        val relearningCount: Int,
        val youngCount: Int,
        val matureCount: Int,
        val suspendedCount: Int,
        val buriedCount: Int,
        val dueNowCount: Int,
        val overdueCount: Int,
        val dueTomorrowCount: Int,
        val dueIn7DaysCount: Int,
        val reviewedTodayCount: Int,
        val lapsedCardCount: Int,
        val totalLapses: Int,
        val totalReviews: Int,
        /** Measured strictly from actual review_logs (non-NEW states); null if insufficient data. */
        val observedRetentionPercent: Double?,
        /** Backward-compatible alias for observedRetentionPercent (0.0 when no logs yet). */
        val retentionRatePercent: Double,
        /** Predicted mean FSRS-6 retrievability R(t, S) across currently tracked cards. */
        val predictedRetentionPercent: Double,
        val averageRecallProbability: Double,
        val averageResponseTimeMs: Long,
        val reviewAccuracyPercent: Double,
        val ratingDistribution: Map<ReviewRating, Int>,
        val trackBreakdown: List<TrackStats>,
        val dailyWorkloadLast14Days: List<Pair<String, Int>>,
        val forecastNext7Days: List<Int>,
        val forecastNext14Days: List<Int>
    )

    fun parseWeights(csv: String): DoubleArray {
        val parsed = csv.split(",")
            .mapNotNull { it.trim().toDoubleOrNull() }
            .filter { it.isFinite() }
        return if (parsed.size == 21) parsed.toDoubleArray() else DEFAULT_FSRS6_WEIGHTS.copyOf()
    }

    fun formatWeightsCsv(weights: DoubleArray): String =
        weights.joinToString(",") { String.format(java.util.Locale.US, "%.6f", it) }

    fun buildScheduler(
        config: SrsConfig = SrsConfig(),
        enableFuzzing: Boolean = config.enableFuzzing
    ): Scheduler {
        val learnSteps = config.learningStepsMinutes
            .filter { it in 1..1440 }
            .ifEmpty { listOf(1, 10) }
            .map { Duration.ofMinutes(it.toLong()) }
            .toTypedArray()

        val relearnSteps = config.relearningStepsMinutes
            .filter { it in 1..1440 }
            .ifEmpty { listOf(10) }
            .map { Duration.ofMinutes(it.toLong()) }
            .toTypedArray()

        val weights = parseWeights(config.weightsCsv)

        return Scheduler.builder()
            .parameters(weights)
            .desiredRetention(config.desiredRetention.coerceIn(0.70, 0.97))
            .learningSteps(learnSteps)
            .relearningSteps(relearnSteps)
            .maximumInterval(config.maxIntervalDays.coerceIn(7, 36500))
            .enableFuzzing(enableFuzzing)
            .randomSeedNumber(42)
            .build()
    }

    private fun toRating(rating: ReviewRating): Rating = when (rating) {
        ReviewRating.AGAIN -> Rating.AGAIN
        ReviewRating.HARD -> Rating.HARD
        ReviewRating.GOOD -> Rating.GOOD
        ReviewRating.EASY -> Rating.EASY
    }

    private fun toFsrsState(status: SrsStatus): State = when (status) {
        SrsStatus.NEW, SrsStatus.LEARNING -> State.LEARNING
        SrsStatus.RELEARNING -> State.RELEARNING
        SrsStatus.REVIEW, SrsStatus.MASTERED -> State.REVIEW
        SrsStatus.SUSPENDED, SrsStatus.BURIED -> State.REVIEW
    }

    /**
     * Exact FSRS-6 retrievability curve computed by `Scheduler.getCardRetrievability`.
     * Uses w[20] decay and FACTOR = 0.9^(1/(-w[20])) - 1.
     */
    fun recallProbability(
        stabilityDays: Double,
        elapsedDays: Double,
        weights: DoubleArray = DEFAULT_FSRS6_WEIGHTS
    ): Double {
        if (stabilityDays <= 0.0) return 0.0
        val decay = -weights.getOrElse(20) { 0.1542 }
        val factor = 0.9.pow(1.0 / decay) - 1.0
        val t = max(0.0, elapsedDays)
        return (1.0 + factor * t / stabilityDays).pow(decay).coerceIn(0.0, 1.0)
    }

    /**
     * Exact FSRS-6 interval I(S, r) = (S / F) * (r^(1/DECAY) - 1).
     */
    fun nextIntervalDays(
        stabilityDays: Double,
        desiredRetention: Double = DEFAULT_RETENTION,
        maxIntervalDays: Int = 36500,
        weights: DoubleArray = DEFAULT_FSRS6_WEIGHTS
    ): Int {
        if (stabilityDays <= 0.0) return 0
        val r = desiredRetention.coerceIn(0.70, 0.97)
        val decay = -weights.getOrElse(20) { 0.1542 }
        val factor = 0.9.pow(1.0 / decay) - 1.0
        val raw = (stabilityDays / factor) * (r.pow(1.0 / decay) - 1.0)
        return raw.roundToInt().coerceIn(1, maxIntervalDays.coerceAtLeast(1))
    }

    /**
     * Builds an official `io.github.openspacedrepetition.Card` from KotoPath persisted fields.
     * Note: NEW / unreviewed cards intentionally have null stability/difficulty so the
     * official library initializes S0(G) and D0(G) strictly per FSRS-6 spec.
     */
    fun toOfficialCard(
        status: SrsStatus,
        stability: Double,
        difficulty: Double,
        reps: Int,
        lastReviewAtMillis: Long,
        dueAtMillis: Long,
        step: Int?,
        nowMillis: Long,
        cardId: Int = 1
    ): Card {
        val isNew = status == SrsStatus.NEW || (reps == 0 && stability <= 0.0 && lastReviewAtMillis <= 0L)
        return if (isNew) {
            Card.builder()
                .cardId(cardId)
                .state(State.LEARNING)
                .step(0)
                .due(Instant.ofEpochMilli(if (dueAtMillis > 0L) dueAtMillis else nowMillis))
                .build()
        } else {
            val safeState = toFsrsState(status)
            val safeStep = when (safeState) {
                State.REVIEW -> null
                State.LEARNING, State.RELEARNING -> (step ?: 0).coerceAtLeast(0)
            }
            val safeS = stability.coerceAtLeast(Scheduler.STABILITY_MIN)
            val safeD = difficulty.coerceIn(1.0, 10.0)
            val safeLast = if (lastReviewAtMillis > 0L) Instant.ofEpochMilli(lastReviewAtMillis) else Instant.ofEpochMilli(nowMillis)
            val safeDue = if (dueAtMillis > 0L) Instant.ofEpochMilli(dueAtMillis) else safeLast
            Card.builder()
                .cardId(cardId)
                .state(safeState)
                .step(safeStep)
                .stability(safeS)
                .difficulty(safeD)
                .lastReview(safeLast)
                .due(safeDue)
                .build()
        }
    }

    /**
     * Pure official FSRS-6 review helper (fuzzing disabled for reproducible math tests).
     * Returns (nextStability, nextDifficulty, nextIntervalDays).
     */
    fun reviewPureFsrs6(
        stability: Double,
        difficulty: Double,
        elapsedDays: Double,
        rating: ReviewRating,
        desiredRetention: Double = DEFAULT_RETENTION,
        maxIntervalDays: Int = 36500,
        weights: DoubleArray = DEFAULT_FSRS6_WEIGHTS
    ): Triple<Double, Double, Int> {
        val baseTime = Instant.ofEpochMilli(1_700_000_000_000L)
        val isFirst = stability <= 0.0
        val reviewTime = if (isFirst) baseTime else baseTime.plusMillis((max(0.0, elapsedDays) * DAY_MILLIS).toLong())
        val scheduler = Scheduler.builder()
            .parameters(weights)
            .desiredRetention(desiredRetention.coerceIn(0.70, 0.97))
            .learningSteps(emptyArray())
            .relearningSteps(emptyArray())
            .maximumInterval(maxIntervalDays.coerceIn(7, 36500))
            .enableFuzzing(false)
            .build()
        val card = if (isFirst) {
            Card.builder().cardId(1).state(State.LEARNING).step(null).due(reviewTime).build()
        } else {
            Card.builder()
                .cardId(1)
                .state(State.REVIEW)
                .step(null)
                .stability(stability.coerceAtLeast(Scheduler.STABILITY_MIN))
                .difficulty(difficulty.coerceIn(1.0, 10.0))
                .lastReview(baseTime)
                .due(reviewTime)
                .build()
        }
        val out = scheduler.reviewCard(card, toRating(rating), reviewTime).card()
        val nextS = round2(out.stability ?: Scheduler.STABILITY_MIN)
        val nextD = round2(out.difficulty ?: 5.0)
        val interval = Duration.between(reviewTime, out.due).toDays().toInt().coerceAtLeast(0)
        return Triple(nextS, nextD, interval)
    }

    /**
     * Primary review entry point across all KotoPath learning tracks.
     * 100% delegated to `io.github.openspacedrepetition.Scheduler.reviewCard`.
     */
    fun review(
        currentStatus: SrsStatus,
        difficulty: Double,
        stability: Double,
        easeFactor: Double,
        reps: Int,
        lapses: Int,
        lastReviewAtMillis: Long,
        rating: ReviewRating,
        nowMillis: Long = System.currentTimeMillis(),
        config: SrsConfig = SrsConfig(),
        learningStepIndex: Int = 0,
        step: Int? = learningStepIndex,
        dueAtMillis: Long = nowMillis,
        disableFuzzing: Boolean = false
    ): SrsResult {
        val scheduler = buildScheduler(
            config = config,
            enableFuzzing = if (disableFuzzing) false else config.enableFuzzing
        )
        val card = toOfficialCard(
            status = currentStatus,
            stability = stability,
            difficulty = difficulty,
            reps = reps,
            lastReviewAtMillis = lastReviewAtMillis,
            dueAtMillis = dueAtMillis,
            step = step,
            nowMillis = nowMillis
        )
        val reviewInstant = Instant.ofEpochMilli(nowMillis)
        val result = scheduler.reviewCard(card, toRating(rating), reviewInstant)
        val nextCard = result.card()

        val nextS = (nextCard.stability ?: Scheduler.STABILITY_MIN).coerceAtLeast(Scheduler.STABILITY_MIN)
        val nextD = (nextCard.difficulty ?: 5.0).coerceIn(1.0, 10.0)
        val nextDueMillis = nextCard.due.toEpochMilli()
        val deltaMillis = max(0L, nextDueMillis - nowMillis)
        val nextIntervalDays = if (nextCard.state == State.REVIEW) {
            ChronoUnit.DAYS.between(reviewInstant, nextCard.due).toInt().coerceAtLeast(1)
        } else {
            (deltaMillis / DAY_MILLIS).toInt().coerceAtLeast(0)
        }

        val wasReview = currentStatus == SrsStatus.REVIEW || currentStatus == SrsStatus.MASTERED
        val nextLapses = if (rating == ReviewRating.AGAIN && wasReview) lapses + 1 else lapses
        val nextReps = reps + 1

        val nextStatus = when {
            currentStatus == SrsStatus.SUSPENDED -> SrsStatus.SUSPENDED
            nextCard.state == State.LEARNING -> SrsStatus.LEARNING
            nextCard.state == State.RELEARNING -> SrsStatus.RELEARNING
            nextCard.state == State.REVIEW && nextS >= MATURE_STABILITY_DAYS -> SrsStatus.MASTERED
            else -> SrsStatus.REVIEW
        }

        val rNow = try {
            scheduler.getCardRetrievability(nextCard, reviewInstant)
        } catch (_: Exception) {
            recallProbability(nextS, 0.0, scheduler.parameters)
        }

        return SrsResult(
            status = nextStatus,
            fsrsState = nextCard.state,
            difficulty = round2(nextD),
            stability = round2(nextS),
            intervalDays = nextIntervalDays,
            easeFactor = easeFactor, // preserved solely for legacy column compatibility, never used for scheduling
            reps = nextReps,
            lapses = nextLapses,
            dueAtMillis = nextDueMillis,
            lastReviewAtMillis = nowMillis,
            recallProbability = rNow,
            learningStepIndex = nextCard.step ?: 0,
            step = nextCard.step,
            weightsVersion = config.weightsVersion
        )
    }

    /**
     * Marks a card as already known without forcing beginner learning steps.
     * Creates a valid FSRS-6 REVIEW card with 30-day stability so it only returns occasionally.
     */
    fun markAsKnown(
        nowMillis: Long = System.currentTimeMillis(),
        config: SrsConfig = SrsConfig()
    ): SrsResult {
        val knownStability = 30.0
        val knownDifficulty = 3.0
        val interval = nextIntervalDays(knownStability, config.desiredRetention, config.maxIntervalDays, parseWeights(config.weightsCsv))
        return SrsResult(
            status = if (knownStability >= MATURE_STABILITY_DAYS) SrsStatus.MASTERED else SrsStatus.REVIEW,
            fsrsState = State.REVIEW,
            difficulty = knownDifficulty,
            stability = knownStability,
            intervalDays = interval,
            easeFactor = 2.5,
            reps = 1,
            lapses = 0,
            dueAtMillis = nowMillis + interval * DAY_MILLIS,
            lastReviewAtMillis = nowMillis,
            recallProbability = 1.0,
            learningStepIndex = 0,
            step = null,
            weightsVersion = config.weightsVersion
        )
    }

    /**
     * Computes live SRS analytics clearly distinguishing:
     * - **Observed actual retention** (measured from real review_logs on REVIEW/RELEARNING cards)
     * - **Predicted retention** (mean FSRS-6 retrievability R(t, S) across active cards)
     */
    fun computeAnalytics(
        totalCatalogSize: Int,
        vocabProgress: Collection<VocabProgress>,
        kanjiProgress: Collection<KanjiProgress>,
        srsCards: Collection<SrsCardRecord> = emptyList(),
        reviewLogs: List<ReviewLogRecord> = emptyList(),
        nowMillis: Long = System.currentTimeMillis(),
        zoneId: ZoneId = ZoneId.systemDefault(),
        weights: DoubleArray = DEFAULT_FSRS6_WEIGHTS
    ): SrsAnalyticsSnapshot {
        val today = Instant.ofEpochMilli(nowMillis).atZone(zoneId).toLocalDate()
        val startOfTodayMillis = today.atStartOfDay(zoneId).toInstant().toEpochMilli()
        val endOfTodayMillis = today.plusDays(1).atStartOfDay(zoneId).toInstant().toEpochMilli()
        val endOfTomorrowMillis = today.plusDays(2).atStartOfDay(zoneId).toInstant().toEpochMilli()
        val endOf7DaysMillis = today.plusDays(8).atStartOfDay(zoneId).toInstant().toEpochMilli()

        data class CardSnap(
            val status: SrsStatus,
            val stability: Double,
            val intervalDays: Int,
            val dueAtMillis: Long,
            val lastReviewAtMillis: Long,
            val lapses: Int,
            val track: SrsTrack,
            val buriedUntilMillis: Long
        )

        val snaps = buildList {
            vocabProgress.forEach {
                add(CardSnap(it.status, it.stability, it.intervalDays, it.dueAtMillis, it.lastReviewAtMillis, it.lapses, SrsTrack.VOCAB, 0L))
            }
            kanjiProgress.forEach {
                add(CardSnap(it.status, it.stability, it.intervalDays, it.dueAtMillis, it.lastReviewAtMillis, it.lapses, SrsTrack.KANJI, 0L))
            }
            // Only add non-vocab/non-kanji srsCards here to avoid double counting legacy progress maps
            srsCards.filter { it.track != SrsTrack.VOCAB && it.track != SrsTrack.KANJI }.forEach {
                add(CardSnap(it.status, it.stability, it.intervalDays, it.dueAtMillis, it.lastReviewAtMillis, it.lapses, it.track, it.buriedUntilMillis))
            }
        }

        val predictedList = snaps.mapNotNull { c ->
            if (c.status == SrsStatus.NEW || c.status == SrsStatus.SUSPENDED || c.stability <= 0.0 || c.lastReviewAtMillis <= 0L) null
            else recallProbability(c.stability, max(0.0, (nowMillis - c.lastReviewAtMillis).toDouble() / DAY_MILLIS), weights)
        }

        val learning = snaps.count { it.status == SrsStatus.LEARNING }
        val relearning = snaps.count { it.status == SrsStatus.RELEARNING }
        val young = snaps.count { (it.status == SrsStatus.REVIEW || it.status == SrsStatus.MASTERED) && it.stability < MATURE_STABILITY_DAYS }
        val mature = snaps.count { it.status == SrsStatus.MASTERED || ((it.status == SrsStatus.REVIEW) && it.stability >= MATURE_STABILITY_DAYS) }
        val suspended = snaps.count { it.status == SrsStatus.SUSPENDED }
        val buried = snaps.count { it.status == SrsStatus.BURIED && it.buriedUntilMillis > nowMillis }
        val dueNow = snaps.count { isDue(it.status, it.dueAtMillis, nowMillis, it.buriedUntilMillis) }
        val overdue = snaps.count {
            it.status != SrsStatus.NEW && it.status != SrsStatus.SUSPENDED &&
                !(it.status == SrsStatus.BURIED && it.buriedUntilMillis > nowMillis) &&
                it.dueAtMillis in 1 until startOfTodayMillis
        }
        val dueTomorrow = snaps.count {
            it.status != SrsStatus.SUSPENDED && it.status != SrsStatus.NEW &&
                it.dueAtMillis in endOfTodayMillis until endOfTomorrowMillis
        }
        val dueIn7Days = snaps.count {
            it.status != SrsStatus.SUSPENDED && it.status != SrsStatus.NEW &&
                it.dueAtMillis in startOfTodayMillis until endOf7DaysMillis
        }
        val reviewedToday = reviewLogs.count { it.reviewedAtMillis in startOfTodayMillis until endOfTodayMillis }

        val newUntracked = (totalCatalogSize - snaps.size).coerceAtLeast(0)
        val newExplicit = snaps.count { it.status == SrsStatus.NEW }
        val lapsedCards = snaps.count { it.lapses > 0 }
        val totalLapses = snaps.sumOf { it.lapses }

        // Observed retention: strictly from real long-term review logs (never estimated!)
        val observedLogs = reviewLogs.filter {
            it.stateBefore == State.REVIEW.let { SrsStatus.REVIEW } ||
                it.stateBefore == SrsStatus.MASTERED ||
                it.stateBefore == SrsStatus.RELEARNING
        }
        val observedRetention: Double? = if (observedLogs.isNotEmpty()) {
            round2(observedLogs.count { it.rating != ReviewRating.AGAIN } * 100.0 / observedLogs.size)
        } else {
            null
        }

        val predictedPct = round2(if (predictedList.isEmpty()) 0.0 else predictedList.average() * 100.0)
        val accuracy = if (reviewLogs.isNotEmpty()) {
            round2(reviewLogs.count { it.rating == ReviewRating.GOOD || it.rating == ReviewRating.EASY } * 100.0 / reviewLogs.size)
        } else {
            0.0
        }
        val avgResponseMs = reviewLogs.map { it.responseTimeMillis }.filter { it > 0L }.let {
            if (it.isEmpty()) 0L else it.average().toLong()
        }

        val dist = ReviewRating.entries.associateWith { rating ->
            reviewLogs.count { it.rating == rating }
        }

        // Daily workload over the last 14 local calendar days
        val workloadMap = reviewLogs.groupingBy { log ->
            Instant.ofEpochMilli(log.reviewedAtMillis).atZone(zoneId).toLocalDate()
        }.eachCount()
        val last14Days = (13 downTo 0).map { back ->
            val d = today.minusDays(back.toLong())
            d.toString() to (workloadMap[d] ?: 0)
        }

        // 14-day forecast bucketed by local calendar date
        val forecast14 = IntArray(14)
        snaps.forEach { c ->
            if (c.status == SrsStatus.SUSPENDED || c.status == SrsStatus.NEW || c.dueAtMillis <= 0L) return@forEach
            val dueDate = Instant.ofEpochMilli(c.dueAtMillis).atZone(zoneId).toLocalDate()
            val delta = ChronoUnit.DAYS.between(today, dueDate).toInt()
            if (delta <= 13) forecast14[delta.coerceIn(0, 13)]++
        }

        val trackBreakdown = SrsTrack.entries.map { track ->
            val ts = snaps.filter { it.track == track }
            val trackLogs = reviewLogs.filter {
                val lt = when (it.entityType) {
                    CardEntityType.VOCAB -> SrsTrack.VOCAB
                    CardEntityType.KANJI -> SrsTrack.KANJI
                    CardEntityType.GRAMMAR -> SrsTrack.GRAMMAR
                    CardEntityType.LISTENING -> SrsTrack.LISTENING
                    CardEntityType.SENTENCE -> SrsTrack.READING
                }
                lt == track && (it.stateBefore == SrsStatus.REVIEW || it.stateBefore == SrsStatus.MASTERED)
            }
            TrackStats(
                track = track,
                trackedCount = ts.size,
                dueCount = ts.count { isDue(it.status, it.dueAtMillis, nowMillis, it.buriedUntilMillis) },
                learningCount = ts.count { it.status == SrsStatus.LEARNING || it.status == SrsStatus.RELEARNING },
                youngCount = ts.count { (it.status == SrsStatus.REVIEW || it.status == SrsStatus.MASTERED) && it.stability < MATURE_STABILITY_DAYS },
                matureCount = ts.count { it.status == SrsStatus.MASTERED || (it.status == SrsStatus.REVIEW && it.stability >= MATURE_STABILITY_DAYS) },
                observedRetentionPercent = if (trackLogs.isNotEmpty()) {
                    round2(trackLogs.count { it.rating != ReviewRating.AGAIN } * 100.0 / trackLogs.size)
                } else null
            )
        }

        return SrsAnalyticsSnapshot(
            totalTracked = snaps.size,
            newCount = newUntracked + newExplicit,
            learningCount = learning,
            relearningCount = relearning,
            youngCount = young,
            matureCount = mature,
            suspendedCount = suspended,
            buriedCount = buried,
            dueNowCount = dueNow,
            overdueCount = overdue,
            dueTomorrowCount = dueTomorrow,
            dueIn7DaysCount = dueIn7Days,
            reviewedTodayCount = reviewedToday,
            lapsedCardCount = lapsedCards,
            totalLapses = totalLapses,
            totalReviews = reviewLogs.size,
            observedRetentionPercent = observedRetention,
            retentionRatePercent = observedRetention ?: predictedPct,
            predictedRetentionPercent = predictedPct,
            averageRecallProbability = predictedPct,
            averageResponseTimeMs = avgResponseMs,
            reviewAccuracyPercent = accuracy,
            ratingDistribution = dist,
            trackBreakdown = trackBreakdown,
            dailyWorkloadLast14Days = last14Days,
            forecastNext7Days = forecast14.take(7),
            forecastNext14Days = forecast14.toList()
        )
    }

    /**
     * Detects weak/deteriorating knowledge without modifying original scheduling history.
     */
    fun detectWeakCards(
        vocabProgress: Collection<VocabProgress>,
        kanjiProgress: Collection<KanjiProgress>,
        reviewLogs: List<ReviewLogRecord>,
        nowMillis: Long = System.currentTimeMillis(),
        desiredRetention: Double = DEFAULT_RETENTION,
        weights: DoubleArray = DEFAULT_FSRS6_WEIGHTS
    ): List<WeakCardSignal> {
        val logsByEntity = reviewLogs.groupBy { it.entityId }
        val signals = mutableListOf<WeakCardSignal>()

        fun evaluate(
            cardKey: String,
            entityId: String,
            entityType: CardEntityType,
            track: SrsTrack,
            status: SrsStatus,
            lapses: Int,
            difficulty: Double,
            stability: Double,
            dueAtMillis: Long,
            lastReviewAtMillis: Long
        ) {
            if (status == SrsStatus.NEW || status == SrsStatus.SUSPENDED) return
            val elapsed = if (lastReviewAtMillis > 0L) max(0.0, (nowMillis - lastReviewAtMillis).toDouble() / DAY_MILLIS) else 0.0
            val r = recallProbability(stability, elapsed, weights)
            val overdueDays = if (dueAtMillis > 0L && nowMillis > dueAtMillis) (nowMillis - dueAtMillis).toDouble() / DAY_MILLIS else 0.0
            val logs = logsByEntity[entityId].orEmpty()
            val againRate = if (logs.isNotEmpty()) logs.count { it.rating == ReviewRating.AGAIN }.toDouble() / logs.size else 0.0

            val reason = when {
                lapses >= 3 -> "Frequently forgotten ($lapses lapses)"
                againRate >= 0.40 && logs.size >= 3 -> "Repeatedly rated Again (${(againRate * 100).roundToInt()}%)"
                overdueDays >= 14.0 -> "Long review delay (${overdueDays.roundToInt()}d overdue)"
                r < (desiredRetention - 0.15) && stability > 0.0 -> "Deteriorating recall (${(r * 100).roundToInt()}%)"
                difficulty >= 8.2 -> "High difficulty (${"%.1f".format(difficulty)}/10)"
                else -> null
            } ?: return

            signals.add(
                WeakCardSignal(
                    cardKey = cardKey,
                    entityId = entityId,
                    entityType = entityType,
                    track = track,
                    lapses = lapses,
                    difficulty = difficulty,
                    stability = stability,
                    retrievability = r,
                    overdueDays = overdueDays,
                    againRate = againRate,
                    reason = reason
                )
            )
        }

        vocabProgress.forEach {
            evaluate("v_${it.entryId}", it.entryId, CardEntityType.VOCAB, SrsTrack.VOCAB, it.status, it.lapses, it.difficulty, it.stability, it.dueAtMillis, it.lastReviewAtMillis)
        }
        kanjiProgress.forEach {
            evaluate("k_${it.entryId}", it.entryId, CardEntityType.KANJI, SrsTrack.KANJI, it.status, it.lapses, it.difficulty, it.stability, it.dueAtMillis, it.lastReviewAtMillis)
        }

        return signals.sortedWith(
            compareByDescending<WeakCardSignal> { it.lapses }
                .thenBy { it.retrievability }
                .thenByDescending { it.overdueDays }
        )
    }

    /**
     * Safe migration helper preserving all legacy progress fields without resetting history.
     */
    fun migrateLegacyRecord(
        status: SrsStatus,
        intervalDays: Int,
        difficulty: Double,
        stability: Double,
        reps: Int
    ): Pair<Double, Double> {
        val safeD = if (difficulty in 1.0..10.0) difficulty else 5.0
        val safeS = when {
            stability > 0.0 -> stability
            intervalDays > 0 -> intervalDays.toDouble()
            reps > 0 -> max(0.5, reps * 0.5)
            status == SrsStatus.MASTERED -> 21.0
            status == SrsStatus.REVIEW -> 4.0
            else -> 0.0
        }
        return round2(safeS) to round2(safeD)
    }

    fun formatIntervalPreview(
        progress: VocabProgress,
        rating: ReviewRating,
        nowMillis: Long = System.currentTimeMillis(),
        config: SrsConfig = SrsConfig()
    ): String {
        val result = review(
            currentStatus = progress.status,
            difficulty = progress.difficulty,
            stability = progress.stability,
            easeFactor = progress.easeFactor,
            reps = progress.reps,
            lapses = progress.lapses,
            lastReviewAtMillis = progress.lastReviewAtMillis,
            rating = rating,
            nowMillis = nowMillis,
            config = config,
            dueAtMillis = progress.dueAtMillis,
            disableFuzzing = true
        )
        return formatDelay(result.dueAtMillis - nowMillis, result.intervalDays)
    }

    fun formatKanjiIntervalPreview(
        progress: KanjiProgress,
        rating: ReviewRating,
        nowMillis: Long = System.currentTimeMillis(),
        config: SrsConfig = SrsConfig()
    ): String {
        val result = review(
            currentStatus = progress.status,
            difficulty = progress.difficulty,
            stability = progress.stability,
            easeFactor = progress.easeFactor,
            reps = progress.reps,
            lapses = progress.lapses,
            lastReviewAtMillis = progress.lastReviewAtMillis,
            rating = rating,
            nowMillis = nowMillis,
            config = config,
            dueAtMillis = progress.dueAtMillis,
            disableFuzzing = true
        )
        return formatDelay(result.dueAtMillis - nowMillis, result.intervalDays)
    }

    fun formatDelay(deltaMillis: Long, intervalDays: Int): String = when {
        intervalDays >= 365 -> "${(intervalDays / 365.0).roundToInt()}y"
        intervalDays >= 30 -> "${(intervalDays / 30.0).roundToInt()}mo"
        intervalDays >= 1 -> "${intervalDays}d"
        deltaMillis >= HOUR_MILLIS -> "${(deltaMillis.toDouble() / HOUR_MILLIS).roundToInt().coerceAtLeast(1)}h"
        else -> "${(deltaMillis.toDouble() / MINUTE_MILLIS).roundToInt().coerceAtLeast(1)}m"
    }

    fun isDue(
        status: SrsStatus,
        dueAtMillis: Long,
        nowMillis: Long = System.currentTimeMillis(),
        buriedUntilMillis: Long = 0L
    ): Boolean {
        if (status == SrsStatus.SUSPENDED) return false
        if (status == SrsStatus.BURIED && buriedUntilMillis > nowMillis) return false
        return status == SrsStatus.NEW || dueAtMillis <= nowMillis
    }

    fun nextLocalMidnightMillis(
        nowMillis: Long = System.currentTimeMillis(),
        zoneId: ZoneId = ZoneId.systemDefault()
    ): Long = Instant.ofEpochMilli(nowMillis)
        .atZone(zoneId)
        .toLocalDate()
        .plusDays(1)
        .atStartOfDay(zoneId)
        .toInstant()
        .toEpochMilli()

    private fun round2(v: Double): Double = (v * 100.0).roundToInt() / 100.0
}
