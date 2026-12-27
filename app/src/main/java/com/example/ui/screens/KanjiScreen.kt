package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.audio.PitchAccentData
import com.example.domain.AppLanguage
import com.example.domain.JlptLevel
import com.example.domain.KanjiEntry
import com.example.domain.KanjiProgress
import com.example.domain.ReviewRating
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JapaneseWordText
import com.example.ui.components.JlptBadge
import com.example.ui.components.StatusPill
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor
import kotlinx.coroutines.launch
import kotlin.math.hypot

private enum class KanjiGradeFilter(val label: String) {
    ALL("All"),
    JOYO("Jōyō"),
    G1("G1"),
    G2("G2"),
    G3("G3"),
    G4("G4"),
    G5("G5"),
    G6("G6"),
    SECONDARY("Secondary"),
    HYOGAI("Hyōgai")
}

private enum class KanjiStatusFilter(val label: String) {
    ALL("All Status"),
    NEW("New"),
    LEARNING("Learning"),
    MASTERED("Mastered")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KanjiScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val srsConfig = remember(profile) { profile.toSrsConfig() }
    val kanjiList by viewModel.kanjiState.collectAsStateWithLifecycle()
    val graph by viewModel.graphState.collectAsStateWithLifecycle()
    val focusedKanjiId by viewModel.focusedKanjiId.collectAsStateWithLifecycle()
    val progressMap by viewModel.kanjiProgress.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()

    var query by remember { mutableStateOf("") }
    var selectedLevel by remember { mutableStateOf<JlptLevel?>(null) }
    var gradeFilter by remember { mutableStateOf(KanjiGradeFilter.ALL) }
    var statusFilter by remember { mutableStateOf(KanjiStatusFilter.ALL) }
    var selectedKanjiId by remember { mutableStateOf<String?>(null) }

    val selectorRowState = rememberLazyListState()

    val joyoTotal = remember(kanjiList) { kanjiList.count { it.isJoyo } }
    val masteredCount = remember(progressMap) { progressMap.values.count { it.status == SrsStatus.MASTERED } }
    val learningCount = remember(progressMap) {
        progressMap.values.count { it.status == SrsStatus.LEARNING || it.status == SrsStatus.REVIEW }
    }

    val filteredKanji = remember(query, selectedLevel, gradeFilter, statusFilter, kanjiList, progressMap) {
        val q = normalizeKanaForKanji(query.trim())
        kanjiList.filter { k ->
            val levelOk = selectedLevel == null || k.jlptLevel == selectedLevel
            if (!levelOk) return@filter false

            val gradeOk = when (gradeFilter) {
                KanjiGradeFilter.ALL -> true
                KanjiGradeFilter.JOYO -> k.isJoyo
                KanjiGradeFilter.G1 -> k.schoolGrade == "1"
                KanjiGradeFilter.G2 -> k.schoolGrade == "2"
                KanjiGradeFilter.G3 -> k.schoolGrade == "3"
                KanjiGradeFilter.G4 -> k.schoolGrade == "4"
                KanjiGradeFilter.G5 -> k.schoolGrade == "5"
                KanjiGradeFilter.G6 -> k.schoolGrade == "6"
                KanjiGradeFilter.SECONDARY -> k.schoolGrade == "S"
                KanjiGradeFilter.HYOGAI -> !k.isJoyo
            }
            if (!gradeOk) return@filter false

            val st = progressMap[k.id]?.status ?: SrsStatus.NEW
            val statusOk = when (statusFilter) {
                KanjiStatusFilter.ALL -> true
                KanjiStatusFilter.NEW -> st == SrsStatus.NEW
                KanjiStatusFilter.LEARNING -> st == SrsStatus.LEARNING || st == SrsStatus.REVIEW
                KanjiStatusFilter.MASTERED -> st == SrsStatus.MASTERED
            }
            if (!statusOk) return@filter false

            if (q.isEmpty()) return@filter true
            k.character == q ||
                k.radical == q ||
                k.onyomi.any { normalizeKanaForKanji(it).contains(q) } ||
                k.kunyomi.any { normalizeKanaForKanji(it.replace(".", "")).contains(q) } ||
                AppLanguage.entries.any { lang -> k.meanings.get(lang).lowercase().contains(q) }
        }
    }

