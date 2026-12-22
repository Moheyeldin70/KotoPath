package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.domain.AppRoute
import com.example.domain.JlptLevel
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
import com.example.domain.SyncState
import com.example.i18n.AppStrings
import com.example.ui.KotoPathViewModel
import com.example.ui.components.JlptBadge
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun DashboardScreen(
    viewModel: KotoPathViewModel,
    onNavigate: (AppRoute) -> Unit
) {
    val s = LocalAppStrings.current
    val lang = LocalAppLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val vocabProgress by viewModel.vocabProgress.collectAsStateWithLifecycle()
    val kanjiProgress by viewModel.kanjiProgress.collectAsStateWithLifecycle()
    val grammarProgress by viewModel.grammarProgress.collectAsStateWithLifecycle()
    val quizHistory by viewModel.quizHistory.collectAsStateWithLifecycle()
    val studyLogs by viewModel.studyLogs.collectAsStateWithLifecycle()
    val syncState by viewModel.syncState.collectAsStateWithLifecycle()
    val vocabList by viewModel.vocabState.collectAsStateWithLifecycle()

    val now = System.currentTimeMillis()
    val dueVocabCount = vocabList.count {
        val p = vocabProgress[it.id]
        p == null || SrsEngine.isDue(p.status, p.dueAtMillis, now)
    }
    val vocabLearned = vocabProgress.values.count { it.known || it.status == SrsStatus.MASTERED || it.status == SrsStatus.REVIEW }
    val kanjiPracticed = kanjiProgress.values.count { it.practicedCount > 0 || it.reps > 0 }
    val grammarDone = grammarProgress.values.count { it.completed }
    val avgAccuracy = if (quizHistory.isEmpty()) 0 else quizHistory.map { it.accuracy }.average().toInt()
    val todayLog = studyLogs.firstOrNull { it.dateKey == SimpleDateFormat("yyyy-MM-dd", Locale.US).format(now) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 840.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(Modifier.height(8.dp)) }

            // Editorial Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                        .clip(RoundedCornerShape(24.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_study),
                        contentDescription = "KotoPath study sanctuary",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(Color(0xD9181412), Color(0x55181412))
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                color = Color(0x44FFFFFF),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        Icons.Default.LocalFireDepartment,
                                        contentDescription = s.streak,
                                        tint = Color(0xFFFFA756),
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        "${AppStrings.formatNumber(profile.streakDays, lang)} ${s.days}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Surface(
                                color = Color(0x44000000),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.clickable { viewModel.syncNow() }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    val syncIcon = when (syncState) {
                                        SyncState.SYNCED -> Icons.Default.CloudDone
                                        SyncState.SYNCING -> Icons.Default.Sync
                                        else -> Icons.Default.CloudOff
                                    }
                                    Icon(syncIcon, contentDescription = "Cloud sync", tint = Color(0xFFF5EBE0), modifier = Modifier.size(14.dp))
                                    Text(
                                        when (syncState) {
                                            SyncState.SYNCED -> "Synced"
                                            SyncState.SYNCING -> "Syncing"
                                            SyncState.LOCAL_ONLY -> "Local"
                                            else -> "Offline"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFF5EBE0)
                                    )
                                }
                            }
                        }

                        Column {
                            Text(
                                text = "${s.welcomeBack}, ${profile.displayName.substringBefore(" ")}",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color(0xFFFFF7ED)
                            )
                            Spacer(Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                JlptBadge(profile.jlptLevel)
                                Text(
                                    "${AppStrings.formatNumber(dueVocabCount, lang)} ${s.dueForReview.lowercase()}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFF5EBE0)
                                )
                            }
                        }
                    }
                }
            }

            // Smart Daily Plan Card
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                                Text(s.smartDailyPlan, style = MaterialTheme.typography.titleMedium)
                            }
                            Text(
                                "${todayLog?.reviewsCompleted ?: 0} / ${profile.dailyNewVocab + 10}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        val progress = ((todayLog?.reviewsCompleted ?: 0).toFloat() / (profile.dailyNewVocab + 10).coerceAtLeast(1)).coerceIn(0f, 1f)
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(6.dp))
                        )
                        Text(
                            "Target: ${profile.dailyNewVocab} new vocab • ${profile.dailyNewKanji} kanji • ${profile.sessionMinutes} min session",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Button(
                            onClick = { onNavigate(AppRoute.VOCAB) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("dashboard_start_review")
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text(s.startReview, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // 4 Mastery Metric Tiles
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatTile(s.vocabLearned, "$vocabLearned / ${vocabList.size}", LocalSuccessColor.current, Modifier.weight(1f))
                        StatTile(s.kanjiLearned, "$kanjiPracticed / ${viewModel.kanji.size}", MaterialTheme.colorScheme.primary, Modifier.weight(1f))
                    }
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        StatTile(s.grammarDone, "$grammarDone / ${viewModel.grammar.size}", LocalInfoColor.current, Modifier.weight(1f))
                        StatTile(s.accuracy, if (quizHistory.isEmpty()) "—" else "$avgAccuracy%", MaterialTheme.colorScheme.secondary, Modifier.weight(1f))
                    }
                }
            }

            // Quick Studio Shortcuts
            item {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ShortcutCard(Icons.Default.Search, s.navDictionary, Modifier.weight(1f)) { onNavigate(AppRoute.DICTIONARY) }
                    ShortcutCard(Icons.Default.MenuBook, s.navReading, Modifier.weight(1f)) { onNavigate(AppRoute.READING) }
                    ShortcutCard(Icons.Default.AutoAwesome, s.navPronunciation, Modifier.weight(1f)) { onNavigate(AppRoute.PRONUNCIATION) }
                    ShortcutCard(Icons.Default.Quiz, s.navQuiz, Modifier.weight(1f)) { onNavigate(AppRoute.QUIZ) }
                }
            }

            // Weekly Activity Bar Chart
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(s.weeklyActivity, style = MaterialTheme.typography.titleMedium)
                        val logMap = studyLogs.associateBy { it.dateKey }
                        val daysList = (6 downTo 0).map { offset ->
                            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -offset) }
                            val key = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
                            val label = SimpleDateFormat("EEE", Locale.getDefault()).format(cal.time).take(2)
                            label to (logMap[key]?.reviewsCompleted ?: 0)
                        }
                        val maxVal = (daysList.maxOfOrNull { it.second } ?: 1).coerceAtLeast(10)
                        val barColor = MaterialTheme.colorScheme.primary
                        val trackColor = MaterialTheme.colorScheme.surfaceVariant
                        Canvas(modifier = Modifier.fillMaxWidth().height(110.dp)) {
                            val slotW = size.width / daysList.size
                            val barW = slotW * 0.52f
                            daysList.forEachIndexed { idx, (_, value) ->
                                val x = idx * slotW + (slotW - barW) / 2f
                                drawRoundRect(
                                    color = trackColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(barW, size.height),
                                    cornerRadius = CornerRadius(12f, 12f)
                                )
                                val h = (value.toFloat() / maxVal) * size.height
                                if (h > 0f) {
                                    drawRoundRect(
                                        color = barColor,
                                        topLeft = Offset(x, size.height - h),
                                        size = Size(barW, h),
                                        cornerRadius = CornerRadius(12f, 12f)
                                    )
                                }
                            }
                        }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                            daysList.forEach { (label, _) ->
                                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }

            // 14-day Learning Calendar Heatmap
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(s.learningCalendar, style = MaterialTheme.typography.titleMedium)
                        val logMap = studyLogs.associateBy { it.dateKey }
                        val dates = (27 downTo 0).map { offset ->
                            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -offset) }
                            val key = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
                            logMap[key]?.let { it.reviewsCompleted + it.kanjiPracticed + it.grammarCompleted } ?: 0
                        }
                        dates.chunked(7).forEach { week ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                week.forEach { count ->
                                    val cellColor = when {
                                        count == 0 -> MaterialTheme.colorScheme.surfaceVariant
                                        count < 5 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
                                        count < 15 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.58f)
                                        else -> MaterialTheme.colorScheme.primary
                                    }
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(22.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(cellColor)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // JLPT Preparation Path
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    shape = RoundedCornerShape(22.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(s.jlptPath, style = MaterialTheme.typography.titleMedium)
                        JlptLevel.entries.forEach { lvl ->
                            val totalV = vocabList.count { it.jlptLevel == lvl }.coerceAtLeast(1)
                            val doneV = vocabList.count { it.jlptLevel == lvl && (vocabProgress[it.id]?.known == true || vocabProgress[it.id]?.status == SrsStatus.MASTERED) }
                            val pct = doneV.toFloat() / totalV
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable {
                                        viewModel.updateProfile { it.copy(jlptLevel = lvl) }
                                        onNavigate(AppRoute.VOCAB)
                                    }
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                JlptBadge(lvl, Modifier.width(48.dp))
                                LinearProgressIndicator(
                                    progress = { pct },
                                    modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(6.dp))
                                )
                                Text("$doneV/$totalV", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Text(
                            s.curriculumNotice,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item { Spacer(Modifier.height(20.dp)) }
        }
    }
}

@Composable
private fun StatTile(label: String, value: String, accent: Color, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(accent)
            )
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ShortcutCard(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .testTag("shortcut_$label")
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.primary)
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
        }
    }
}
