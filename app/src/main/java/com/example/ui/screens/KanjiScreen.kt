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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.domain.JlptLevel
import com.example.domain.KanjiEntry
import com.example.domain.KanjiProgress
import com.example.domain.ReviewRating
import com.example.domain.SrsEngine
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun KanjiScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val progressMap by viewModel.kanjiProgress.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()

    var selectedLevel by remember { mutableStateOf<JlptLevel?>(null) }
    val filteredKanji = remember(selectedLevel) {
        viewModel.kanji.filter { selectedLevel == null || it.jlptLevel == selectedLevel }
    }
    var selectedKanji by remember(filteredKanji) { mutableStateOf(filteredKanji.firstOrNull() ?: viewModel.kanji.first()) }
    var showGuide by remember { mutableStateOf(true) }
    val userStrokes = remember(selectedKanji.id) { mutableStateListOf<List<Offset>>() }
    var activeStroke by remember(selectedKanji.id) { mutableStateOf<List<Offset>>(emptyList()) }
    var validationFeedback by remember(selectedKanji.id) { mutableStateOf<String?>(null) }
    var canvasWidth by remember { mutableIntStateOf(1) }
    var canvasHeight by remember { mutableIntStateOf(1) }

    val animProgress = remember(selectedKanji.id) { Animatable(1f) }
    val scope = rememberCoroutineScope()

    val currentProgress = progressMap[selectedKanji.id] ?: KanjiProgress(entryId = selectedKanji.id)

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

            // Level filter
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(selected = selectedLevel == null, onClick = { selectedLevel = null }, label = { Text(s.allLevels) })
                JlptLevel.entries.filter { it != JlptLevel.BEYOND_N1 }.forEach { lvl ->
                    FilterChip(
                        selected = selectedLevel == lvl,
                        onClick = { selectedLevel = if (selectedLevel == lvl) null else lvl },
                        label = { Text(lvl.label) }
                    )
                }
            }

            // Kanji selector strip
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filteredKanji.forEach { k ->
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
                            .clickable { selectedKanji = k }
                            .testTag("kanji_chip_${k.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(k.character, fontFamily = JapaneseFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(k.meanings.en.substringBefore(";"), style = MaterialTheme.typography.labelSmall, maxLines = 1)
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
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(selectedKanji.character, fontFamily = JapaneseFontFamily, fontSize = 48.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(selectedKanji.meanings.get(explLang), style = MaterialTheme.typography.titleMedium)
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    JlptBadge(selectedKanji.jlptLevel)
                                    StatusPill(currentProgress.status)
                                }
                                Text(
                                    "${selectedKanji.strokeCount} strokes • Radical ${selectedKanji.radical}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        AudioPlayButton(onClick = {
                            audioPlayer.speak(selectedKanji.kunyomi.firstOrNull()?.replace(".", "") ?: selectedKanji.onyomi.firstOrNull() ?: selectedKanji.character)
                        })
                    }

                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(12.dp), modifier = Modifier.weight(1f)) {
                            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Onyomi (tap to hear)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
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
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(12.dp), modifier = Modifier.weight(1f)) {
                            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Kunyomi (tap to hear)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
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
                                        JapaneseWordText(
                                            word = ex.word,
                                            reading = ex.reading,
                                            fontSize = 16.sp
                                        )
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

                    Text("${s.mnemonic}: ${selectedKanji.mnemonic.get(explLang)}", style = MaterialTheme.typography.bodySmall)
                    Text("Components: ${selectedKanji.components.joinToString(" + ")}  •  Watch out: ${selectedKanji.commonConfusions.joinToString(", ")}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    val kSentKey = "ksent_${selectedKanji.id}"
                    Surface(
                        color = if (activeAudioKey == kSentKey) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                JapaneseReadingText(
                                    annotatedText = selectedKanji.exampleSentence.furigana,
                                    romaji = selectedKanji.exampleSentence.romaji,
                                    fontSize = 16.sp
                                )
                                Text(selectedKanji.exampleSentence.translations.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
            }

            // Interactive Animated Stroke-Order & Finger-Tracing Pad
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${s.strokeOrder} & ${s.practiceTrace}", style = MaterialTheme.typography.titleMedium)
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
                        // Subtle ghost character for reference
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
                            // Crosshair grid
                            val dash = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
                            drawLine(gridColor, Offset(size.width / 2f, 0f), Offset(size.width / 2f, size.height), strokeWidth = 2f, pathEffect = dash)
                            drawLine(gridColor, Offset(0f, size.height / 2f), Offset(size.width, size.height / 2f), strokeWidth = 2f, pathEffect = dash)

                            // Animated stroke-order guide paths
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

                            // User's drawn ink strokes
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
                                    animProgress.animateTo(1f, animationSpec = tween(durationMillis = selectedKanji.strokes.size * 550))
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
                                SrsEngine.formatKanjiIntervalPreview(currentProgress, rating),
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
