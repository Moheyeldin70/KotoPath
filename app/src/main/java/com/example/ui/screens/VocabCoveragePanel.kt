package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.domain.AppLanguage
import com.example.domain.JlptLevel
import com.example.domain.PartOfSpeechCategory
import com.example.domain.PartOfSpeechClassifier
import com.example.domain.VocabCurriculumAudit
import com.example.domain.VocabEntry
import com.example.ui.components.JlptBadge
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VocabCoveragePanel(
    entries: List<VocabEntry>,
    contentVersion: String,
    importStatus: String?,
    onSelectCategory: (String) -> Unit,
    onSelectLevel: (JlptLevel) -> Unit,
    onImportJsonPack: (String) -> Unit,
    onSelectPos: (PartOfSpeechCategory) -> Unit = {},
    kanjiCount: Int = 0,
    grammarCount: Int = 0,
    grammarDiffCount: Int = 0,
    wordDiffCount: Int = 0,
    readingPassageCount: Int = 0,
    readingQuestionCount: Int = 0,
    quizModeCount: Int = 0,
    conjugationVerbCount: Int = 0,
    sentenceOrderCount: Int = 0,
    pitchAccentCount: Int = 0,
    modifier: Modifier = Modifier
) {
    val uiLang = LocalAppLanguage.current
    val report = remember(entries) { VocabCurriculumAudit.audit(entries) }
    var showImportDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (grammarCount > 0 || kanjiCount > 0 || readingPassageCount > 0) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("ecosystem_summary_card")
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            if (uiLang == AppLanguage.AR) "ملخص منظومة KotoPath" else "Ecosystem Completeness Summary",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            if (uiLang == AppLanguage.AR) "أعداد حية وموثّقة عبر جميع وحدات التعلم."
                            else "Live verified counts across every learning module in this build.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        AuditMetricRow("Vocabulary (N5–Beyond N1)", "${report.totalEntries} (${report.countsByLevel.entries.joinToString(" · ") { "${it.key.label}: ${it.value}" }})")
                        AuditMetricRow("Kanji Encyclopedia", "$kanjiCount characters")
                        AuditMetricRow("Grammar Academy", "$grammarCount lessons")
                        AuditMetricRow("Comparisons (Grammar / Words)", "$grammarDiffCount / $wordDiffCount pairs")
                        AuditMetricRow("Reading & Listening", "$readingPassageCount passages · $readingQuestionCount questions")
                        AuditMetricRow("Conjugation Lab & Builder", "$conjugationVerbCount verbs · $sentenceOrderCount sentences")
                        AuditMetricRow("Quiz Studio Modes", "$quizModeCount modes")
                        AuditMetricRow("Verified Pitch Accent", "$pitchAccentCount entries")
                    }
                }
            }
        }

        // Summary & Honesty Disclaimer Card
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                if (uiLang == AppLanguage.AR) "تدقيق تغطية المفردات" else "Vocabulary Coverage Audit",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Catalog v$contentVersion • ${report.totalEntries} canonical entries • ${report.uniqueWords} unique words",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Surface(
                            color = (if (report.isIntegrityClean) LocalSuccessColor.current else MaterialTheme.colorScheme.error).copy(alpha = 0.14f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    if (report.isIntegrityClean) Icons.Default.CheckCircle else Icons.Default.Warning,
                                    contentDescription = null,
                                    tint = if (report.isIntegrityClean) LocalSuccessColor.current else MaterialTheme.colorScheme.error,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    if (report.isIntegrityClean) "Clean" else "Issues",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (report.isIntegrityClean) LocalSuccessColor.current else MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    importStatus?.let { status ->
                        Text(
                            status,
                            style = MaterialTheme.typography.labelSmall,
                            color = LocalInfoColor.current
                        )
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                Icons.Default.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (uiLang == AppLanguage.AR) VocabCurriculumAudit.DISCLAIMER_AR else VocabCurriculumAudit.DISCLAIMER_EN,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Level Progress vs Development Targets
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        if (uiLang == AppLanguage.AR) "المستويات مقابل أهداف التطوير" else "Progress vs Development Targets",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (uiLang == AppLanguage.AR) "اضغط على أي مستوى لتصفية قائمة المفردات." else "Tap any level to browse its entries. Targets are internal dev milestones, not official JLPT counts.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    JlptLevel.entries.forEach { lvl ->
                        val count = report.countsByLevel[lvl] ?: 0
                        val target = VocabCurriculumAudit.devTargets[lvl] ?: 0
                        val pct = report.levelProgress(lvl)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onSelectLevel(lvl) }
                                .padding(vertical = 6.dp, horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            JlptBadge(lvl, Modifier.width(52.dp))
                            LinearProgressIndicator(
                                progress = { pct },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(6.dp))
                            )
                            Text(
                                "$count / $target",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Completeness & Integrity Breakdown
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        if (uiLang == AppLanguage.AR) "جودة البيانات واكتمالها" else "Data Completeness & Integrity",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    AuditMetricRow("Fully populated (6 langs + example)", "${report.fullyPopulatedCount}")
                    AuditMetricRow("Partial translations", "${report.partialTranslationCount}")
                    AuditMetricRow("Awaiting verification", "${report.awaitingVerificationCount}")
                    AuditMetricRow("Estimated JLPT level", "${report.estimatedLevelCount}")
                    AuditMetricRow("Using Japanese TTS (no native audio)", "${report.missingNativeAudioCount}")
                    AuditMetricRow("Duplicate IDs", "${report.duplicateIds.size}")
                    AuditMetricRow("Duplicate word + reading", "${report.duplicateWordReadings.size}")
                    AuditMetricRow("Repeated example sentences", "${report.duplicateExamples.size}")
                    AuditMetricRow("Missing readings / meanings / examples", "${report.missingReadings.size} / ${report.missingMeanings.size} / ${report.missingExamples.size}")
                }
            }
        }

        // Part-of-Speech (أنواع الكلمات) Breakdown
        item {
            val posCounts = remember(entries) { PartOfSpeechClassifier.countByMatchingCategory(entries) }
            val primaryCounts = remember(entries) { PartOfSpeechClassifier.countByPrimaryCategory(entries) }
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        if (uiLang == AppLanguage.AR) "أنواع الكلمات (اسم - فعل - صفة - إلخ)" else "Parts of Speech (Noun / Verb / Adjective)",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (uiLang == AppLanguage.AR) "اضغط على أي نوع لتصفية المفردات مباشرةً." else "Tap any word type to browse matching entries. Compound words (e.g. Noun / Suru verb) match all applicable filters.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        PartOfSpeechCategory.entries.forEach { cat ->
                            val cnt = posCounts[cat] ?: 0
                            if (cnt > 0) {
                                FilterChip(
                                    selected = true,
                                    onClick = { onSelectPos(cat) },
                                    label = { Text("${cat.label.get(uiLang)} ($cnt)", style = MaterialTheme.typography.labelSmall) }
                                )
                            }
                        }
                    }
                    Text(
                        if (uiLang == AppLanguage.AR) "التوزيع الأساسي: ${primaryCounts.entries.filter { it.value > 0 }.joinToString(" · ") { "${it.key.label.ar}: ${it.value}" }}"
                        else "Primary breakdown: ${primaryCounts.entries.filter { it.value > 0 }.joinToString(" · ") { "${it.key.label.en}: ${it.value}" }}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // 36 Standard Categories Coverage
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    val coveredCount = VocabCurriculumAudit.standardCategories.count { (report.countsByCategory[it] ?: 0) > 0 }
                    Text(
                        "Categories ($coveredCount / ${VocabCurriculumAudit.standardCategories.size})",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Words can belong to multiple categories while remaining a single canonical entry.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        VocabCurriculumAudit.standardCategories.forEach { cat ->
                            val cnt = report.countsByCategory[cat] ?: 0
                            FilterChip(
                                selected = cnt > 0,
                                onClick = { if (cnt > 0) onSelectCategory(cat) },
                                label = { Text("$cat ($cnt)", style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }
            }
        }

        // Runtime JSON Pack Importer
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        if (uiLang == AppLanguage.AR) "استيراد حزمة مفردات JSON" else "Import Vocabulary JSON Pack",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Expand your local catalog anytime with versioned KotoPath JSON packs without rebuilding the app. User SRS progress is always preserved.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { showImportDialog = true },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vocab_import_pack_button")
                    ) {
                        Icon(Icons.Default.UploadFile, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Paste JSON Pack to Import")
                    }
                }
            }
        }

        item { Spacer(Modifier.height(20.dp)) }
    }

    if (showImportDialog) {
        var jsonDraft by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showImportDialog = false },
            title = { Text("Import JSON Vocabulary Pack") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Paste a KotoPath pack object ({ \"entries\": [...] }) or a JSON array ([...]). Duplicate IDs merge cleanly; learning progress is untouched.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = jsonDraft,
                        onValueChange = { jsonDraft = it },
                        label = { Text("JSON payload") },
                        minLines = 6,
                        maxLines = 12,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("vocab_import_json_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    enabled = jsonDraft.isNotBlank(),
                    onClick = {
                        onImportJsonPack(jsonDraft)
                        showImportDialog = false
                    },
                    modifier = Modifier.testTag("vocab_import_confirm_button")
                ) { Text("Import") }
            },
            dismissButton = {
                TextButton(onClick = { showImportDialog = false }) { Text("Cancel") }
            }
        )
    }
}

@Composable
private fun AuditMetricRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
    }
}
