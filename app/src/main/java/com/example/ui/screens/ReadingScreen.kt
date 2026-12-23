package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.animateColorAsState
import com.example.audio.JapaneseAudioPlayer
import com.example.audio.VoicePreference
import com.example.domain.AppLanguage
import com.example.domain.BookmarkKind
import com.example.domain.JlptLevel
import com.example.domain.ReadingPassage
import com.example.domain.ReadingVocabToken
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ReadingScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    onBack: () -> Unit
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val speechRate by audioPlayer.speechRate.collectAsStateWithLifecycle()
    val ttsAvailable by audioPlayer.isAvailable.collectAsStateWithLifecycle()
    val ttsStatus by audioPlayer.statusMessage.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()
    val voicePref by audioPlayer.voicePreference.collectAsStateWithLifecycle()

    var selectedLevel by remember { mutableStateOf<JlptLevel?>(null) }
    var activePassage by remember { mutableStateOf<ReadingPassage?>(null) }
    var localFurigana by remember(profile.readingDisplayMode) { mutableStateOf(profile.readingDisplayMode.showsFurigana) }
    var showTranscript by remember { mutableStateOf(true) }
    var showTranslations by remember { mutableStateOf(false) }
    var inspectedToken by remember { mutableStateOf<ReadingVocabToken?>(null) }
    val selectedAnswers = remember { mutableStateMapOf<String, Int>() }

    val bookmarkedIds = remember(bookmarks) {
        bookmarks.filter { it.kind == BookmarkKind.READING && it.favorite }.map { it.entryId }.toSet()
    }

    val filteredPassages = remember(viewModel.readings, selectedLevel) {
        viewModel.readings.filter { selectedLevel == null || it.jlptLevel == selectedLevel }
    }

    if (activePassage != null) {
        val passage = activePassage!!
        val fullText = passage.sentences.joinToString(" ") { it.japanese }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                    IconButton(onClick = { activePassage = null; audioPlayer.stop() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to library")
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(passage.title, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.titleLarge)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            JlptBadge(passage.jlptLevel)
                            Text("${passage.estimatedMinutes} min · ${passage.topic}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    IconButton(onClick = { viewModel.toggleBookmark(passage.id, BookmarkKind.READING) }) {
                        Icon(
                            if (passage.id in bookmarkedIds) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = "Bookmark passage",
                            tint = if (passage.id in bookmarkedIds) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Audio Listening Studio Bar
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { audioPlayer.speak(fullText) },
                                enabled = ttsAvailable,
                                modifier = Modifier.testTag("reading_play_button")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Listen")
                            }
                            OutlinedButton(onClick = { audioPlayer.speak(fullText) }, enabled = ttsAvailable) {
                                Icon(Icons.Default.Replay, contentDescription = "Repeat", modifier = Modifier.size(18.dp))
                            }
                            OutlinedButton(onClick = { audioPlayer.stop() }) {
                                Icon(Icons.Default.Stop, contentDescription = "Stop", modifier = Modifier.size(18.dp))
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.horizontalScroll(rememberScrollState())
                        ) {
                            Text("${s.speed}:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            listOf(0.6f, 0.8f, 1.0f, 1.25f).forEach { rate ->
                                FilterChip(
                                    selected = kotlin.math.abs(speechRate - rate) < 0.05f,
                                    onClick = { audioPlayer.setRate(rate) },
                                    label = { Text("${rate}x") }
                                )
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.horizontalScroll(rememberScrollState())
                        ) {
                            Text("Voice:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            VoicePreference.entries.forEach { pref ->
                                FilterChip(
                                    selected = voicePref == pref,
                                    onClick = { audioPlayer.setVoicePreference(pref) },
                                    label = { Text(pref.label) }
                                )
                            }
                        }
                        if (!ttsAvailable && ttsStatus != null) {
                            Text(ttsStatus ?: "", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Icon(Icons.Default.Subtitles, contentDescription = null, modifier = Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
                                Text(s.transcript, style = MaterialTheme.typography.bodySmall)
                                Switch(checked = showTranscript, onCheckedChange = { showTranscript = it })
                            }
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(s.furigana, style = MaterialTheme.typography.bodySmall)
                                Switch(checked = localFurigana, onCheckedChange = { localFurigana = it })
                            }
                        }
                    }
                }
            }

            // Sentences
            if (showTranscript) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Passage", style = MaterialTheme.typography.titleMedium)
                        TextButton(onClick = { showTranslations = !showTranslations }) {
                            Icon(Icons.Default.Translate, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(if (showTranslations) "Hide translation" else "Show translation")
                        }
                    }
                }

                items(passage.sentences.size) { sIdx ->
                    val sentence = passage.sentences[sIdx]
                    val sKey = "read_${passage.id}_$sIdx"
                    val isPlaying = activeAudioKey == sKey
                    val cardBg by animateColorAsState(
                        if (isPlaying) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                        label = "readSentBg"
                    )
                    Surface(
                        color = cardBg,
                        shape = RoundedCornerShape(16.dp),
                        border = if (isPlaying) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                JapaneseReadingText(
                                    annotatedText = sentence.furigana,
                                    mode = profile.readingDisplayMode,
                                    overrideFurigana = localFurigana,
                                    fontSize = 17.sp
                                )
                                AnimatedVisibility(visible = showTranslations) {
                                    Text(
                                        text = sentence.translation.get(explLang),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            CompactAudioPair(
                                audioPlayer = audioPlayer,
                                text = sentence.japanese,
                                activeKey = sKey,
                                isActive = isPlaying,
                                showRepeat = true
                            )
                        }
                    }
                }
            }

            // Tap-to-translate Vocabulary Chips
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Key Vocabulary (tap to inspect)", style = MaterialTheme.typography.titleSmall)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            passage.vocabTokens.forEach { token ->
                                SuggestionChip(
                                    onClick = { inspectedToken = token },
                                    label = { Text(token.surface, fontFamily = JapaneseFontFamily) }
                                )
                            }
                        }
                    }
                }
            }

            // Comprehension Quiz
            item {
                Text("Comprehension Check", style = MaterialTheme.typography.titleMedium)
            }
            items(passage.questions.size) { qIdx ->
                val q = passage.questions[qIdx]
                val key = "${passage.id}_$qIdx"
                val chosen = selectedAnswers[key]
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(q.question.get(explLang), style = MaterialTheme.typography.titleSmall)
                        q.options.forEachIndexed { oIdx, opt ->
                            val bg = when {
                                chosen == null -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                                oIdx == q.correctIndex -> LocalSuccessColor.current.copy(alpha = 0.18f)
                                oIdx == chosen -> MaterialTheme.colorScheme.errorContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                            }
                            Surface(
                                color = bg,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedAnswers[key] = oIdx }
                            ) {
                                Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                            }
                        }
                        if (chosen != null) {
                            Text(
                                q.explanation.get(explLang),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item { Spacer(Modifier.height(24.dp)) }
        }
    } else {
        // Library listing
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Text(s.readingLibrary, style = MaterialTheme.typography.headlineSmall)
                }
            }
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(RoundedCornerShape(22.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_reading_lantern),
                        contentDescription = "Reading lantern sanctuary",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xB8181412))))
                    )
                    Column(modifier = Modifier.align(Alignment.BottomStart).padding(16.dp)) {
                        Text("Graded Stories & Audio (${filteredPassages.size})", style = MaterialTheme.typography.titleLarge, color = Color(0xFFFFF7ED))
                        Text("Dialogues, news, essays & ${filteredPassages.sumOf { it.questions.size }} checks • Adjustable TTS speed", style = MaterialTheme.typography.bodySmall, color = Color(0xFFEBDCC9))
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(selected = selectedLevel == null, onClick = { selectedLevel = null }, label = { Text(s.allLevels) })
                    JlptLevel.entries.forEach { lvl ->
                        FilterChip(
                            selected = selectedLevel == lvl,
                            onClick = { selectedLevel = if (selectedLevel == lvl) null else lvl },
                            label = { Text(lvl.label) }
                        )
                    }
                }
            }
            items(filteredPassages, key = { it.id }) { passage ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { activePassage = passage }
                        .testTag("reading_card_${passage.id}")
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            JlptBadge(passage.jlptLevel)
                            Text(passage.topic, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.weight(1f))
                            Text("${passage.estimatedMinutes} min", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                        Text(passage.title, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.titleLarge)
                        Text(
                            passage.sentences.firstOrNull()?.japanese ?: "",
                            fontFamily = JapaneseFontFamily,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }

    if (inspectedToken != null) {
        val t = inspectedToken!!
        AlertDialog(
            onDismissRequest = { inspectedToken = null },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(t.surface, fontFamily = JapaneseFontFamily)
                    AudioPlayButton(onClick = { audioPlayer.speak(t.reading.ifBlank { t.surface }) })
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Reading: ${t.reading}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium)
                    Text("EN: ${t.meaningEn}", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                    if (explLang == AppLanguage.AR || t.meaningAr.isNotBlank()) {
                        Text("AR: ${t.meaningAr}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { inspectedToken = null }) {
                    Text("Close")
                }
            }
        )
    }
}
