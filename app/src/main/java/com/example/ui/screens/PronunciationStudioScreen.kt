package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.CharMatchStatus
import com.example.audio.JapaneseAudioPlayer
import com.example.audio.JapaneseSpeechRecognizer
import com.example.audio.PitchAccentData
import com.example.audio.PitchPatternType
import com.example.audio.SpeechComparisonResult
import com.example.audio.SpeechUiState
import com.example.audio.VoicePreference
import com.example.domain.JlptLevel
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioControlBar
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JapaneseWordText
import com.example.ui.components.JlptBadge
import com.example.ui.components.PitchAccentChart
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PronunciationStudioScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()

    val speechRecognizer = remember { JapaneseSpeechRecognizer(context.applicationContext) }
    DisposableEffect(Unit) {
        onDispose {
            speechRecognizer.release()
            audioPlayer.stop()
        }
    }

    val speechState by speechRecognizer.state.collectAsStateWithLifecycle()
    val ttsAvailable by audioPlayer.isAvailable.collectAsStateWithLifecycle()
    val ttsStatus by audioPlayer.statusMessage.collectAsStateWithLifecycle()
    val activeKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()
    val voicePref by audioPlayer.voicePreference.collectAsStateWithLifecycle()
    val voiceCatalog by audioPlayer.voiceCatalog.collectAsStateWithLifecycle()
    val speechRate by audioPlayer.speechRate.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(0) }
    var levelFilter by remember { mutableStateOf<JlptLevel?>(profile.jlptLevel) }
    var pendingSpeechTarget by remember { mutableStateOf<Pair<String, String>?>(null) }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            pendingSpeechTarget?.let { (jp, kana) ->
                speechRecognizer.startListening(jp, kana)
            }
        } else {
            viewModel.showToast("Microphone permission is required for Japanese speech recognition.")
        }
        pendingSpeechTarget = null
    }

    fun requestSpeak(expectedJapanese: String, expectedKana: String) {
        audioPlayer.stop()
        val granted = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        if (granted) {
            speechRecognizer.startListening(expectedJapanese, expectedKana)
        } else {
            pendingSpeechTarget = expectedJapanese to expectedKana
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val vocabList by viewModel.vocabState.collectAsStateWithLifecycle()
    val vocabPool = remember(vocabList, levelFilter) {
        vocabList.filter { levelFilter == null || it.jlptLevel == levelFilter }
            .ifEmpty { vocabList }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header + compact voice/speed strip
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(s.navPronunciation, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(
                        "Voice: ${voicePref.label} • ${"%.2f".format(speechRate)}× speed • ${voiceCatalog.totalJapaneseVoices} JP voice(s)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (!ttsAvailable && ttsStatus != null) {
                Surface(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 4.dp)
                ) {
                    Text(
                        ttsStatus ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }

            // Voice preference + speed quick chips
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 4.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                VoicePreference.entries.forEach { pref ->
                    val available = when (pref) {
                        VoicePreference.AUTO -> true
                        VoicePreference.FEMALE -> voiceCatalog.hasFemaleVoice
                        VoicePreference.MALE -> voiceCatalog.hasMaleVoice
                    }
                    FilterChip(
                        selected = voicePref == pref,
                        onClick = {
                            audioPlayer.setVoicePreference(pref)
                            if (!available) {
                                viewModel.showToast("No separate ${pref.label.lowercase()} Japanese voice detected on device; using default Japanese voice.")
                            }
                        },
                        label = { Text(pref.label) },
                        modifier = Modifier.testTag("studio_voice_${pref.name.lowercase()}")
                    )
                }
                Spacer(Modifier.width(6.dp))
                listOf(0.6f, 0.8f, 1.0f, 1.25f).forEach { r ->
                    FilterChip(
                        selected = kotlin.math.abs(speechRate - r) < 0.05f,
                        onClick = { audioPlayer.setRate(r) },
                        label = { Text("${r}×") }
                    )
                }
            }
        }

        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Listen & Repeat") }, modifier = Modifier.testTag("pron_tab_repeat"))
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Shadowing") }, modifier = Modifier.testTag("pron_tab_shadow"))
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Pitch Accent") }, modifier = Modifier.testTag("pron_tab_pitch"))
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("Audio Quiz") }, modifier = Modifier.testTag("pron_tab_quiz"))
        }

        when (selectedTab) {
            // ==================== TAB 0: LISTEN, REPEAT & SPEECH RECOGNITION ====================
            0 -> {
                var idx by remember(vocabPool) { mutableIntStateOf(0) }
                var sentenceMode by remember { mutableStateOf(false) }
                val entry = vocabPool[idx.coerceIn(0, vocabPool.lastIndex)]
                val targetText = if (sentenceMode) entry.example.japanese else entry.word
                val targetKana = if (sentenceMode) entry.example.japanese else entry.reading
                val pitchInfo = remember(entry.id) { PitchAccentData.forVocab(entry.id) }
                val playKey = if (sentenceMode) "repeat_sent_${entry.id}" else "repeat_word_${entry.id}"

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            FilterChip(selected = levelFilter == null, onClick = { levelFilter = null }, label = { Text(s.allLevels) })
                            JlptLevel.entries.forEach { lvl ->
                                FilterChip(
                                    selected = levelFilter == lvl,
                                    onClick = { levelFilter = if (levelFilter == lvl) null else lvl },
                                    label = { Text(lvl.label) }
                                )
                            }
                        }
                    }

                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                            FilterChip(
                                selected = !sentenceMode,
                                onClick = { sentenceMode = false; speechRecognizer.reset() },
                                label = { Text("Word Practice") }
                            )
                            FilterChip(
                                selected = sentenceMode,
                                onClick = { sentenceMode = true; speechRecognizer.reset() },
                                label = { Text("Sentence Repetition") }
                            )
                        }
                    }

                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    JlptBadge(entry.jlptLevel)
                                    Text("${idx + 1} / ${vocabPool.size}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }

                                if (sentenceMode) {
                                    JapaneseReadingText(
                                        annotatedText = entry.example.furigana,
                                        romaji = entry.example.romaji,
                                        fontSize = 20.sp,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    )
                                    Text(entry.example.translations.get(explLang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                                } else {
                                    JapaneseReadingText(
                                        annotatedText = entry.furigana,
                                        romaji = entry.romaji,
                                        fontSize = 36.sp,
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    )
                                    Text(entry.meanings.get(explLang), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                                    if (pitchInfo != null) {
                                        PitchAccentChart(pitchInfo)
                                    }
                                }

                                AudioControlBar(
                                    audioPlayer = audioPlayer,
                                    text = targetText,
                                    activeKey = playKey,
                                    isActive = activeKey == playKey
                                )

                                // Record & Compare button
                                val isListening = speechState is SpeechUiState.Listening || speechState is SpeechUiState.Partial
                                Button(
                                    onClick = {
                                        if (isListening) speechRecognizer.stopListening()
                                        else requestSpeak(targetText, targetKana)
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = if (isListening) Color(0xFFD32F2F) else MaterialTheme.colorScheme.primary
                                    ),
                                    shape = RoundedCornerShape(18.dp),
                                    modifier = Modifier.fillMaxWidth().height(54.dp).testTag("record_pronunciation_button")
                                ) {
                                    Icon(
                                        if (isListening) Icons.Default.Stop else Icons.Default.Mic,
                                        contentDescription = null
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Text(if (isListening) "Stop Listening…" else "Record & Check Speech")
                                }

                                // Live Recognition Feedback
                                when (val st = speechState) {
                                    is SpeechUiState.Listening -> {
                                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Icon(Icons.Default.GraphicEq, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                            Text("Listening in Japanese (ja-JP)…", style = MaterialTheme.typography.bodyMedium)
                                        }
                                    }
                                    is SpeechUiState.Partial -> {
                                        Text("Heard: ${st.text}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                                    }
                                    is SpeechUiState.Result -> {
                                        SpeechFeedbackCard(st.comparison, st.alternatives)
                                    }
                                    is SpeechUiState.Error -> {
                                        Surface(color = MaterialTheme.colorScheme.errorContainer, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                            Text(st.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onErrorContainer, modifier = Modifier.padding(10.dp))
                                        }
                                    }
                                    is SpeechUiState.Unavailable -> {
                                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                            Text(st.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(10.dp))
                                        }
                                    }
                                    SpeechUiState.Idle -> Unit
                                }

                                // Prev / Next navigation
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    OutlinedButton(
                                        onClick = {
                                            idx = (idx - 1 + vocabPool.size) % vocabPool.size
                                            speechRecognizer.reset()
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) { Text("Previous") }
                                    Button(
                                        onClick = {
                                            idx = (idx + 1) % vocabPool.size
                                            speechRecognizer.reset()
                                        },
                                        modifier = Modifier.weight(1f)
                                    ) { Text("Next") }
                                }
                            }
                        }
                    }

                    // Transparency disclaimer (Requirement E)
                    item {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                Text(
                                    "Honesty Note: Speech checks compare Android SpeechRecognizer text output against expected Japanese. This is recognition-match feedback, not professional phonetic or pitch-accent scoring.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    item { Spacer(Modifier.height(20.dp)) }
                }
            }

            // ==================== TAB 1: SHADOWING PRACTICE ====================
            1 -> {
                var activeReadingIdx by remember { mutableIntStateOf(0) }
                var autoShadowing by remember { mutableStateOf(false) }
                var shadowSentenceIdx by remember { mutableIntStateOf(0) }
                val passage = viewModel.readings[activeReadingIdx.coerceIn(0, viewModel.readings.lastIndex)]

                LaunchedEffect(autoShadowing, shadowSentenceIdx, passage.id) {
                    if (autoShadowing) {
                        val sent = passage.sentences[shadowSentenceIdx.coerceIn(0, passage.sentences.lastIndex)]
                        audioPlayer.play(sent.japanese, slow = false, repeat = 1, activeKey = "shadow_${passage.id}_$shadowSentenceIdx")
                        // Wait proportional to sentence length (pause for learner to shadow aloud)
                        val pauseMs = (sent.japanese.length * 260L).coerceIn(2800L, 6500L)
                        delay(pauseMs)
                        if (autoShadowing) {
                            if (shadowSentenceIdx < passage.sentences.lastIndex) shadowSentenceIdx++
                            else autoShadowing = false
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Shadowing Mode", style = MaterialTheme.typography.titleMedium)
                                Text(
                                    "Listen to each sentence and echo it immediately during the natural pause. The active sentence highlights automatically.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    viewModel.readings.forEachIndexed { i, p ->
                                        FilterChip(
                                            selected = activeReadingIdx == i,
                                            onClick = { activeReadingIdx = i; shadowSentenceIdx = 0; autoShadowing = false; audioPlayer.stop() },
                                            label = { Text("${p.jlptLevel.label}: ${p.title.take(10)}") }
                                        )
                                    }
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                                    Button(
                                        onClick = {
                                            if (autoShadowing) {
                                                autoShadowing = false
                                                audioPlayer.stop()
                                            } else {
                                                autoShadowing = true
                                            }
                                        },
                                        modifier = Modifier.weight(1f).testTag("shadow_auto_toggle")
                                    ) {
                                        Icon(if (autoShadowing) Icons.Default.Stop else Icons.Default.RecordVoiceOver, null, Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text(if (autoShadowing) "Stop Shadowing" else "Start Auto-Shadow")
                                    }
                                    OutlinedButton(onClick = {
                                        val sent = passage.sentences[shadowSentenceIdx.coerceIn(0, passage.sentences.lastIndex)]
                                        audioPlayer.speakSlow(sent.japanese, activeKey = "shadow_${passage.id}_$shadowSentenceIdx")
                                    }) {
                                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Slow")
                                    }
                                }
                            }
                        }
                    }

                    items(passage.sentences.size) { i ->
                        val sent = passage.sentences[i]
                        val key = "shadow_${passage.id}_$i"
                        val isActive = activeKey == key || (autoShadowing && i == shadowSentenceIdx)
                        val cardBg by animateColorAsState(
                            if (isActive) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                            label = "shadowHighlight"
                        )
                        Surface(
                            color = cardBg,
                            shape = RoundedCornerShape(16.dp),
                            border = if (isActive) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    shadowSentenceIdx = i
                                    audioPlayer.play(sent.japanese, slow = false, repeat = 1, activeKey = key)
                                }
                        ) {
                            Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    JapaneseReadingText(sent.furigana, fontSize = 16.sp)
                                    Text(sent.translation.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                CompactAudioPair(audioPlayer = audioPlayer, text = sent.japanese, activeKey = key, isActive = activeKey == key, showRepeat = true)
                            }
                        }
                    }
                    item { Spacer(Modifier.height(20.dp)) }
                }
            }

            // ==================== TAB 2: PITCH ACCENT LAB ====================
            2 -> {
                var patternFilter by remember { mutableStateOf<PitchPatternType?>(null) }
                val accentedItems = remember(vocabList, patternFilter) {
                    vocabList.mapNotNull { entry ->
                        val info = PitchAccentData.forVocab(entry.id) ?: return@mapNotNull null
                        if (patternFilter == null || info.patternType == patternFilter) entry to info else null
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            FilterChip(selected = patternFilter == null, onClick = { patternFilter = null }, label = { Text("All (${accentedItems.size})") })
                            PitchPatternType.entries.forEach { pt ->
                                FilterChip(
                                    selected = patternFilter == pt,
                                    onClick = { patternFilter = if (patternFilter == pt) null else pt },
                                    label = { Text("${pt.label} (${pt.jpLabel})") }
                                )
                            }
                        }
                    }

                    patternFilter?.let { pt ->
                        item {
                            Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f), shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                                Text("${pt.label} (${pt.jpLabel}): ${pt.description}", style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp))
                            }
                        }
                    }

                    items(accentedItems, key = { it.first.id }) { (entry, pitch) ->
                        val key = "pitch_${entry.id}"
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                            JapaneseWordText(
                                                word = entry.word,
                                                reading = entry.reading,
                                                romaji = entry.romaji,
                                                annotated = entry.furigana,
                                                fontSize = 20.sp
                                            )
                                            JlptBadge(entry.jlptLevel)
                                        }
                                        Text(entry.meanings.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    CompactAudioPair(audioPlayer = audioPlayer, text = entry.reading, activeKey = key, isActive = activeKey == key, showRepeat = true)
                                }
                                PitchAccentChart(pitch)
                            }
                        }
                    }
                    item { Spacer(Modifier.height(20.dp)) }
                }
            }

            // ==================== TAB 3: AUDIO-BASED VOCABULARY QUIZ ====================
            3 -> {
                var qIdx by remember(vocabPool) { mutableIntStateOf(0) }
                var picked by remember(qIdx, vocabPool) { mutableStateOf<Int?>(null) }
                var correctCount by remember { mutableIntStateOf(0) }
                var answeredCount by remember { mutableIntStateOf(0) }

                val current = vocabPool[qIdx.coerceIn(0, vocabPool.lastIndex)]
                val options = remember(current.id, explLang) {
                    val distractors = vocabList.filter { it.id != current.id }.shuffled().take(3)
                    (distractors + current).shuffled()
                }
                val pitchInfo = remember(current.id) { PitchAccentData.forVocab(current.id) }

                LaunchedEffect(current.id) {
                    audioPlayer.play(current.word, slow = false, repeat = 1, activeKey = "aquiz_${current.id}")
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                Modifier.padding(22.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("Listening Quiz", style = MaterialTheme.typography.titleMedium)
                                    Text("Score: $correctCount / $answeredCount", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                }
                                LinearProgressIndicator(
                                    progress = { if (answeredCount == 0) 0f else correctCount.toFloat() / answeredCount },
                                    modifier = Modifier.fillMaxWidth()
                                )

                                Box(
                                    modifier = Modifier
                                        .size(84.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primaryContainer)
                                        .clickable { audioPlayer.play(current.word, slow = false, repeat = 1, activeKey = "aquiz_${current.id}") },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.Hearing, contentDescription = "Replay Japanese audio", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(40.dp))
                                }
                                if (picked == null) {
                                    Text(
                                        text = "Listen carefully and pick the matching meaning",
                                        style = MaterialTheme.typography.titleMedium,
                                        textAlign = TextAlign.Center
                                    )
                                } else {
                                    JapaneseWordText(
                                        word = current.word,
                                        reading = current.reading,
                                        romaji = current.romaji,
                                        annotated = current.furigana,
                                        fontSize = 20.sp
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = { audioPlayer.play(current.word, slow = false, repeat = 1, activeKey = "aquiz_${current.id}") }) {
                                        Icon(Icons.Rounded.VolumeUp, null, Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Play")
                                    }
                                    OutlinedButton(onClick = { audioPlayer.speakSlow(current.word, activeKey = "aquiz_${current.id}") }) {
                                        Icon(Icons.Rounded.SlowMotionVideo, null, Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("Slow")
                                    }
                                    OutlinedButton(onClick = { audioPlayer.play(current.word, slow = false, repeat = 2, activeKey = "aquiz_${current.id}") }) {
                                        Icon(Icons.Rounded.Repeat, null, Modifier.size(18.dp))
                                        Spacer(Modifier.width(4.dp))
                                        Text("2×")
                                    }
                                }
                                AnimatedVisibility(visible = picked != null && pitchInfo != null) {
                                    pitchInfo?.let { PitchAccentChart(it) }
                                }
                            }
                        }
                    }

                    items(options.size) { oIdx ->
                        val opt = options[oIdx]
                        val isCorrect = opt.id == current.id
                        val isChosen = picked == oIdx
                        val bg = when {
                            picked == null -> MaterialTheme.colorScheme.surface
                            isCorrect -> LocalSuccessColor.current.copy(alpha = 0.2f)
                            isChosen -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        Surface(
                            color = bg,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = picked == null) {
                                    picked = oIdx
                                    answeredCount++
                                    if (isCorrect) correctCount++
                                }
                        ) {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(opt.meanings.get(explLang), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                                if (picked != null && isCorrect) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = "Correct", tint = LocalSuccessColor.current)
                                }
                            }
                        }
                    }

                    if (picked != null) {
                        item {
                            Button(
                                onClick = { qIdx = (qIdx + 1) % vocabPool.size },
                                modifier = Modifier.fillMaxWidth().height(50.dp)
                            ) { Text("Next Audio Word") }
                        }
                    }
                    item { Spacer(Modifier.height(20.dp)) }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpeechFeedbackCard(
    comparison: SpeechComparisonResult,
    alternatives: List<String>
) {
    val badgeColor = when {
        comparison.matchPercent >= 85 -> LocalSuccessColor.current
        comparison.matchPercent >= 60 -> LocalInfoColor.current
        else -> MaterialTheme.colorScheme.error
    }

    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Recognition Match", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("${comparison.matchPercent}%", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = badgeColor)
            }
            Text("Recognized: ${comparison.recognizedText}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium)
            if (comparison.tokens.isNotEmpty()) {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    comparison.tokens.forEach { tok ->
                        val (bg, fg) = when (tok.status) {
                            CharMatchStatus.MATCH -> LocalSuccessColor.current.copy(alpha = 0.18f) to LocalSuccessColor.current
                            CharMatchStatus.MISMATCH -> MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.error
                            CharMatchStatus.MISSING -> Color(0xFFB45309).copy(alpha = 0.18f) to Color(0xFFB45309)
                            CharMatchStatus.EXTRA -> MaterialTheme.colorScheme.surface to MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(bg)
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(tok.text, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium, color = fg, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
            if (comparison.mismatchedChars.isNotEmpty()) {
                Text(
                    "Check carefully: ${comparison.mismatchedChars.joinToString(", ")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
            Text(comparison.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (alternatives.size > 1) {
                Text("Other matches: ${alternatives.drop(1).joinToString(" / ")}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
