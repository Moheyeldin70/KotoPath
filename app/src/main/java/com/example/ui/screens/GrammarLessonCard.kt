package com.example.ui.screens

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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.CallSplit
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.JapaneseAudioPlayer
import com.example.domain.AppLanguage
import com.example.domain.GrammarClassification
import com.example.domain.GrammarCurriculumAudit
import com.example.domain.GrammarLesson
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GrammarLessonCard(
    lesson: GrammarLesson,
    allLessons: List<GrammarLesson>,
    lessonsById: Map<String, GrammarLesson>,
    progress: GrammarProgress?,
    expanded: Boolean,
    onToggleExpanded: () -> Unit,
    audioPlayer: JapaneseAudioPlayer,
    activeAudioKey: String?,
    onSetStatus: (GrammarStatus) -> Unit,
    onToggleKnown: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSaveNote: (String) -> Unit,
    onJumpToLesson: (String) -> Unit
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val isArabic = LocalAppLanguage.current == AppLanguage.AR

    val effectiveStatus = remember(progress) {
        if (progress == null) GrammarStatus.NOT_STARTED
        else GrammarCurriculumAudit.effectiveStatus(lesson.id, mapOf(lesson.id to progress))
    }
    val isKnown = effectiveStatus.isKnown || progress?.known == true || progress?.completed == true
    val favorite = progress?.favorite == true
    val savedNote = progress?.note ?: ""

    var selectedAnswer by remember(lesson.id) { mutableStateOf<Int?>(null) }
    var noteDraft by remember(savedNote) { mutableStateOf(savedNote) }

    val prereqLessons = remember(lesson.prerequisites, lessonsById) {
        lesson.prerequisites.mapNotNull { lessonsById[it] }
    }
    val unlockLessons = remember(lesson.id, allLessons) {
        GrammarCurriculumAudit.dependentsOf(lesson.id, allLessons)
    }
    val relatedLessons = remember(lesson.relatedIds, lessonsById) {
        lesson.relatedIds.mapNotNull { lessonsById[it] }
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("grammar_card_${lesson.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onToggleExpanded() },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        JlptBadge(lesson.jlptLevel)
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                "#${lesson.orderIndex}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = if (lesson.classification == GrammarClassification.PEDAGOGICAL) {
                                LocalInfoColor.current.copy(alpha = 0.14f)
                            } else {
                                LocalSuccessColor.current.copy(alpha = 0.12f)
                            },
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                if (isArabic) lesson.classification.labelAr else lesson.classification.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (lesson.classification == GrammarClassification.PEDAGOGICAL) {
                                    LocalInfoColor.current
                                } else {
                                    LocalSuccessColor.current
                                },
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                lesson.topic,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = lesson.name,
                        fontFamily = JapaneseFontFamily,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = lesson.meaning.get(explLang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        if (favorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = s.favorites,
                        tint = if (favorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onToggleKnown,
                    modifier = Modifier.testTag("grammar_known_toggle_${lesson.id}")
                ) {
                    Icon(
                        if (isKnown) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = if (isKnown) "Mark as unknown" else "Mark as known",
                        tint = if (isKnown) LocalSuccessColor.current else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Structure pill + current status indicator
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = lesson.structure,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                    )
                }
                Surface(
                    color = if (effectiveStatus == GrammarStatus.MASTERED) {
                        LocalSuccessColor.current.copy(alpha = 0.16f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant
                    },
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = if (isArabic) effectiveStatus.labelAr else effectiveStatus.labelEn,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (effectiveStatus == GrammarStatus.MASTERED) {
                            LocalSuccessColor.current
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                    )
                }
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // 5-status Progress Tracker
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (isArabic) "حالة التقدم" else "Progress Status",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            GrammarStatus.entries.forEach { st ->
                                FilterChip(
                                    selected = effectiveStatus == st,
                                    onClick = { onSetStatus(st) },
                                    label = { Text(if (isArabic) st.labelAr else st.labelEn) },
                                    modifier = Modifier.testTag("grammar_status_${lesson.id}_${st.name.lowercase()}")
                                )
                            }
                        }
                    }

                    // Explanation & Formation
                    Text(
                        text = lesson.explanation.get(explLang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (lesson.formation.isNotBlank()) {
                        GrammarInfoCallout(
                            icon = Icons.Default.Info,
                            title = if (isArabic) "قاعدة التكوين" else "Formation Rule",
                            text = lesson.formation
                        )
                    }

                    // Polite / Casual & Positive / Negative quick grid
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isArabic) "الأسلوب والأزمنة الأساسية" else "Forms & Register",
                                style = MaterialTheme.typography.titleSmall
                            )
                            FormLine(if (isArabic) "مهذب" else "Polite", lesson.politeForm)
                            FormLine(if (isArabic) "عادي" else "Casual", lesson.casualForm)
                            FormLine(if (isArabic) "إثبات" else "Positive", lesson.positiveForm)
                            FormLine(if (isArabic) "نفي" else "Negative", lesson.negativeForm)
                        }
                    }

                    if (!lesson.timelineNote.isNullOrBlank()) {
                        Surface(
                            color = LocalInfoColor.current.copy(alpha = 0.10f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Timeline: ${lesson.timelineNote}",
                                style = MaterialTheme.typography.bodySmall,
                                color = LocalInfoColor.current,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    // Prerequisite & Dependency Links
                    if (prereqLessons.isNotEmpty() || unlockLessons.isNotEmpty() || relatedLessons.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainer,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (prereqLessons.isNotEmpty()) {
                                    Text(
                                        text = if (isArabic) "المتطلبات الأساسية" else "Prerequisites (learn first)",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        prereqLessons.forEach { pre ->
                                            SuggestionChip(
                                                onClick = { onJumpToLesson(pre.id) },
                                                icon = { Icon(Icons.Default.Link, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                                label = { Text("${pre.jlptLevel.label} ${pre.name}", fontFamily = JapaneseFontFamily) }
                                            )
                                        }
                                    }
                                }
                                if (unlockLessons.isNotEmpty()) {
                                    Text(
                                        text = if (isArabic) "يفتح لك تالياً" else "Unlocks Next",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = LocalInfoColor.current
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        unlockLessons.forEach { dep ->
                                            SuggestionChip(
                                                onClick = { onJumpToLesson(dep.id) },
                                                icon = { Icon(Icons.AutoMirrored.Filled.CallSplit, contentDescription = null, modifier = Modifier.size(16.dp)) },
                                                label = { Text("${dep.jlptLevel.label} ${dep.name}", fontFamily = JapaneseFontFamily) }
                                            )
                                        }
                                    }
                                }
                                if (relatedLessons.isNotEmpty()) {
                                    Text(
                                        text = if (isArabic) "قواعد ذات صلة" else "Related Patterns",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        relatedLessons.forEach { rel ->
                                            SuggestionChip(
                                                onClick = { onJumpToLesson(rel.id) },
                                                label = { Text(rel.name, fontFamily = JapaneseFontFamily) }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Conjugation Table
                    if (lesson.conjugations.isNotEmpty()) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    if (isArabic) "التصريف والأسلوب" else "Conjugation & Register",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(Modifier.height(6.dp))
                                lesson.conjugations.forEachIndexed { idx, row ->
                                    if (idx > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 6.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(row.form, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                                        Text(row.polite, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1.2f))
                                        Text(row.casual, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1.2f))
                                    }
                                }
                            }
                        }
                    }

                    // Examples (global ReadingDisplayMode aware)
                    Text(s.examples, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                    lesson.examples.forEachIndexed { exIdx, ex ->
                        val exKey = "gex_${lesson.id}_$exIdx"
                        val isPlaying = activeAudioKey == exKey
                        val bgColor by animateColorAsState(
                            if (isPlaying) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                            label = "gExBg"
                        )
                        Surface(
                            color = bgColor,
                            shape = RoundedCornerShape(14.dp),
                            border = if (isPlaying) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    JapaneseReadingText(
                                        annotatedText = ex.furigana,
                                        romaji = ex.romaji,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        ex.translations.get(explLang),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                CompactAudioPair(
                                    audioPlayer = audioPlayer,
                                    text = ex.japanese,
                                    activeKey = exKey,
                                    isActive = isPlaying,
                                    showRepeat = true
                                )
                            }
                        }
                    }

                    // Usage, Exceptions, Similar, Comparison, Tip, Mistake
                    GrammarInfoCallout(Icons.Default.Info, if (isArabic) "مواقف الاستخدام" else "Usage Situations", lesson.usageSituations.get(explLang))
                    if (lesson.exceptions.isNotBlank()) {
                        GrammarInfoCallout(Icons.Default.Warning, if (isArabic) "الاستثناءات" else "Exceptions", lesson.exceptions)
                    }
                    if (lesson.detailedComparison.isNotBlank()) {
                        GrammarInfoCallout(Icons.AutoMirrored.Filled.CallSplit, if (isArabic) "مقارنة تفصيلية" else "Detailed Comparison", lesson.detailedComparison)
                    }
                    if (lesson.similarPatterns.isNotEmpty()) {
                        GrammarInfoCallout(
                            Icons.Default.Link,
                            if (isArabic) "تراكيب مشابهة" else "Similar Patterns",
                            lesson.similarPatterns.joinToString("  •  ")
                        )
                    }
                    GrammarInfoCallout(Icons.Default.Lightbulb, s.mnemonic, lesson.memoryTip)
                    GrammarInfoCallout(Icons.Default.Warning, s.commonMistake, lesson.commonMistakes, isWarning = true)

                    // Mini Exercise
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text("Quick Practice", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                            Text(lesson.exercise.prompt, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyLarge)
                            lesson.exercise.options.forEachIndexed { idx, opt ->
                                val isPicked = selectedAnswer == idx
                                val isCorrect = idx == lesson.exercise.correctIndex
                                val bg = when {
                                    selectedAnswer == null -> MaterialTheme.colorScheme.surface
                                    isCorrect -> LocalSuccessColor.current.copy(alpha = 0.18f)
                                    isPicked -> MaterialTheme.colorScheme.errorContainer
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                Surface(
                                    color = bg,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { selectedAnswer = idx }
                                ) {
                                    Text(
                                        text = opt,
                                        fontFamily = JapaneseFontFamily,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp)
                                    )
                                }
                            }
                            if (selectedAnswer != null) {
                                Text(
                                    text = lesson.exercise.explanation.get(explLang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Personal note
                    OutlinedTextField(
                        value = noteDraft,
                        onValueChange = { noteDraft = it },
                        label = { Text(s.addNote) },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSaveNote(noteDraft) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(s.save)
                        }
                        Button(
                            onClick = onToggleKnown,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                if (isKnown) {
                                    if (isArabic) "معروف ✓" else "Known ✓"
                                } else {
                                    if (isArabic) "وضع علامة معروف" else "Mark Known"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FormLine(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.fillMaxWidth(0.24f)
        )
        Text(
            text = value,
            fontFamily = JapaneseFontFamily,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
internal fun GrammarInfoCallout(
    icon: ImageVector,
    title: String,
    text: String,
    isWarning: Boolean = false
) {
    val bg = if (isWarning) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
    else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
    val fg = if (isWarning) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .padding(10.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = fg, modifier = Modifier.size(18.dp))
            Column {
                Text(title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = fg)
                Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}
