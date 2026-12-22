package com.example.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.max

enum class CharMatchStatus {
    MATCH, MISMATCH, MISSING, EXTRA
}

data class CharDiffToken(
    val text: String,
    val status: CharMatchStatus
)

/**
 * Result of comparing Android SpeechRecognizer text output against expected Japanese text.
 * Explicitly NOT a professional phonetic / pitch-accent scoring engine.
 */
data class SpeechComparisonResult(
    val expectedText: String,
    val expectedReading: String,
    val recognizedText: String,
    val matchPercent: Int,
    val tokens: List<CharDiffToken>,
    val mismatchedChars: List<String>,
    val summary: String
)

sealed interface SpeechUiState {
    data object Idle : SpeechUiState
    data object Listening : SpeechUiState
    data class Partial(val text: String) : SpeechUiState
    data class Result(val comparison: SpeechComparisonResult, val alternatives: List<String>) : SpeechUiState
    data class Error(val message: String) : SpeechUiState
    data class Unavailable(val message: String) : SpeechUiState
}

/**
 * Pure Kotlin Japanese speech-recognition text comparison engine.
 * Normalizes punctuation, whitespace, and katakana → hiragana for fair reading comparison.
 */
object SpeechComparisonEngine {

    private val stripRegex = Regex("[\\s、。！？「」『』（）()・.,!?ー\\-〜～\\[\\]]")

    fun katakanaToHiragana(input: String): String = buildString(input.length) {
        for (ch in input) {
            if (ch in '\u30A1'..'\u30F6') {
                append((ch.code - 0x60).toChar())
            } else {
                append(ch)
            }
        }
    }

    fun normalize(input: String): String {
        val cleaned = input.substringBefore("/").replace(stripRegex, "").lowercase()
        return katakanaToHiragana(cleaned)
    }

    fun compare(
        expectedText: String,
        expectedReading: String,
        recognizedText: String
    ): SpeechComparisonResult {
        val expNorm = normalize(expectedText)
        val readNorm = normalize(expectedReading)
        val recNorm = normalize(recognizedText)

        // Compare against whichever normalized target (kanji form or kana reading) matches closer
        val scoreVsText = similarityScore(expNorm, recNorm)
        val scoreVsReading = if (readNorm.isNotEmpty()) similarityScore(readNorm, recNorm) else 0.0
        val useReading = scoreVsReading > scoreVsText
        val target = if (useReading) readNorm else expNorm

        val tokens = buildDiffTokens(target, recNorm)
        val mismatched = tokens
            .filter { it.status == CharMatchStatus.MISMATCH || it.status == CharMatchStatus.MISSING }
            .map { it.text }
            .distinct()

        val matchPct = (max(scoreVsText, scoreVsReading) * 100.0).toInt().coerceIn(0, 100)
        val summary = when {
            recNorm.isEmpty() -> "No Japanese speech detected. Try speaking closer to the microphone."
            matchPct >= 90 -> "Strong recognition match! The recognizer heard your phrase cleanly."
            matchPct >= 65 -> "Partial recognition match — listen again slowly and focus on the highlighted characters."
            else -> "Low recognition match — try the slow playback first, then repeat clearly."
        }

        return SpeechComparisonResult(
            expectedText = expectedText,
            expectedReading = expectedReading,
            recognizedText = recognizedText,
            matchPercent = matchPct,
            tokens = tokens,
            mismatchedChars = mismatched,
            summary = summary
        )
    }

    private fun similarityScore(a: String, b: String): Double {
        if (a.isEmpty() && b.isEmpty()) return 1.0
        if (a.isEmpty() || b.isEmpty()) return 0.0
        val dist = levenshtein(a, b)
        return (1.0 - dist.toDouble() / max(a.length, b.length).toDouble()).coerceIn(0.0, 1.0)
    }

    private fun levenshtein(a: String, b: String): Int {
        val prev = IntArray(b.length + 1) { it }
        val curr = IntArray(b.length + 1)
        for (i in 1..a.length) {
            curr[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                curr[j] = minOf(curr[j - 1] + 1, prev[j] + 1, prev[j - 1] + cost)
            }
            curr.copyInto(prev)
        }
        return prev[b.length]
    }

