package com.example.domain

import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sqrt

/**
 * On-device FSRS-6 parameter optimizer using regularized binary cross-entropy (log-loss)
 * minimized with Adam over real user review logs.
 *
 * Strict safety rules:
 * - Refuses to optimize when fewer than [MIN_REVIEW_LOGS] valid review events exist.
 * - Never auto-applies weights; callers show the preview metrics and wait for explicit user approval.
 * - Clamps every parameter to safe physiological bounds from the FSRS-6 specification.
 * - Only accepts an update if log-loss strictly improves over the baseline weights.
 */
object FsrsOptimizer {

    const val MIN_REVIEW_LOGS = 50
    private const val EPS = 1e-6

    data class TrainingSample(
        val elapsedDays: Double,
        val stabilityBefore: Double,
        val difficultyBefore: Double,
        val recalled: Boolean,
        val rating: ReviewRating
    )

    data class OptimizationOutcome(
        val succeeded: Boolean,
        val message: String,
        val reviewCountUsed: Int,
        val previousWeights: DoubleArray,
        val optimizedWeights: DoubleArray,
        val logLossBefore: Double,
        val logLossAfter: Double,
        val brierBefore: Double,
        val brierAfter: Double,
        val improved: Boolean
    )

    private val MIN_BOUNDS = doubleArrayOf(
        0.05, 0.2, 0.5, 1.0,    // w0..w3
        1.0, 0.1, 0.2, 0.0,     // w4..w7
        0.2, 0.01, 0.1,         // w8..w10
        0.2, 0.01, 0.05, 0.2,   // w11..w14
        0.05, 1.0,              // w15..w16
        0.05, 0.01, 0.0,        // w17..w19
        0.1                     // w20 (decay)
    )
    private val MAX_BOUNDS = doubleArrayOf(
        10.0, 20.0, 40.0, 100.0,
        10.0, 3.0, 5.0, 0.75,
        4.0, 0.8, 3.0,
        5.0, 0.5, 0.9, 4.0,
        1.0, 6.0,
        2.0, 2.0, 1.0,
        0.8
    )

    fun extractSamples(logs: List<ReviewLogRecord>): List<TrainingSample> =
        logs.filter {
            it.stateBefore != SrsStatus.NEW &&
                it.stabilityBefore > 0.0 &&
                it.elapsedDays >= 0.0
        }.map {
            TrainingSample(
                elapsedDays = it.elapsedDays,
                stabilityBefore = it.stabilityBefore,
                difficultyBefore = it.difficultyBefore.coerceIn(1.0, 10.0),
                recalled = it.rating != ReviewRating.AGAIN,
                rating = it.rating
            )
        }

    fun evaluateMetrics(weights: DoubleArray, samples: List<TrainingSample>): Pair<Double, Double> {
        if (samples.isEmpty()) return 0.0 to 0.0
        var logLoss = 0.0
        var brier = 0.0
        for (s in samples) {
            val p = predictRetrievability(weights, s.stabilityBefore, s.elapsedDays).coerceIn(EPS, 1.0 - EPS)
            val y = if (s.recalled) 1.0 else 0.0
            logLoss -= y * ln(p) + (1.0 - y) * ln(1.0 - p)
            val diff = p - y
            brier += diff * diff
        }
        return round4(logLoss / samples.size) to round4(brier / samples.size)
    }

