package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.GrammarSeed
import com.example.domain.AppLanguage
import com.example.domain.GrammarCurriculumAudit
import com.example.domain.GrammarLesson
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GrammarLearningPathContent(
    lessons: List<GrammarLesson>,
    progressMap: Map<String, GrammarProgress>,
    auditReport: GrammarCurriculumAudit.AuditReport,
    selectedLevel: JlptLevel?,
    onSelectLevel: (JlptLevel?) -> Unit,
    onOpenLesson: (String) -> Unit
) {
    val isArabic = LocalAppLanguage.current == AppLanguage.AR
    val explLang = LocalExplanationLanguage.current
    val recommended = GrammarCurriculumAudit.nextRecommendedLessons(
        lessons = lessons,
        progress = progressMap,
        levelFilter = selectedLevel,
        limit = 6
    )

    val masteredTotal = lessons.count { GrammarCurriculumAudit.effectiveStatus(it.id, progressMap) == GrammarStatus.MASTERED }
    val knownTotal = lessons.count { GrammarCurriculumAudit.isKnown(it.id, progressMap) }
    val learningTotal = lessons.count {
        val st = GrammarCurriculumAudit.effectiveStatus(it.id, progressMap)
        st == GrammarStatus.LEARNING || st == GrammarStatus.PRACTICING
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Overall Mastery Card
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Route, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(
                        text = if (isArabic) "مسار تعلم القواعد الشامل (N5 ← N1+)" else "Prerequisite Grammar Path (N5 → N1+)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                val ratio = if (lessons.isEmpty()) 0f else masteredTotal.toFloat() / lessons.size
                LinearProgressIndicator(
                    progress = { ratio },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    StatBadge(if (isArabic) "متقن" else "Mastered", "$masteredTotal/${lessons.size}", LocalSuccessColor.current)
                    StatBadge(if (isArabic) "معروف" else "Known", "$knownTotal", LocalInfoColor.current)
                    StatBadge(if (isArabic) "قيد التعلم" else "Active", "$learningTotal", MaterialTheme.colorScheme.primary)
                }
            }
        }

        // Next Recommended Lessons (unlocked by prerequisites)
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isArabic) "الخطوات الموصى بها تالياً" else "Recommended Next Steps",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (isArabic) {
                        "دروس جاهزة لأنك أتقنت متطلباتها الأساسية أو لا توجد لها متطلبات مسبقة."
                    } else {
                        "Ordered by prerequisite readiness so foundational forms always come before dependent patterns."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                recommended.forEach { lesson ->
                    val status = GrammarCurriculumAudit.effectiveStatus(lesson.id, progressMap)
                    val dependents = GrammarCurriculumAudit.dependentsOf(lesson.id, lessons).size
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenLesson(lesson.id) }
                            .testTag("recommended_lesson_${lesson.id}")
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    JlptBadge(lesson.jlptLevel)
                                    Text(
                                        text = "#${lesson.orderIndex}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (isArabic) status.labelAr else status.labelEn,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (status.isKnown) LocalSuccessColor.current else MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = lesson.name,
                                    fontFamily = JapaneseFontFamily,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = lesson.meaning.get(explLang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (dependents > 0) {
                                    Text(
                                        text = if (isArabic) "يفتح $dependents درس لاحق" else "Unlocks $dependents next lesson${if (dependents == 1) "" else "s"}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = LocalInfoColor.current
                                    )
                                }
                            }
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = "Open lesson",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        // Per-Level Progress Grid
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = if (isArabic) "التقدم حسب المستوى" else "Progress by Level",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                JlptLevel.entries.forEach { lvl ->
                    val lvlLessons = lessons.filter { it.jlptLevel == lvl }
                    val lvlDone = lvlLessons.count { GrammarCurriculumAudit.effectiveStatus(it.id, progressMap) == GrammarStatus.MASTERED }
                    val lvlKnown = lvlLessons.count { GrammarCurriculumAudit.isKnown(it.id, progressMap) }
                    val pct = if (lvlLessons.isEmpty()) 0f else lvlKnown.toFloat() / lvlLessons.size
                    val isSelected = selectedLevel == lvl
                    Surface(
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelectLevel(if (isSelected) null else lvl) }
                            .testTag("path_level_${lvl.name.lowercase()}")
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    JlptBadge(lvl)
                                    Text(
                                        text = if (lvl == JlptLevel.BEYOND_N1) {
                                            if (isArabic) "الأدبي والأكاديمي فوق N1" else "Literary, Idioms & Classical"
                                        } else {
                                            "${lvlLessons.size} ${if (isArabic) "درس" else "lessons"}"
                                        },
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = "$lvlDone/${lvlLessons.size} ${if (isArabic) "متقن" else "mastered"}",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (lvlDone == lvlLessons.size && lvlLessons.isNotEmpty()) LocalSuccessColor.current else MaterialTheme.colorScheme.onSurface
                                )
                            }
                            LinearProgressIndicator(
                                progress = { pct },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }

        // Curriculum Audit & Transparency Report
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(22.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("curriculum_audit_card")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        if (auditReport.isClean) Icons.Default.Verified else Icons.Default.Warning,
                        contentDescription = null,
                        tint = if (auditReport.isClean) LocalSuccessColor.current else MaterialTheme.colorScheme.error
                    )
                    Text(
                        text = if (isArabic) "تدقيق المنهج والشفافية" else "Curriculum Integrity Audit",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AuditChip("${auditReport.totalLessons} Total")
                    AuditChip("${auditReport.establishedCount} JLPT Standard")
                    AuditChip("${auditReport.pedagogicalCount} Pedagogical")
                    AuditChip(
                        if (auditReport.isClean) "0 Duplicates · 0 Order Inversions"
                        else "${auditReport.duplicatePatterns.size} Dup · ${auditReport.orderInversions.size} Inv",
                        ok = auditReport.isClean
                    )
                }
                Spacer(Modifier.height(2.dp))
                Surface(
                    color = LocalInfoColor.current.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            Icons.Default.Info,
                            contentDescription = null,
                            tint = LocalInfoColor.current,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isArabic) GrammarSeed.CURRICULUM_DISCLAIMER_AR else GrammarSeed.CURRICULUM_DISCLAIMER_EN,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatBadge(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun AuditChip(label: String, ok: Boolean = true) {
    Surface(
        color = if (ok) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.errorContainer,
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (ok) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = LocalSuccessColor.current, modifier = Modifier.size(13.dp))
                Spacer(Modifier.width(4.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (ok) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onErrorContainer
            )
        }
    }
}
