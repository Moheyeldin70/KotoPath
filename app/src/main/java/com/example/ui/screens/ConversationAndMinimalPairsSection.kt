package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.JapaneseAudioPlayer
import com.example.audio.PitchAccentData
import com.example.domain.ConversationEngine
import com.example.domain.ConversationEvalResult
import com.example.domain.JlptLevel
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JlptBadge
import com.example.ui.components.PitchAccentChart
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MinimalPairsSection(
    audioPlayer: JapaneseAudioPlayer,
    activeKey: String?
) {
    val pairs = remember { PitchAccentData.minimalPairs }
    var quizIdx by remember { mutableIntStateOf(0) }
    var quizTargetFirst by remember(quizIdx) { mutableStateOf(quizIdx % 2 == 0) }
    var quizGuess by remember(quizIdx) { mutableStateOf<Boolean?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var attempts by remember { mutableIntStateOf(0) }

    val activeQuizPair = pairs[quizIdx % pairs.size]
    val targetWord = if (quizTargetFirst) activeQuizPair.first else activeQuizPair.second

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Hearing, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text("Minimal Pair Trainer", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Text("$score / $attempts", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    }
                    Text(
                        "Same kana: 「${activeQuizPair.reading}」 — listen to the carrier sentence and identify which pitch pattern was spoken.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = {
                            audioPlayer.play(targetWord.carrierSentence, slow = false, repeat = 1, activeKey = "mp_quiz_${activeQuizPair.id}")
                        },
                        modifier = Modifier.fillMaxWidth().testTag("minimal_pair_play_quiz")
                    ) {
                        Icon(Icons.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Play Hidden Sentence")
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(true to activeQuizPair.first, false to activeQuizPair.second).forEach { (isFirst, word) ->
                            val selected = quizGuess == isFirst
                            val isCorrect = isFirst == quizTargetFirst
                            val bg = when {
                                quizGuess == null -> MaterialTheme.colorScheme.surface
                                isCorrect -> LocalSuccessColor.current.copy(alpha = 0.22f)
                                selected -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surface
                            }
                            Surface(
                                color = bg,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable(enabled = quizGuess == null) {
                                        quizGuess = isFirst
                                        attempts++
                                        if (isCorrect) score++
                                    }
                            ) {
                                Column(Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(word.kanji, fontFamily = JapaneseFontFamily, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                                    Text(word.meaning, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Text("[${word.pitch.downstep}] ${word.pitch.patternType.label}", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                    if (quizGuess != null) {
                        Text(activeQuizPair.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                        OutlinedButton(
                            onClick = { quizIdx = (quizIdx + 1) % pairs.size },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Next Minimal Pair") }
                    }
                }
            }
        }

        items(pairs, key = { it.id }) { pair ->
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("「${pair.reading}」", fontFamily = JapaneseFontFamily, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("NHK / OJAD Verified", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }
                    Text(pair.note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    listOf(pair.first, pair.second).forEachIndexed { i, item ->
                        val key = "mp_${pair.id}_$i"
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text("${item.kanji} (${item.meaning})", fontFamily = JapaneseFontFamily, fontWeight = FontWeight.SemiBold)
                                        Text(item.carrierSentence, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    CompactAudioPair(
                                        audioPlayer = audioPlayer,
                                        text = item.carrierSentence,
                                        activeKey = key,
                                        isActive = activeKey == key,
                                        showRepeat = true
                                    )
                                }
                                PitchAccentChart(item.pitch)
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConversationAcademySection(
    audioPlayer: JapaneseAudioPlayer,
    activeKey: String?,
    isListening: Boolean,
    recognizedDraft: String?,
    onStartSpeak: (expectedJp: String, expectedKana: String) -> Unit,
    onStopSpeak: () -> Unit
) {
    val explLang = LocalExplanationLanguage.current
    var levelFilter by remember { mutableStateOf<JlptLevel?>(null) }
    val filtered = remember(levelFilter) {
        ConversationEngine.scenarios.filter { levelFilter == null || it.jlptLevel == levelFilter }
    }
    var selectedScenarioId by remember { mutableStateOf(ConversationEngine.scenarios.first().id) }
    val activeScenario = filtered.firstOrNull { it.id == selectedScenarioId } ?: filtered.first()
    var turnIdx by remember(activeScenario.id) { mutableIntStateOf(0) }
    val safeTurnIdx = turnIdx.coerceIn(0, activeScenario.turns.lastIndex)
    val turn = activeScenario.turns[safeTurnIdx]

    var replyInput by remember(activeScenario.id, safeTurnIdx) { mutableStateOf("") }
    var showModelReplies by remember(activeScenario.id, safeTurnIdx) { mutableStateOf(false) }
    var evalResult by remember(activeScenario.id, safeTurnIdx) { mutableStateOf<ConversationEvalResult?>(null) }

    if (!recognizedDraft.isNullOrBlank() && replyInput != recognizedDraft) {
        // Users can tap a chip to apply recognized text instead of overwriting manual typing
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                FilterChip(selected = levelFilter == null, onClick = { levelFilter = null }, label = { Text("All (${ConversationEngine.scenarios.size})") })
                JlptLevel.entries.forEach { lvl ->
                    val count = ConversationEngine.scenarios.count { it.jlptLevel == lvl }
                    if (count > 0) {
                        FilterChip(
                            selected = levelFilter == lvl,
                            onClick = { levelFilter = if (levelFilter == lvl) null else lvl },
                            label = { Text("${lvl.label} ($count)") }
                        )
                    }
                }
            }
        }

        item {
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                filtered.forEach { sc ->
                    FilterChip(
                        selected = sc.id == activeScenario.id,
                        onClick = { selectedScenarioId = sc.id },
                        label = { Text("${sc.jlptLevel.label}: ${sc.title.get(explLang)}") },
                        modifier = Modifier.testTag("conv_chip_${sc.id}")
                    )
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Forum, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(activeScenario.title.get(explLang), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        JlptBadge(activeScenario.jlptLevel)
                    }
                    Text(activeScenario.contextSummary.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        activeScenario.keyVocabulary.forEach { (jp, en) ->
                            Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(10.dp)) {
                                Text("$jp • $en", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                            }
                        }
                    }

                    // Partner turn bubble
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text("${turn.speakerLabel} • Turn ${safeTurnIdx + 1}/${activeScenario.turns.size} • ${turn.targetRegister}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                CompactAudioPair(
                                    audioPlayer = audioPlayer,
                                    text = turn.speakerJapanese,
                                    activeKey = "conv_${activeScenario.id}_$safeTurnIdx",
                                    isActive = activeKey == "conv_${activeScenario.id}_$safeTurnIdx"
                                )
                            }
                            JapaneseReadingText(turn.speakerFurigana, fontSize = 18.sp)
                            Text(turn.speakerTranslation.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    Text("Hint: ${turn.promptHint.get(explLang)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)

                    OutlinedTextField(
                        value = replyInput,
                        onValueChange = { replyInput = it },
                        label = { Text("Your Japanese reply") },
                        placeholder = { Text("Type or use microphone…") },
                        modifier = Modifier.fillMaxWidth().testTag("conv_reply_input"),
                        minLines = 2
                    )

                    if (!recognizedDraft.isNullOrBlank()) {
                        OutlinedButton(onClick = { replyInput = recognizedDraft }) {
                            Text("Use heard text: $recognizedDraft")
                        }
                    }

                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                if (isListening) onStopSpeak()
                                else onStartSpeak(turn.suggestedPolite, turn.suggestedPolite)
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(if (isListening) Icons.Default.Stop else Icons.Default.Mic, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (isListening) "Stop" else "Speak")
                        }
                        Button(
                            onClick = { evalResult = ConversationEngine.evaluateLearnerReply(turn, replyInput) },
                            modifier = Modifier.weight(1f).testTag("conv_check_reply")
                        ) {
                            Icon(Icons.Default.CheckCircle, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Check Reply")
                        }
                    }

                    evalResult?.let { ev ->
                        val color = when {
                            ev.matchPercent >= 80 && ev.registerMatchesTarget -> LocalSuccessColor.current
                            ev.matchPercent >= 50 -> LocalInfoColor.current
                            else -> MaterialTheme.colorScheme.error
                        }
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Keyword Match: ${ev.matchPercent}%", fontWeight = FontWeight.Bold, color = color)
                                    Text("Register: ${ev.registerDetected}", style = MaterialTheme.typography.labelSmall, color = if (ev.registerMatchesTarget) LocalSuccessColor.current else MaterialTheme.colorScheme.error)
                                }
                                Text(ev.feedback.get(explLang), style = MaterialTheme.typography.bodySmall)
                                if (ev.matchedKeywords.isNotEmpty()) {
                                    Text("Matched: ${ev.matchedKeywords.joinToString(", ")}", style = MaterialTheme.typography.labelSmall, color = LocalSuccessColor.current)
                                }
                                if (ev.missingKeywords.isNotEmpty()) {
                                    Text("Missing: ${ev.missingKeywords.joinToString(", ")}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { showModelReplies = !showModelReplies },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(if (showModelReplies) "Hide Model Replies" else "Show Polite & Casual Replies")
                    }

                    if (showModelReplies) {
                        listOf("Polite" to turn.suggestedPolite, "Casual" to turn.suggestedCasual).forEach { (label, text) ->
                            Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                        Text(text, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium)
                                    }
                                    OutlinedButton(onClick = { audioPlayer.play(text, slow = false, repeat = 1, activeKey = "model_${activeScenario.id}_$label") }) {
                                        Icon(Icons.Rounded.PlayArrow, contentDescription = "Listen")
                                    }
                                }
                            }
                        }
                    }

                    if (activeScenario.turns.size > 1) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { turnIdx = (safeTurnIdx - 1 + activeScenario.turns.size) % activeScenario.turns.size },
                                modifier = Modifier.weight(1f)
                            ) { Text("Prev Turn") }
                            Button(
                                onClick = { turnIdx = (safeTurnIdx + 1) % activeScenario.turns.size },
                                modifier = Modifier.weight(1f)
                            ) { Text("Next Turn") }
                        }
                    }
                }
            }
        }

        item {
            Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                    Text(
                        "Honesty Note: Replies are checked using deterministic Japanese keyword and politeness-register rules — not an external AI conversation model.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}