    // Consume deep-link focus requests from Dictionary / Vocab / Reading
    LaunchedEffect(focusedKanjiId, kanjiList) {
        val targetId = focusedKanjiId ?: return@LaunchedEffect
        if (kanjiList.any { it.id == targetId }) {
            query = ""
            selectedLevel = null
            gradeFilter = KanjiGradeFilter.ALL
            statusFilter = KanjiStatusFilter.ALL
            selectedKanjiId = targetId
            val targetIdx = kanjiList.indexOfFirst { it.id == targetId }
            if (targetIdx >= 0) selectorRowState.animateScrollToItem(targetIdx)
        }
        viewModel.clearFocusedKanji()
    }

    val selectedKanji = remember(selectedKanjiId, filteredKanji, kanjiList) {
        filteredKanji.firstOrNull { it.id == selectedKanjiId }
            ?: filteredKanji.firstOrNull()
            ?: kanjiList.firstOrNull()
    } ?: return

    var showGuide by remember { mutableStateOf(true) }
    val userStrokes = remember(selectedKanji.id) { mutableStateListOf<List<Offset>>() }
    var activeStroke by remember(selectedKanji.id) { mutableStateOf<List<Offset>>(emptyList()) }
    var validationFeedback by remember(selectedKanji.id) { mutableStateOf<String?>(null) }
    var canvasWidth by remember { mutableIntStateOf(1) }
    var canvasHeight by remember { mutableIntStateOf(1) }

    val animProgress = remember(selectedKanji.id) { Animatable(1f) }
    val scope = rememberCoroutineScope()