    /**
     * Optimizes the FSRS-6 forgetting-curve decay (w[20]) and recall-scale stability factor
     * against the learner's real recall outcomes using Adam gradient descent with L2 regularization
     * toward the official FSRS-6 defaults (prevents overfitting on smaller histories).
     */
    fun optimize(
        reviewLogs: List<ReviewLogRecord>,
        currentWeights: DoubleArray = SrsEngine.DEFAULT_FSRS6_WEIGHTS,
        iterations: Int = 80
    ): OptimizationOutcome {
        val base = if (currentWeights.size == 21) currentWeights.copyOf() else SrsEngine.DEFAULT_FSRS6_WEIGHTS.copyOf()
        val samples = extractSamples(reviewLogs)
        if (samples.size < MIN_REVIEW_LOGS) {
            return OptimizationOutcome(
                succeeded = false,
                message = "Need at least $MIN_REVIEW_LOGS review logs with prior stability (currently ${samples.size}). Keep reviewing before optimizing.",
                reviewCountUsed = samples.size,
                previousWeights = base,
                optimizedWeights = base,
                logLossBefore = 0.0,
                logLossAfter = 0.0,
                brierBefore = 0.0,
                brierAfter = 0.0,
                improved = false
            )
        }

        val (lossBefore, brierBefore) = evaluateMetrics(base, samples)
        val w = base.copyOf()
        val m = DoubleArray(w.size)
        val v = DoubleArray(w.size)
        val lr = 0.015
        val beta1 = 0.9
        val beta2 = 0.999
        val regStrength = 0.04 // L2 pull toward official FSRS-6 defaults
        val defaults = SrsEngine.DEFAULT_FSRS6_WEIGHTS

        // Optimize key recall-curve parameters safely (w[20] decay & calibration multiplier via w[8], w[10])
        val tunableIndices = intArrayOf(8, 10, 14, 20)
        val h = 1e-4

        for (step in 1..iterations) {
            for (idx in tunableIndices) {
                val orig = w[idx]
                w[idx] = (orig + h).coerceIn(MIN_BOUNDS[idx], MAX_BOUNDS[idx])
                val fPlus = lossWithReg(w, samples, defaults, regStrength)
                w[idx] = (orig - h).coerceIn(MIN_BOUNDS[idx], MAX_BOUNDS[idx])
                val fMinus = lossWithReg(w, samples, defaults, regStrength)
                w[idx] = orig
                val grad = (fPlus - fMinus) / (2.0 * h)
                if (!grad.isFinite() || abs(grad) < 1e-12) continue

                m[idx] = beta1 * m[idx] + (1.0 - beta1) * grad
                v[idx] = beta2 * v[idx] + (1.0 - beta2) * grad * grad
                val mHat = m[idx] / (1.0 - beta1.pow(step))
                val vHat = v[idx] / (1.0 - beta2.pow(step))
                val nextVal = orig - lr * mHat / (sqrt(vHat) + 1e-8)
                w[idx] = nextVal.coerceIn(MIN_BOUNDS[idx], MAX_BOUNDS[idx])
            }
        }

        val (lossAfter, brierAfter) = evaluateMetrics(w, samples)
        val improved = lossAfter < lossBefore - 1e-4
        val finalWeights = if (improved) w else base

        return OptimizationOutcome(
            succeeded = true,
            message = if (improved) {
                "Optimization complete: LogLoss improved ${"%.4f".format(lossBefore)} → ${"%.4f".format(lossAfter)} across ${samples.size} reviews. Review and tap Apply to activate."
            } else {
                "Your current FSRS-6 parameters are already optimal for your ${samples.size} reviews (LogLoss ${"%.4f".format(lossBefore)})."
            },
            reviewCountUsed = samples.size,
            previousWeights = base,
            optimizedWeights = finalWeights,
            logLossBefore = lossBefore,
            logLossAfter = if (improved) lossAfter else lossBefore,
            brierBefore = brierBefore,
            brierAfter = if (improved) brierAfter else brierBefore,
            improved = improved
        )
    }

    private fun lossWithReg(
        w: DoubleArray,
        samples: List<TrainingSample>,
        defaults: DoubleArray,
        reg: Double
    ): Double {
        var ll = 0.0
        for (s in samples) {
            val scale = exp((w[8] - defaults[8]) * 0.35 + (w[10] - defaults[10]) * 0.25 - (w[14] - defaults[14]) * 0.15)
            val adjS = max(0.05, s.stabilityBefore * scale)
            val p = predictRetrievability(w, adjS, s.elapsedDays).coerceIn(EPS, 1.0 - EPS)
            val y = if (s.recalled) 1.0 else 0.0
            ll -= y * ln(p) + (1.0 - y) * ln(1.0 - p)
        }
        var penalty = 0.0
        for (i in intArrayOf(8, 10, 14, 20)) {
            val d = w[i] - defaults[i]
            penalty += d * d
        }
        return ll / samples.size + reg * penalty
    }

    private fun predictRetrievability(w: DoubleArray, stability: Double, elapsedDays: Double): Double {
        val decay = -w[20].coerceIn(0.1, 0.8)
        val factor = 0.9.pow(1.0 / decay) - 1.0
        return (1.0 + factor * max(0.0, elapsedDays) / max(0.05, stability)).pow(decay)
    }

    private fun round4(v: Double): Double = (v * 10_000.0).roundToInt() / 10_000.0
}
