package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.domain.JlptLevel
import com.example.domain.MatchingPair
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import com.example.i18n.AppStrings
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioControlBar
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalSuccessColor
import kotlin.math.roundToInt

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuizScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    onBack: () -> Unit,
    onOpenMockExam: () -> Unit = {}
) {
    val s = LocalAppStrings.current
    val lang = LocalAppLanguage.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val customLists by viewModel.customLists.collectAsStateWithLifecycle()
    val quizHistory by viewModel.quizHistory.collectAsStateWithLifecycle()
    val activeQuestions by viewModel.activeQuizQuestions.collectAsStateWithLifecycle()
    val vocabProgress by viewModel.vocabProgress.collectAsStateWithLifecycle()
    val vocabList by viewModel.vocabState.collectAsStateWithLifecycle()

    var selectedMode by remember { mutableStateOf(QuizMode.MIXED) }
    var selectedPool by remember { mutableStateOf(QuizPool.ALL_LEVEL) }
    var selectedLevel by remember { mutableStateOf<JlptLevel?>(profile.jlptLevel) }
    var selectedListId by remember { mutableStateOf<String?>(null) }
    var questionCount by remember { mutableFloatStateOf(10f) }

    // Quiz Runner state
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var quizFinished by remember { mutableStateOf(false) }
    var startedAtMillis by remember { mutableStateOf(0L) }
    val weakIds = remember { mutableStateListOf<String>() }

    // Matching mode state
    var matchingActive by remember { mutableStateOf(false) }
    var matchingPairs by remember { mutableStateOf<List<MatchingPair>>(emptyList()) }
    var shuffledMeanings by remember { mutableStateOf<List<Pair<String, String>>>(emptyList()) }
    var selectedJpId by remember { mutableStateOf<String?>(null) }
    val matchedIds = remember { mutableStateListOf<String>() }
    var matchMistakes by remember { mutableIntStateOf(0) }

    // ==================== MATCHING MODE RUNNER ====================
    if (matchingActive) {
        val allMatched = matchingPairs.isNotEmpty() && matchedIds.size == matchingPairs.size
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { matchingActive = false }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit quiz")
                    }
                    Text("Matching Pairs", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    Text("${matchedIds.size}/${matchingPairs.size}", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                }
            }
            item {
                LinearProgressIndicator(
                    progress = { if (matchingPairs.isEmpty()) 0f else matchedIds.size.toFloat() / matchingPairs.size },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            if (allMatched) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(48.dp))
                            Text("All pairs matched!", style = MaterialTheme.typography.headlineSmall)
                            Text("Mistakes: $matchMistakes", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Button(onClick = {
                                val elapsed = ((System.currentTimeMillis() - startedAtMillis) / 1000L).toInt().coerceAtLeast(1)
                                val sc = (matchingPairs.size - matchMistakes).coerceAtLeast(0)
                                viewModel.finishQuiz(sc, matchingPairs.size, emptyList(), elapsed)
                                matchingActive = false
                            }) { Text("Save & Return") }
                        }
                    }
                }
            } else {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            matchingPairs.forEach { pair ->
                                val isMatched = pair.entryId in matchedIds
                                val isSelected = selectedJpId == pair.entryId
                                val bg = when {
                                    isMatched -> LocalSuccessColor.current.copy(alpha = 0.2f)
                                    isSelected -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                Surface(
                                    color = bg,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = !isMatched) {
                                            selectedJpId = pair.entryId
                                            audioPlayer.speak(pair.japanese)
                                        }
                                ) {
                                    if (pair.annotated.isNotBlank()) {
                                        JapaneseReadingText(
                                            annotatedText = pair.annotated,
                                            romaji = pair.romaji,
                                            fontSize = 18.sp,
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 10.dp, horizontal = 8.dp)
                                        )
                                    } else {
                                        Text(
                                            pair.japanese,
                                            fontFamily = JapaneseFontFamily,
                                            style = MaterialTheme.typography.titleMedium,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            shuffledMeanings.forEach { (id, meaning) ->
                                val isMatched = id in matchedIds
                                val bg = if (isMatched) LocalSuccessColor.current.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surface
                                Surface(
                                    color = bg,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = !isMatched && selectedJpId != null) {
                                            if (selectedJpId == id) {
                                                matchedIds.add(id)
                                            } else {
                                                matchMistakes++
                                            }
                                            selectedJpId = null
                                        }
                                ) {
                                    Text(
                                        meaning,
                                        style = MaterialTheme.typography.bodyMedium,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,
                                        modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        return
    }

    // ==================== ACTIVE MULTIPLE-CHOICE RUNNER ====================
    if (activeQuestions.isNotEmpty()) {
        if (quizFinished) {
            val acc = if (activeQuestions.isNotEmpty()) (score * 100) / activeQuestions.size else 0
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(56.dp))
                        Text(s.quizResult, style = MaterialTheme.typography.headlineMedium)
                        Text(
                            "$score / ${activeQuestions.size} ($acc%)",
                            style = MaterialTheme.typography.displaySmall,
                            color = if (acc >= 75) LocalSuccessColor.current else MaterialTheme.colorScheme.primary
                        )
                        if (weakIds.isNotEmpty()) {
                            Text(
                                "${weakIds.distinct().size} items added to your weak-items review history.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                        Spacer(Modifier.height(6.dp))
                        Button(
                            onClick = {
                                viewModel.clearActiveQuiz()
                                quizFinished = false
                                currentIndex = 0
                                score = 0
                                selectedOption = null
                                weakIds.clear()
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Back to Quiz Studio") }
                    }
                }
            }
            return
        }

        val q = activeQuestions[currentIndex.coerceIn(0, activeQuestions.lastIndex)]
        val isSentenceOrder = q.sentenceFragments.isNotEmpty() && !q.correctOrderSentence.isNullOrBlank()
        val assembledIndices = remember(q.id) { mutableStateListOf<Int>() }
        var orderChecked by remember(q.id) { mutableStateOf(false) }
        val assembledText = assembledIndices.joinToString("") { q.sentenceFragments[it] }
        val orderIsCorrect = orderChecked && assembledText == q.correctOrderSentence
        val isQuestionAnswered = if (isSentenceOrder) orderChecked else selectedOption != null

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    IconButton(onClick = {
                        viewModel.clearActiveQuiz()
                        currentIndex = 0; score = 0; selectedOption = null; weakIds.clear()
                    }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Exit quiz")
                    }
                    Text("Question ${currentIndex + 1} / ${activeQuestions.size}", style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                    Text("Score: $score", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                }
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / activeQuestions.size },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        if (!isSentenceOrder && !q.annotatedPrompt.isNullOrBlank()) {
                            val promptLen = q.annotatedPrompt.length
                            val isMultiLine = q.annotatedPrompt.contains('\n')
                            val promptFontSize = when {
                                isMultiLine || promptLen > 85 -> 16.sp
                                promptLen > 24 -> 20.sp
                                else -> 30.sp
                            }
                            if (isMultiLine) {
                                Text(
                                    text = q.promptTitle,
                                    fontFamily = JapaneseFontFamily,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(6.dp),
                                    horizontalAlignment = Alignment.Start
                                ) {
                                    q.annotatedPrompt.split('\n').filter { it.isNotBlank() }.forEach { line ->
                                        JapaneseReadingText(
                                            annotatedText = line,
                                            fontSize = promptFontSize,
                                            horizontalAlignment = Alignment.Start
                                        )
                                    }
                                }
                            } else {
                                JapaneseReadingText(
                                    annotatedText = q.annotatedPrompt,
                                    romaji = q.romajiPrompt,
                                    fontSize = promptFontSize,
                                    horizontalAlignment = Alignment.CenterHorizontally
                                )
                            }
                        } else {
                            val titleStyle = if (q.promptTitle.length > 18) MaterialTheme.typography.titleLarge else MaterialTheme.typography.headlineMedium
                            Text(
                                text = q.promptTitle,
                                fontFamily = JapaneseFontFamily,
                                style = titleStyle,
                                textAlign = TextAlign.Center
                            )
                        }
                        if (q.promptSubtitle.isNotBlank()) {
                            Text(
                                text = q.promptSubtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                        if (!q.audioText.isNullOrBlank() && (!isSentenceOrder || orderChecked)) {
                            AudioControlBar(
                                audioPlayer = audioPlayer,
                                text = q.audioText,
                                activeKey = "quiz_${q.id}"
                            )
                        }
                    }
                }
            }

            if (isSentenceOrder) {
                item {
                    val slotColor = when {
                        !orderChecked -> MaterialTheme.colorScheme.surfaceContainerLow
                        orderIsCorrect -> LocalSuccessColor.current.copy(alpha = 0.16f)
                        else -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f)
                    }
                    Surface(
                        color = slotColor,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(
                            1.dp,
                            when {
                                !orderChecked -> MaterialTheme.colorScheme.outlineVariant
                                orderIsCorrect -> LocalSuccessColor.current
                                else -> MaterialTheme.colorScheme.error
                            }
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 84.dp)
                            .testTag("order_answer_area")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = if (assembledIndices.isEmpty()) "Tap phrases below to build the sentence..." else "Your sentence:",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (assembledIndices.isNotEmpty()) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    assembledIndices.forEachIndexed { pos, fragIdx ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clickable(enabled = !orderChecked) {
                                                    assembledIndices.removeAt(pos)
                                                }
                                                .testTag("order_selected_$pos")
                                        ) {
                                            Text(
                                                text = q.sentenceFragments[fragIdx],
                                                fontFamily = JapaneseFontFamily,
                                                style = MaterialTheme.typography.titleMedium,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        q.sentenceFragments.forEachIndexed { idx, frag ->
                            val isUsed = idx in assembledIndices
                            if (!isUsed) {
                                Surface(
                                    color = MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clickable(enabled = !orderChecked) {
                                            assembledIndices.add(idx)
                                            audioPlayer.speak(frag)
                                        }
                                        .testTag("order_frag_$idx")
                                ) {
                                    Text(
                                        text = frag,
                                        fontFamily = JapaneseFontFamily,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                if (!orderChecked) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    if (assembledIndices.isNotEmpty()) {
                                        assembledIndices.removeAt(assembledIndices.lastIndex)
                                    }
                                },
                                enabled = assembledIndices.isNotEmpty(),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("order_undo_button")
                            ) {
                                Text("Undo")
                            }
                            OutlinedButton(
                                onClick = { assembledIndices.clear() },
                                enabled = assembledIndices.isNotEmpty(),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("order_clear_button")
                            ) {
                                Text("Clear")
                            }
                            Button(
                                onClick = {
                                    orderChecked = true
                                    if (assembledText == q.correctOrderSentence) {
                                        score++
                                    } else {
                                        weakIds.add(q.entryId)
                                    }
                                    q.correctOrderSentence?.let { audioPlayer.speak(it) }
                                },
                                enabled = assembledIndices.size == q.sentenceFragments.size,
                                modifier = Modifier
                                    .weight(1.4f)
                                    .heightIn(min = 48.dp)
                                    .testTag("order_check_button")
                            ) {
                                Text("Check")
                            }
                        }
                    }
                }
            } else {
                items(q.options.size) { idx ->
                    val opt = q.options[idx]
                    val isCorrect = idx == q.correctIndex
                    val isPicked = selectedOption == idx
                    val bg = when {
                        selectedOption == null -> MaterialTheme.colorScheme.surface
                        isCorrect -> LocalSuccessColor.current.copy(alpha = 0.2f)
                        isPicked -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surface
                    }
                    Surface(
                        color = bg,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = selectedOption == null) {
                                selectedOption = idx
                                if (idx == q.correctIndex) score++ else weakIds.add(q.entryId)
                            }
                            .testTag("quiz_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(opt, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                            if (selectedOption != null && isCorrect) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Correct", tint = LocalSuccessColor.current)
                            }
                        }
                    }
                }
            }

            if (isQuestionAnswered) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            if (isSentenceOrder) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    if (orderIsCorrect) {
                                        Icon(Icons.Default.CheckCircle, contentDescription = "Correct", tint = LocalSuccessColor.current, modifier = Modifier.size(20.dp))
                                    }
                                    Text(
                                        text = if (orderIsCorrect) "Correct order!" else "Correct sentence:",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (orderIsCorrect) LocalSuccessColor.current else MaterialTheme.colorScheme.error,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                if (!q.annotatedPrompt.isNullOrBlank()) {
                                    JapaneseReadingText(
                                        annotatedText = q.annotatedPrompt,
                                        romaji = q.romajiPrompt,
                                        fontSize = 18.sp,
                                        horizontalAlignment = Alignment.Start
                                    )
                                } else {
                                    Text(
                                        text = q.correctOrderSentence.orEmpty(),
                                        fontFamily = JapaneseFontFamily,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                }
                            }
                            Text(
                                text = q.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
                item {
                    Button(
                        onClick = {
                            if (currentIndex < activeQuestions.lastIndex) {
                                currentIndex++
                                selectedOption = null
                                assembledIndices.clear()
                                orderChecked = false
                            } else {
                                val elapsed = ((System.currentTimeMillis() - startedAtMillis) / 1000L).toInt().coerceAtLeast(1)
                                viewModel.finishQuiz(score, activeQuestions.size, weakIds.toList(), elapsed)
                                quizFinished = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Text(if (currentIndex < activeQuestions.lastIndex) s.nextQuestion else s.finishQuiz)
                    }
                }
            }
        }
        return
    }

    // ==================== QUIZ STUDIO BUILDER ====================
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Icon(Icons.Default.Quiz, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Text(s.quizBuilder, style = MaterialTheme.typography.headlineSmall)
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.fillMaxWidth().clickable { onOpenMockExam() }.testTag("open_mock_exam_card")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column(modifier = Modifier.weight(1f)) {
                        Text("JLPT Practice Exam Simulator", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text("Timed N5–N1 simulations across Vocab, Kanji, Grammar, Reading & Listening", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text("Start →", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Quiz Mode", style = MaterialTheme.typography.titleSmall)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuizMode.entries.forEach { mode ->
                            val chipLabel = when (mode) {
                                QuizMode.CONJUGATION -> "CONJUGATION"
                                QuizMode.SENTENCE_ORDER -> "SENTENCE BUILDER"
                                QuizMode.SENTENCE_LISTENING -> "SENTENCE AUDIO"
                                QuizMode.DICTATION -> "DICTATION"
                                QuizMode.ERROR_CORRECTION -> "ERROR FIX"
                                QuizMode.TRANSLATION -> "TRANSLATION"
                                else -> mode.name.replace("_", " ")
                            }
                            FilterChip(
                                selected = selectedMode == mode,
                                onClick = { selectedMode = mode },
                                label = { Text(chipLabel) },
                                modifier = Modifier.testTag("quiz_mode_${mode.name.lowercase()}")
                            )
                        }
                    }

                    Text("Question Pool", style = MaterialTheme.typography.titleSmall)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuizPool.entries.forEach { pool ->
                            FilterChip(
                                selected = selectedPool == pool,
                                onClick = { selectedPool = pool },
                                label = { Text(pool.name.replace("_", " ")) }
                            )
                        }
                    }

                    if (selectedPool == QuizPool.CUSTOM_LIST && customLists.isNotEmpty()) {
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            customLists.forEach { list ->
                                FilterChip(
                                    selected = selectedListId == list.id,
                                    onClick = { selectedListId = list.id },
                                    label = { Text(list.title) }
                                )
                            }
                        }
                    }

                    Text("JLPT Level", style = MaterialTheme.typography.titleSmall)
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(selected = selectedLevel == null, onClick = { selectedLevel = null }, label = { Text(s.allLevels) })
                        JlptLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = selectedLevel == lvl,
                                onClick = { selectedLevel = lvl },
                                label = { Text(lvl.label) }
                            )
                        }
                    }

                    Text("Questions: ${questionCount.roundToInt()}", style = MaterialTheme.typography.titleSmall)
                    Slider(
                        value = questionCount,
                        onValueChange = { questionCount = it },
                        valueRange = 4f..20f,
                        steps = 15
                    )

                    Button(
                        onClick = {
                            startedAtMillis = System.currentTimeMillis()
                            if (selectedMode == QuizMode.MATCHING) {
                                val eligible = vocabList.filter { entry ->
                                    (selectedLevel == null || entry.jlptLevel == selectedLevel) &&
                                        vocabProgress[entry.id]?.status != com.example.domain.SrsStatus.SUSPENDED
                                }
                                val pairs = QuizEngine.buildMatchingPairs(
                                    vocab = eligible,
                                    lang = explLang,
                                    count = questionCount.roundToInt().coerceAtMost(8)
                                )
                                if (pairs.isEmpty()) {
                                    viewModel.showToast("No eligible words for matching pairs yet.")
                                } else {
                                    matchingPairs = pairs
                                    shuffledMeanings = pairs.map { p -> p.entryId to p.meaning }.shuffled()
                                    matchedIds.clear()
                                    selectedJpId = null
                                    matchMistakes = 0
                                    matchingActive = true
                                }
                            } else {
                                currentIndex = 0
                                score = 0
                                selectedOption = null
                                quizFinished = false
                                weakIds.clear()
                                viewModel.startQuiz(
                                    mode = selectedMode,
                                    pool = selectedPool,
                                    level = selectedLevel,
                                    count = questionCount.roundToInt(),
                                    customListId = selectedListId
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("start_quiz_button")
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text(s.startQuiz)
                    }
                }
            }
        }

        // Historical Quiz Performance Chart + List
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.History, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("Recent Quiz History", style = MaterialTheme.typography.titleMedium)
            }
        }

        if (quizHistory.isEmpty()) {
            item {
                Surface(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "Complete your first quiz to unlock accuracy trend charts and weak-item tracking.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            item {
                val recent = quizHistory.take(8).reversed()
                val barColor = MaterialTheme.colorScheme.primary
                val trackColor = MaterialTheme.colorScheme.surfaceVariant
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Accuracy Trend (last ${recent.size})", style = MaterialTheme.typography.labelLarge)
                        Spacer(Modifier.height(10.dp))
                        Canvas(modifier = Modifier.fillMaxWidth().height(90.dp)) {
                            val slotW = size.width / recent.size.coerceAtLeast(1)
                            val barW = slotW * 0.55f
                            recent.forEachIndexed { i, rec ->
                                val x = i * slotW + (slotW - barW) / 2f
                                drawRoundRect(
                                    color = trackColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(barW, size.height),
                                    cornerRadius = CornerRadius(10f, 10f)
                                )
                                val h = ((rec.accuracy / 100.0).coerceIn(0.05, 1.0) * size.height).toFloat()
                                drawRoundRect(
                                    color = barColor,
                                    topLeft = Offset(x, size.height - h),
                                    size = Size(barW, h),
                                    cornerRadius = CornerRadius(10f, 10f)
                                )
                            }
                        }
                    }
                }
            }

            items(quizHistory.take(10), key = { it.id }) { rec ->
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        JlptBadge(rec.jlptLevel)
                        Spacer(Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(rec.mode.replace("_", " "), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                            Text(AppStrings.formatDate(rec.completedAtMillis, lang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(
                            "${rec.score}/${rec.total} (${rec.accuracy.roundToInt()}%)",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (rec.accuracy >= 75.0) LocalSuccessColor.current else MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
        item { Spacer(Modifier.height(24.dp)) }
    }
}
