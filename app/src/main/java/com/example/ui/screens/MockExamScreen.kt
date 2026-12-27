package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.domain.JlptLevel
import com.example.domain.JlptMockExamEngine
import com.example.domain.MockExamPaper
import com.example.domain.MockExamResult
import com.example.domain.MockExamSectionType
import com.example.ui.KotoPathViewModel
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalSuccessColor
import kotlinx.coroutines.delay

@Composable
fun MockExamScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    onBack: () -> Unit
) {
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val vocab by viewModel.vocabState.collectAsStateWithLifecycle()
    val explLang = LocalExplanationLanguage.current

    var selectedLevel by remember { mutableStateOf(if (profile.jlptLevel == JlptLevel.BEYOND_N1) JlptLevel.N1 else profile.jlptLevel) }
    var activePaper by remember { mutableStateOf<MockExamPaper?>(null) }
    var result by remember { mutableStateOf<MockExamResult?>(null) }
    var activeSection by remember { mutableStateOf(MockExamSectionType.VOCAB_KANJI) }
    val answers = remember { mutableStateMapOf<String, Int>() }
    var remainingSeconds by remember { mutableIntStateOf(0) }
    var startedAtMillis by remember { mutableStateOf(0L) }

    BackHandler {
        if (activePaper != null) {
            audioPlayer.stop()
            activePaper = null
            result = null
        } else {
            onBack()
        }
    }
    DisposableEffect(Unit) { onDispose { audioPlayer.stop() } }

    LaunchedEffect(activePaper?.id, result) {
        val paper = activePaper
        if (paper != null && result == null) {
            while (remainingSeconds > 0 && result == null) {
                delay(1000L)
                remainingSeconds--
            }
            if (remainingSeconds <= 0 && result == null) {
                val res = JlptMockExamEngine.scoreExam(paper, answers)
                result = res
                val elapsed = ((System.currentTimeMillis() - startedAtMillis) / 1000L).toInt().coerceAtLeast(1)
                viewModel.recordMockExamResult(paper.level, res.totalScore, res.totalQuestions, res.weakEntryIds, elapsed)
            }
        }
    }

    val paper = activePaper
    val res = result

    if (paper == null) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Icon(Icons.Default.Assignment, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text("JLPT Practice Exam", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                }
            }
            item {
                Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.onSecondaryContainer, modifier = Modifier.size(18.dp))
                        Text(
                            "Disclaimer: These timed exams are practice simulations generated from KotoPath's curriculum — NOT official JLPT exam papers.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(22.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Select Target Level", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            JlptMockExamEngine.supportedLevels.forEach { lvl ->
                                FilterChip(
                                    selected = selectedLevel == lvl,
                                    onClick = { selectedLevel = lvl },
                                    label = { Text(lvl.label) },
                                    modifier = Modifier.testTag("mock_level_${lvl.label.lowercase()}")
                                )
                            }
                        }
                        Text(
                            "4 timed sections: Vocab & Kanji (9) · Grammar (6) · Reading (4) · Listening (4)",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = {
                                val generated = JlptMockExamEngine.generateExam(
                                    level = selectedLevel,
                                    lang = explLang,
                                    vocab = vocab,
                                    kanji = viewModel.kanji,
                                    grammar = viewModel.grammar,
                                    readings = viewModel.readings
                                )
                                answers.clear()
                                activeSection = MockExamSectionType.VOCAB_KANJI
                                remainingSeconds = generated.timeLimitMinutes * 60
                                startedAtMillis = System.currentTimeMillis()
                                result = null
                                activePaper = generated
                            },
                            modifier = Modifier.fillMaxWidth().height(52.dp).testTag("start_mock_exam")
                        ) {
                            Text("Start ${selectedLevel.label} Simulation")
                        }
                    }
                }
            }
        }
        return
    }

    if (res != null) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(22.dp)) {
                    Column(Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(
                            Icons.Default.EmojiEvents,
                            contentDescription = null,
                            tint = if (res.passed) LocalSuccessColor.current else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(48.dp)
                        )
                        Text(
                            if (res.passed) "Passed Simulation!" else "Keep Practicing!",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text("${res.totalScore} / ${res.totalQuestions} (${res.percent}%) • Pass threshold ${paper.passScorePercent}%", style = MaterialTheme.typography.bodyMedium)
                        Text(paper.disclaimer, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Section Breakdown", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        res.sectionScores.forEach { (sec, pair) ->
                            val frac = if (pair.second == 0) 0f else pair.first.toFloat() / pair.second
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(sec.label, style = MaterialTheme.typography.bodyMedium)
                                    Text("${pair.first}/${pair.second} (${(frac * 100).toInt()}%)", fontWeight = FontWeight.SemiBold)
                                }
                                LinearProgressIndicator(progress = { frac }, modifier = Modifier.fillMaxWidth())
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        res.recommendations.forEach { rec ->
                            Text("• $rec", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
            items(paper.questions, key = { it.id }) { q ->
                val picked = answers[q.id]
                val ok = picked == q.correctIndex
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(14.dp)) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(q.section.label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            Text(if (ok) "Correct" else "Review", style = MaterialTheme.typography.labelSmall, color = if (ok) LocalSuccessColor.current else MaterialTheme.colorScheme.error)
                        }
                        Text(q.promptTitle, fontFamily = JapaneseFontFamily, fontWeight = FontWeight.SemiBold)
                        Text("Answer: ${q.options.getOrElse(q.correctIndex) { "" }}", style = MaterialTheme.typography.bodySmall, color = LocalSuccessColor.current)
                        Text(q.explanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            item {
                Button(onClick = { activePaper = null; result = null }, modifier = Modifier.fillMaxWidth().height(50.dp)) {
                    Text("Back to Exam Picker")
                }
            }
        }
        return
    }

    val mins = remainingSeconds / 60
    val secs = remainingSeconds % 60
    val sectionQuestions = paper.questions.filter { it.section == activeSection }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { audioPlayer.stop(); activePaper = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit exam")
                    }
                    JlptBadge(paper.level)
                    Spacer(Modifier.width(8.dp))
                    Text("Practice Sim", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(10.dp)) {
                    Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
                        Text("%02d:%02d".format(mins, secs), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
        item {
            LinearProgressIndicator(
                progress = { if (paper.questions.isEmpty()) 0f else answers.size.toFloat() / paper.questions.size },
                modifier = Modifier.fillMaxWidth()
            )
            Text("${answers.size} / ${paper.questions.size} answered", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MockExamSectionType.entries.forEach { sec ->
                    val count = paper.questions.count { it.section == sec }
                    if (count > 0) {
                        FilterChip(
                            selected = activeSection == sec,
                            onClick = { activeSection = sec },
                            label = { Text("${sec.label} ($count)") }
                        )
                    }
                }
            }
        }
        items(sectionQuestions, key = { it.id }) { q ->
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(q.promptTitle, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    if (q.promptSubtitle.isNotBlank()) {
                        Text(q.promptSubtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (!q.passageText.isNullOrBlank()) {
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f), shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                            Text(q.passageText, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(10.dp))
                        }
                    }
                    if (!q.audioText.isNullOrBlank() && q.section == MockExamSectionType.LISTENING) {
                        OutlinedButton(onClick = { audioPlayer.play(q.audioText, slow = false, repeat = 1, activeKey = q.id) }) {
                            Icon(Icons.Rounded.VolumeUp, null, Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Play Audio Prompt")
                        }
                    }
                    q.options.forEachIndexed { idx, opt ->
                        val picked = answers[q.id] == idx
                        Surface(
                            color = if (picked) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                            shape = RoundedCornerShape(12.dp),
                            border = if (picked) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier.fillMaxWidth().clickable { answers[q.id] = idx }
                        ) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(opt, fontFamily = JapaneseFontFamily, modifier = Modifier.weight(1f))
                                if (picked) Icon(Icons.Default.CheckCircle, contentDescription = "Selected", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
        item {
            Button(
                onClick = {
                    val computed = JlptMockExamEngine.scoreExam(paper, answers)
                    result = computed
                    val elapsed = ((System.currentTimeMillis() - startedAtMillis) / 1000L).toInt().coerceAtLeast(1)
                    viewModel.recordMockExamResult(paper.level, computed.totalScore, computed.totalQuestions, computed.weakEntryIds, elapsed)
                },
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("submit_mock_exam")
            ) {
                Text("Submit Exam (${answers.size}/${paper.questions.size})")
            }
        }
        item { Spacer(Modifier.height(20.dp)) }
    }
}