    private fun buildDiffTokens(target: String, actual: String): List<CharDiffToken> {
        val m = target.length
        val n = actual.length
        val dp = Array(m + 1) { IntArray(n + 1) }
        for (i in m - 1 downTo 0) {
            for (j in n - 1 downTo 0) {
                dp[i][j] = if (target[i] == actual[j]) {
                    1 + dp[i + 1][j + 1]
                } else {
                    max(dp[i + 1][j], dp[i][j + 1])
                }
            }
        }
        val tokens = mutableListOf<CharDiffToken>()
        var i = 0
        var j = 0
        while (i < m && j < n) {
            when {
                target[i] == actual[j] -> {
                    tokens.add(CharDiffToken(target[i].toString(), CharMatchStatus.MATCH))
                    i++; j++
                }
                dp[i + 1][j] >= dp[i][j + 1] -> {
                    // Check for direct substitution if next characters match
                    if (i + 1 <= m && j + 1 <= n && (i + 1 == m || j + 1 == n || dp[i + 1][j + 1] == dp[i][j])) {
                        tokens.add(CharDiffToken(target[i].toString(), CharMatchStatus.MISMATCH))
                        i++; j++
                    } else {
                        tokens.add(CharDiffToken(target[i].toString(), CharMatchStatus.MISSING))
                        i++
                    }
                }
                else -> {
                    tokens.add(CharDiffToken(actual[j].toString(), CharMatchStatus.EXTRA))
                    j++
                }
            }
        }
        while (i < m) {
            tokens.add(CharDiffToken(target[i].toString(), CharMatchStatus.MISSING))
            i++
        }
        while (j < n) {
            tokens.add(CharDiffToken(actual[j].toString(), CharMatchStatus.EXTRA))
            j++
        }
        return tokens
    }
}

/**
 * Wraps Android's on-device SpeechRecognizer configured for Japanese (`ja-JP`).
 * Must be instantiated and called on the main thread.
 */
class JapaneseSpeechRecognizer(private val context: Context) {

    private var recognizer: SpeechRecognizer? = null
    private var expectedText: String = ""
    private var expectedReading: String = ""

    private val _state = MutableStateFlow<SpeechUiState>(SpeechUiState.Idle)
    val state: StateFlow<SpeechUiState> = _state.asStateFlow()

    val isAvailable: Boolean
        get() = try {
            SpeechRecognizer.isRecognitionAvailable(context)
        } catch (_: Exception) {
            false
        }

    fun reset() {
        _state.value = SpeechUiState.Idle
    }

    fun startListening(expectedJapanese: String, expectedKana: String = expectedJapanese) {
        expectedText = expectedJapanese
        expectedReading = expectedKana

        if (!isAvailable) {
            _state.value = SpeechUiState.Unavailable(
                "Japanese speech recognition service is unavailable on this device. Install or enable Google Speech Services to record pronunciation."
            )
            return
        }

        try {
            if (recognizer == null) {
                recognizer = SpeechRecognizer.createSpeechRecognizer(context).apply {
                    setRecognitionListener(object : RecognitionListener {
                        override fun onReadyForSpeech(params: Bundle?) {
                            _state.value = SpeechUiState.Listening
                        }

                        override fun onBeginningOfSpeech() {}
                        override fun onRmsChanged(rmsdB: Float) {}
                        override fun onBufferReceived(buffer: ByteArray?) {}
                        override fun onEndOfSpeech() {}

                        override fun onError(error: Int) {
                            val msg = when (error) {
                                SpeechRecognizer.ERROR_AUDIO -> "Microphone audio error."
                                SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission is required."
                                SpeechRecognizer.ERROR_NETWORK, SpeechRecognizer.ERROR_NETWORK_TIMEOUT -> "Network error during speech recognition."
                                SpeechRecognizer.ERROR_NO_MATCH -> "Could not recognize Japanese speech. Try speaking clearly."
                                SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "No speech heard before timeout."
                                SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> "Recognizer is busy. Please wait a moment."
                                else -> "Speech recognition could not complete (code $error)."
                            }
                            _state.value = SpeechUiState.Error(msg)
                        }

                        override fun onResults(results: Bundle?) {
                            val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
                            val best = matches.firstOrNull().orEmpty()
                            if (best.isBlank()) {
                                _state.value = SpeechUiState.Error("No Japanese speech detected.")
                            } else {
                                // Pick best alternative against expected reading/text
                                val scored = matches.map { candidate ->
                                    candidate to SpeechComparisonEngine.compare(expectedText, expectedReading, candidate)
                                }.maxByOrNull { it.second.matchPercent }!!
                                _state.value = SpeechUiState.Result(
                                    comparison = scored.second,
                                    alternatives = matches
                                )
                            }
                        }

                        override fun onPartialResults(partialResults: Bundle?) {
                            val text = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                                ?.firstOrNull().orEmpty()
                            if (text.isNotBlank()) _state.value = SpeechUiState.Partial(text)
                        }

                        override fun onEvent(eventType: Int, params: Bundle?) {}
                    })
                }
            }

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ja-JP")
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "ja-JP")
                putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, true)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
            }
            _state.value = SpeechUiState.Listening
            recognizer?.startListening(intent)
        } catch (e: Exception) {
            _state.value = SpeechUiState.Error(e.localizedMessage ?: "Failed to start Japanese speech recognition.")
        }
    }

    fun stopListening() {
        try {
            recognizer?.stopListening()
        } catch (_: Exception) {
        }
    }

    fun cancel() {
        try {
            recognizer?.cancel()
            _state.value = SpeechUiState.Idle
        } catch (_: Exception) {
        }
    }

    fun release() {
        try {
            recognizer?.destroy()
        } catch (_: Exception) {
        } finally {
            recognizer = null
        }
    }
}