    val currentProgress = progressMap[selectedKanji.id] ?: KanjiProgress(entryId = selectedKanji.id)
    val linkedVocab = remember(selectedKanji.id, graph) { graph.vocabForKanji(selectedKanji, limit = 12) }
    val relatedKanji = remember(selectedKanji.id, graph) { graph.relatedKanjiFor(selectedKanji, limit = 8) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Spacer(Modifier.height(6.dp))

            // Jōyō & Progress Stats Banner
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "Jōyō Kanji: $joyoTotal / 2,136",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "Total ${kanjiList.size} (${kanjiList.size - joyoTotal} Hyōgai) · Mastered $masteredCount · Learning $learningCount",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Search bar
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search kanji, meaning, onyomi, kunyomi, radical") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear kanji search")
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("kanji_search_input")
            )

            // Grade / Jōyō scope filter
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                KanjiGradeFilter.entries.forEach { gf ->
                    FilterChip(
                        selected = gradeFilter == gf,
                        onClick = { gradeFilter = gf },
                        label = { Text(gf.label) },
                        modifier = Modifier.testTag("kanji_grade_${gf.name.lowercase()}")
                    )
                }
            }

            // JLPT level filter
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = selectedLevel == null,
                    onClick = { selectedLevel = null },
                    label = { Text(s.allLevels) }
                )
                JlptLevel.entries.forEach { lvl ->
                    FilterChip(
                        selected = selectedLevel == lvl,
                        onClick = { selectedLevel = if (selectedLevel == lvl) null else lvl },
                        label = { Text(lvl.label) }
                    )
                }
            }

            // Status filter + match count
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier.weight(1f).horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    KanjiStatusFilter.entries.forEach { sf ->
                        FilterChip(
                            selected = statusFilter == sf,
                            onClick = { statusFilter = sf },
                            label = { Text(sf.label) }
                        )
                    }
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    "${filteredKanji.size}/${kanjiList.size}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // High-performance LazyRow Kanji selector strip (handles 2,360+ entries smoothly)
            LazyRow(
                state = selectorRowState,
                modifier = Modifier.fillMaxWidth().testTag("kanji_selector_lazyrow"),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 2.dp)
            ) {
                items(filteredKanji, key = { it.id }) { k ->
                    val isSelected = k.id == selectedKanji.id
                    Surface(
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable { selectedKanjiId = k.id }
                            .testTag("kanji_chip_${k.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(k.character, fontFamily = JapaneseFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(
                                k.meanings.en.substringBefore(";").take(14),
                                style = MaterialTheme.typography.labelSmall,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            // Kanji Profile Card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                selectedKanji.character,
                                fontFamily = JapaneseFontFamily,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(selectedKanji.meanings.get(explLang), style = MaterialTheme.typography.titleMedium)
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    JlptBadge(selectedKanji.jlptLevel)
                                    if (selectedKanji.jlptEstimated) {
                                        Surface(
                                            color = MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                "Est. JLPT",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                    Surface(
                                        color = if (selectedKanji.isJoyo) {
                                            MaterialTheme.colorScheme.tertiaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.surfaceVariant
                                        },
                                        shape = RoundedCornerShape(6.dp)
                                    ) {
                                        val gradeText = when {
                                            !selectedKanji.isJoyo -> "Hyōgai"
                                            selectedKanji.schoolGrade == "S" -> "Jōyō · Secondary"
                                            !selectedKanji.schoolGrade.isNullOrBlank() -> "Jōyō · G${selectedKanji.schoolGrade}"
                                            else -> "Jōyō"
                                        }
                                        Text(
                                            gradeText,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (selectedKanji.isJoyo) {
                                                MaterialTheme.colorScheme.onTertiaryContainer
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            },
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                    StatusPill(currentProgress.status)
                                }
                                val freqText = selectedKanji.frequencyRank?.let { " • Freq #$it" } ?: ""
                                Text(
                                    "${selectedKanji.strokeCount} strokes • Radical ${selectedKanji.radical}$freqText",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        AudioPlayButton(onClick = {
                            audioPlayer.speak(
                                selectedKanji.kunyomi.firstOrNull()?.replace(".", "")
                                    ?: selectedKanji.onyomi.firstOrNull()
                                    ?: selectedKanji.character
                            )
                        })
                    }

                    // Onyomi & Kunyomi panels
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Onyomi (tap to hear)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                if (selectedKanji.onyomi.isEmpty()) {
                                    Text("—", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                selectedKanji.onyomi.forEach { reading ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(reading, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium)
                                        AudioPlayButton(
                                            onClick = { audioPlayer.play(reading, activeKey = "kon_${selectedKanji.id}_$reading") },
                                            contentDescription = "Play onyomi reading $reading"
                                        )
                                    }
                                }
                            }
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Kunyomi (tap to hear)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                if (selectedKanji.kunyomi.isEmpty()) {
                                    Text("—", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                selectedKanji.kunyomi.forEach { reading ->
                                    val spoken = reading.replace(".", "")
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(reading, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium)
                                        AudioPlayButton(
                                            onClick = { audioPlayer.play(spoken, activeKey = "kkun_${selectedKanji.id}_$reading") },
                                            contentDescription = "Play kunyomi reading $reading"
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Reading changes in real vocabulary words
                    val readingExamples = remember(selectedKanji.id) {
                        PitchAccentData.readingExamplesFor(selectedKanji.id, selectedKanji.onyomi, selectedKanji.kunyomi)
                    }
                    if (readingExamples.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Readings in Context", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                readingExamples.forEach { ex ->
                                    val key = "kexword_${selectedKanji.id}_${ex.word}"
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column(Modifier.weight(1f)) {
                                            JapaneseWordText(word = ex.word, reading = ex.reading, fontSize = 16.sp)
                                            Text("${ex.meaning} • ${ex.readingType}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        CompactAudioPair(
                                            audioPlayer = audioPlayer,
                                            text = ex.reading.ifBlank { ex.word },
                                            activeKey = key,
                                            isActive = activeAudioKey == key
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Components & confusions
                    if (selectedKanji.components.isNotEmpty()) {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text("Components:", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.align(Alignment.CenterVertically))
                            selectedKanji.components.forEach { comp ->
                                Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(8.dp)) {
                                    Text(comp, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                            }
                        }
                    }

                    val mnemonicText = selectedKanji.mnemonic.get(explLang)
                    if (mnemonicText.isNotBlank()) {
                        Text("${s.mnemonic}: $mnemonicText", style = MaterialTheme.typography.bodySmall)
                    }
                    if (selectedKanji.commonConfusions.isNotEmpty()) {
                        Text(
                            "Watch out: ${selectedKanji.commonConfusions.joinToString(", ")}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    if (selectedKanji.exampleSentence.japanese.isNotBlank()) {
                        val kSentKey = "ksent_${selectedKanji.id}"
                        Surface(
                            color = if (activeAudioKey == kSentKey) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    JapaneseReadingText(
                                        annotatedText = selectedKanji.exampleSentence.furigana.ifBlank { selectedKanji.exampleSentence.japanese },
                                        romaji = selectedKanji.exampleSentence.romaji,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        selectedKanji.exampleSentence.translations.get(explLang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                CompactAudioPair(
                                    audioPlayer = audioPlayer,
                                    text = selectedKanji.exampleSentence.japanese,
                                    activeKey = kSentKey,
                                    isActive = activeAudioKey == kSentKey,
                                    showRepeat = true
                                )
                            }
                        }
                    }

                    // Bidirectional Graph: Related Kanji
                    if (relatedKanji.isNotEmpty()) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Related Kanji", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                relatedKanji.forEach { rk ->
                                    FilterChip(
                                        selected = false,
                                        onClick = {
                                            selectedKanjiId = rk.id
                                            val idx = filteredKanji.indexOfFirst { it.id == rk.id }
                                            if (idx >= 0) {
                                                scope.launch { selectorRowState.animateScrollToItem(idx) }
                                            } else {
                                                query = ""
                                                selectedLevel = null
                                                gradeFilter = KanjiGradeFilter.ALL
                                                statusFilter = KanjiStatusFilter.ALL
                                            }
                                        },
                                        label = {
                                            Text(
                                                "${rk.character} ${rk.meanings.en.substringBefore(";").take(10)}",
                                                fontFamily = JapaneseFontFamily
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bidirectional Graph: Linked Vocabulary from 10,530+ catalog
            if (linkedVocab.isNotEmpty()) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth().testTag("kanji_linked_vocab_card")
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            "Vocabulary Using ${selectedKanji.character} (${linkedVocab.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        linkedVocab.forEach { v ->
                            val key = "klv_${selectedKanji.id}_${v.id}"
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column(Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            JlptBadge(v.jlptLevel)
                                            JapaneseWordText(word = v.word, reading = v.reading, fontSize = 16.sp)
                                        }
                                        Text(
                                            v.meanings.get(explLang),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2
                                        )
                                    }
                                    CompactAudioPair(
                                        audioPlayer = audioPlayer,
                                        text = v.reading.ifBlank { v.word },
                                        activeKey = key,
                                        isActive = activeAudioKey == key
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Interactive Animated Stroke-Order & Finger-Tracing Pad
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column {
                            Text("${s.strokeOrder} & ${s.practiceTrace}", style = MaterialTheme.typography.titleMedium)
                            if (!selectedKanji.hasHandTracedStrokes) {
                                Text(
                                    "Schematic stroke-count guide (${selectedKanji.strokeCount} strokes)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Text("Practiced: ${currentProgress.practicedCount}×", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    }

                    val guideStrokeColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.25f)
                    val animStrokeColor = LocalInfoColor.current
                    val userStrokeColor = MaterialTheme.colorScheme.primary
                    val gridColor = MaterialTheme.colorScheme.outlineVariant

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 320.dp)
                            .aspectRatio(1f)
                            .align(Alignment.CenterHorizontally)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                            .border(2.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(20.dp))
                            .pointerInput(selectedKanji.id) {
                                detectDragGestures(
                                    onDragStart = { offset ->
                                        canvasWidth = size.width.coerceAtLeast(1)
                                        canvasHeight = size.height.coerceAtLeast(1)
                                        activeStroke = listOf(offset)
                                    },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        activeStroke = activeStroke + change.position
                                    },
                                    onDragEnd = {
                                        if (activeStroke.size >= 2) {
                                            userStrokes.add(activeStroke)
                                            validationFeedback = validateStrokes(selectedKanji, userStrokes, canvasWidth.toFloat(), canvasHeight.toFloat())
                                        }
                                        activeStroke = emptyList()
                                    }
                                )
                            }
                            .testTag("kanji_trace_canvas")
                    ) {
                        if (showGuide) {
                            Text(
                                text = selectedKanji.character,
                                fontFamily = JapaneseFontFamily,
                                fontSize = 210.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }

                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                            drawLine(gridColor, Offset(size.width / 2f, 0f), Offset(size.width / 2f, size.height), strokeWidth = 2f, pathEffect = dash)
                            drawLine(gridColor, Offset(0f, size.height / 2f), Offset(size.width, size.height / 2f), strokeWidth = 2f, pathEffect = dash)

                            val totalStrokes = selectedKanji.strokes.size.coerceAtLeast(1)
                            val scaledProgress = animProgress.value * totalStrokes
                            selectedKanji.strokes.forEachIndexed { idx, stroke ->
                                if (stroke.points.size >= 2) {
                                    if (showGuide) {
                                        val gp = Path().apply {
                                            moveTo(stroke.points.first().x * size.width, stroke.points.first().y * size.height)
                                            stroke.points.drop(1).forEach { pt -> lineTo(pt.x * size.width, pt.y * size.height) }
                                        }
                                        drawPath(gp, guideStrokeColor, style = Stroke(width = 14f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                                    }
                                    val strokeFrac = (scaledProgress - idx).coerceIn(0f, 1f)
                                    if (strokeFrac > 0f && animProgress.value < 1f) {
                                        val ap = Path().apply {
                                            moveTo(stroke.points.first().x * size.width, stroke.points.first().y * size.height)
                                            val segs = stroke.points.size - 1
                                            val segProgress = strokeFrac * segs
                                            for (i in 0 until segs) {
                                                val p0 = stroke.points[i]
                                                val p1 = stroke.points[i + 1]
                                                val t = (segProgress - i).coerceIn(0f, 1f)
                                                if (t > 0f) {
                                                    val x = (p0.x + (p1.x - p0.x) * t) * size.width
                                                    val y = (p0.y + (p1.y - p0.y) * t) * size.height
                                                    lineTo(x, y)
                                                }
                                            }
                                        }
                                        drawPath(ap, animStrokeColor, style = Stroke(width = 16f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                                    }
                                }
                            }

                            (userStrokes + listOfNotNull(activeStroke.takeIf { it.size >= 2 })).forEach { pts ->
                                val p = Path().apply {
                                    moveTo(pts.first().x, pts.first().y)
                                    pts.drop(1).forEach { lineTo(it.x, it.y) }
                                }
                                drawPath(p, userStrokeColor, style = Stroke(width = 18f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                            }
                        }
                    }

                    validationFeedback?.let { fb ->
                        Surface(
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(fb, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(10.dp), fontWeight = FontWeight.Medium)
                        }
                    }

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                scope.launch {
                                    animProgress.snapTo(0f)
                                    animProgress.animateTo(1f, animationSpec = tween(durationMillis = selectedKanji.strokes.size.coerceAtLeast(1) * 550))
                                }
                            },
                            modifier = Modifier.testTag("kanji_animate_button")
                        ) {
                            Icon(Icons.Default.PlayArrow, null)
                            Spacer(Modifier.width(4.dp))
                            Text(s.animate)
                        }
                        OutlinedButton(onClick = { showGuide = !showGuide }) {
                            Icon(Icons.Default.Visibility, null)
                            Spacer(Modifier.width(4.dp))
                            Text(s.toggleGuide)
                        }
                        OutlinedButton(onClick = { if (userStrokes.isNotEmpty()) userStrokes.removeAt(userStrokes.lastIndex) }) {
                            Icon(Icons.AutoMirrored.Filled.Undo, null)
                            Spacer(Modifier.width(4.dp))
                            Text(s.undo)
                        }
                        OutlinedButton(onClick = { userStrokes.clear(); validationFeedback = null }) {
                            Icon(Icons.Default.DeleteSweep, null)
                            Spacer(Modifier.width(4.dp))
                            Text(s.clear)
                        }
                    }

                    Button(
                        onClick = {
                            viewModel.recordKanjiPractice(selectedKanji.id)
                            validationFeedback = "Practice saved! Keep building muscle memory."
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp).testTag("kanji_save_practice")
                    ) { Text("Complete Tracing Practice") }
                }
            }

            // Separate Kanji SRS Controls
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    Triple(ReviewRating.AGAIN, s.again, Color(0xFFD32F2F)),
                    Triple(ReviewRating.HARD, s.hard, Color(0xFFE65100)),
                    Triple(ReviewRating.GOOD, s.good, LocalSuccessColor.current),
                    Triple(ReviewRating.EASY, s.easy, LocalInfoColor.current)
                ).forEach { (rating, label, col) ->
                    Button(
                        onClick = { viewModel.reviewKanji(selectedKanji.id, rating) },
                        colors = ButtonDefaults.buttonColors(containerColor = col, contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f).height(52.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            Text(
                                SrsEngine.formatKanjiIntervalPreview(currentProgress, rating, config = srsConfig),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}

private fun normalizeKanaForKanji(text: String): String = buildString(text.length) {
    text.forEach { ch ->
        if (ch in '\u30A1'..'\u30F6') append((ch.code - 0x60).toChar())
        else append(ch.lowercaseChar())
    }
}

private fun validateStrokes(
    kanji: KanjiEntry,
    drawn: List<List<Offset>>,
    width: Float,
    height: Float
): String {
    val idx = drawn.lastIndex
    if (idx < 0 || idx >= kanji.strokes.size) {
        return "Extra stroke drawn (${drawn.size}/${kanji.strokes.size} template strokes)."
    }
    val ref = kanji.strokes[idx].points
    val user = drawn[idx]
    val startRefX = ref.first().x * width
    val startRefY = ref.first().y * height
    val endRefX = ref.last().x * width
    val endRefY = ref.last().y * height

    val startDist = hypot(user.first().x - startRefX, user.first().y - startRefY) / width
    val endDist = hypot(user.last().x - endRefX, user.last().y - endRefY) / width
    val score = ((1f - ((startDist + endDist) * 0.9f)).coerceIn(0f, 1f) * 100).toInt()
    val verdict = when {
        score >= 75 -> "Great stroke!"
        score >= 45 -> "Close — watch the start & end position."
        else -> "Try following the guide direction."
    }
    return "Stroke ${idx + 1}/${kanji.strokes.size}: $score% accuracy • $verdict"
}
