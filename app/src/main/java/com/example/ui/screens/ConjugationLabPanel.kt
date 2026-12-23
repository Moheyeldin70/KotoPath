package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.domain.AppLanguage
import com.example.domain.ConjugationEngine
import com.example.domain.ConjugationForm
import com.example.domain.JlptLevel
import com.example.domain.VerbGroup
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalSuccessColor

@Composable
fun ConjugationLabContent(
    audioPlayer: JapaneseAudioPlayer,
    activeAudioKey: String?,
    levelFilter: JlptLevel?,
    modifier: Modifier = Modifier
) {
    val uiLang = LocalAppLanguage.current
    val explLang = LocalExplanationLanguage.current
    val isArabic = uiLang == AppLanguage.AR

    var groupFilter by remember { mutableStateOf<VerbGroup?>(null) }
    val verbs = remember(levelFilter, groupFilter) {
        ConjugationEngine.verbs.filter { v ->
            (levelFilter == null || v.jlptLevel == levelFilter) &&
                (groupFilter == null || v.group == groupFilter)
        }.ifEmpty { ConjugationEngine.verbs }
    }

    var selectedVerbId by remember(verbs) { mutableStateOf(verbs.first().id) }
    val activeVerb = remember(verbs, selectedVerbId) {
        verbs.firstOrNull { it.id == selectedVerbId } ?: verbs.first()
    }
    val rows = remember(activeVerb) { ConjugationEngine.conjugateAll(activeVerb) }

    // Inline quick drill state
    var drillForm by remember(activeVerb) { mutableStateOf(ConjugationForm.TE) }
    var drillPicked by remember(activeVerb, drillForm) { mutableStateOf<String?>(null) }
    val drillOptions = remember(activeVerb, drillForm) {
        val correct = ConjugationEngine.conjugate(activeVerb, drillForm).value
        val distractors = ConjugationEngine.generateDistractors(activeVerb, drillForm, kotlin.random.Random(activeVerb.id.hashCode() + drillForm.ordinal))
        (distractors + correct).shuffled(kotlin.random.Random(activeVerb.id.hashCode() * 31 + drillForm.ordinal))
    }
    val drillCorrectValue = remember(activeVerb, drillForm) {
        ConjugationEngine.conjugate(activeVerb, drillForm).value
    }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Intro & Verb Group Filter
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        if (isArabic) "مختبر التصريف التفاعلي" else "Conjugation Laboratory",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    if (isArabic) "اختر فعلاً لاستعراض 12 صيغة تصريف كاملة مع النطق الصوتي وتمرين فوري." else "Select any verb to inspect all 12 core conjugations with audio playback and instant self-check.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = groupFilter == null,
                        onClick = { groupFilter = null },
                        label = { Text(if (isArabic) "الكل (${ConjugationEngine.verbs.size})" else "All (${ConjugationEngine.verbs.size})") },
                        modifier = Modifier.testTag("conj_group_all")
                    )
                    VerbGroup.entries.forEach { g ->
                        FilterChip(
                            selected = groupFilter == g,
                            onClick = { groupFilter = if (groupFilter == g) null else g },
                            label = { Text(g.shortLabel) },
                            modifier = Modifier.testTag("conj_group_${g.name.lowercase()}")
                        )
                    }
                }
            }
        }

        // Verb Selector Strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            verbs.forEach { verb ->
                val selected = verb.id == activeVerb.id
                Surface(
                    color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(14.dp),
                    border = if (selected) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                    modifier = Modifier
                        .clickable { selectedVerbId = verb.id }
                        .testTag("conj_verb_${verb.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(verb.dictionary, fontFamily = JapaneseFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(verb.reading, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // Active Verb Summary Card
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        JlptBadge(activeVerb.jlptLevel)
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = if (isArabic) activeVerb.group.labelAr else activeVerb.group.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    JapaneseReadingText(annotatedText = activeVerb.furigana, fontSize = 26.sp)
                    Text(
                        activeVerb.meaning.get(explLang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                CompactAudioPair(
                    audioPlayer = audioPlayer,
                    text = activeVerb.dictionary,
                    activeKey = "conj_base_${activeVerb.id}",
                    isActive = activeAudioKey == "conj_base_${activeVerb.id}",
                    showRepeat = false
                )
            }
        }

        // 12-Form Conjugation Table
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                rows.forEachIndexed { idx, row ->
                    val audioKey = "conj_${activeVerb.id}_${row.form.name}"
                    val isPlaying = activeAudioKey == audioKey
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1.1f)) {
                            Text(
                                text = if (isArabic) row.form.labelAr else row.form.labelEn,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = row.form.hint,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Column(modifier = Modifier.weight(1.1f), horizontalAlignment = Alignment.End) {
                            Text(row.value, fontFamily = JapaneseFontFamily, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            Text(row.romaji, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Spacer(Modifier.width(4.dp))
                        CompactAudioPair(
                            audioPlayer = audioPlayer,
                            text = row.value,
                            activeKey = audioKey,
                            isActive = isPlaying,
                            showRepeat = false
                        )
                    }
                    if (idx < rows.lastIndex) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                    }
                }
            }
        }

        // Quick Self-Check Drill
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    if (isArabic) "اختبار سريع: ما هي صيغة «${drillForm.labelAr}» لـ ${activeVerb.dictionary}؟"
                    else "Quick Drill: What is the ${drillForm.labelEn} form of ${activeVerb.dictionary}?",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                drillOptions.forEach { opt ->
                    val isCorrect = opt == drillCorrectValue
                    val isPicked = opt == drillPicked
                    val bg = when {
                        drillPicked == null -> MaterialTheme.colorScheme.surface
                        isCorrect -> LocalSuccessColor.current.copy(alpha = 0.2f)
                        isPicked -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surface
                    }
                    Surface(
                        color = bg,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = drillPicked == null) {
                                drillPicked = opt
                                audioPlayer.speak(opt)
                            }
                            .testTag("conj_drill_opt_${opt}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(opt, fontFamily = JapaneseFontFamily, fontSize = 16.sp)
                            if (drillPicked != null && isCorrect) {
                                Icon(Icons.Default.CheckCircle, contentDescription = "Correct", tint = LocalSuccessColor.current, modifier = Modifier.size(20.dp))
                            }
                        }
                    }
                }
                if (drillPicked != null) {
                    Spacer(Modifier.height(2.dp))
                    Button(
                        onClick = {
                            val nextIdx = (drillForm.ordinal + 1).let { if (it >= ConjugationForm.entries.size) 1 else it }
                            drillForm = ConjugationForm.entries[nextIdx]
                            drillPicked = null
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("conj_drill_next")
                    ) {
                        Text(if (isArabic) "الصيغة التالية" else "Try Next Form")
                    }
                }
            }
        }
    }
}
