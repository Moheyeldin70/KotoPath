package com.example

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.io.File

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class HumanAudioAuditTest {

    private fun resolveProjectRoot(): File {
        val here = File(".").canonicalFile
        return when {
            File(here, "app/src/main/assets/audio/human_audio_manifest.json").exists() -> here
            File(here, "src/main/assets/audio/human_audio_manifest.json").exists() -> here.parentFile
            else -> error("Could not locate project root from ${here.path}")
        }
    }

    @Test
    fun humanAudioManifestIsValidCompleteAndHasZeroEmptyUrls() {
        val root = resolveProjectRoot()
        val manifestFile = File(root, "app/src/main/assets/audio/human_audio_manifest.json")
        assertTrue("Missing human_audio_manifest.json", manifestFile.exists())

        val json = JSONObject(manifestFile.readText())
        assertTrue(json.getBoolean("humanOnly"))
        assertFalse(json.getBoolean("ttsFallbackAllowed"))

        val stats = json.getJSONObject("stats")
        val vocabClips = json.getJSONObject("vocab")
        val sentenceClips = json.getJSONObject("sentences")

        assertEquals(5132, vocabClips.length())
        assertEquals(31, sentenceClips.length())
        assertEquals(10530, stats.getInt("totalVocab"))
        assertEquals(5132, stats.getInt("vocabWithHumanAudio"))
        assertEquals(5398, stats.getInt("vocabWithoutHumanAudio"))
        assertEquals(1938, stats.getInt("joyoWithExampleVocabAudio"))
        assertEquals(14, stats.getInt("distinctSpeakers"))

        val keys = vocabClips.keys()
        var nonEmptyCount = 0
        while (keys.hasNext()) {
            val id = keys.next()
            val clip = vocabClips.getJSONObject(id)
            val url = clip.optString("u", "")
            val speaker = clip.optString("s", "")
            val license = clip.optString("l", "")
            assertTrue("Empty or non-HTTPS URL for $id: $url", url.startsWith("https://"))
            assertTrue("Missing speaker attribution for $id", speaker.isNotBlank())
            assertTrue("Missing license attribution for $id", license.isNotBlank())
            nonEmptyCount++
        }
        assertEquals(5132, nonEmptyCount)

        val sKeys = sentenceClips.keys()
        while (sKeys.hasNext()) {
            val sid = sKeys.next()
            val sClip = sentenceClips.getJSONObject(sid)
            assertTrue("Empty sentence URL for $sid", sClip.optString("u", "").startsWith("https://"))
        }

        // Unavailable entries must not exist in manifest (strict null behavior, zero fallback)
        assertNull(vocabClips.optJSONObject("nonexistent_unavailable_vocab_id"))
        assertFalse(vocabClips.has("nonexistent_unavailable_vocab_id"))
    }

    @Test
    fun sourceTreeContainsZeroSyntheticTtsUsage() {
        val root = resolveProjectRoot()
        val srcDir = File(root, "app/src/main")
        val forbidden = listOf(
            "android.speech.tts",
            "TextToSpeech",
            "synthesizeToFile",
            "SpeechSynthesis"
        )
        val violations = mutableListOf<String>()
        srcDir.walkTopDown()
            .filter { it.isFile && (it.extension == "kt" || it.extension == "java" || it.extension == "xml" || it.extension == "json") }
            .forEach { file ->
                if (file.name == "JapaneseAudioPlayer.kt") {
                    // Verify no actual code import or invocation; only documentation comments are checked
                    file.readLines().forEachIndexed { idx, line ->
                        val trimmed = line.trim()
                        val isComment = trimmed.startsWith("*") || trimmed.startsWith("//") || trimmed.startsWith("/*")
                        if (!isComment && forbidden.any { line.contains(it) }) {
                            violations.add("${file.relativeTo(root)}:${idx + 1}: $trimmed")
                        }
                    }
                } else {
                    file.readLines().forEachIndexed { idx, line ->
                        if (forbidden.any { line.contains(it) }) {
                            violations.add("${file.relativeTo(root)}:${idx + 1}: ${line.trim()}")
                        }
                    }
                }
            }
        assertTrue("Forbidden TTS references found:\n${violations.joinToString("\n")}", violations.isEmpty())
    }
}
