package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.domain.AppLanguage
import com.example.domain.BookmarkKind
import com.example.domain.ConjugationEngine
import com.example.domain.GrammarComparison
import com.example.domain.GrammarCurriculumAudit
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.WordComparison
import com.example.ui.KotoPathViewModel
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.JapaneseReadingText
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import kotlinx.coroutines.launch

@Composable
fun GrammarScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    initialTab: Int = 0
) {
    val s = LocalAppStrings.current
    val isArabic = LocalAppLanguage.current == AppLanguage.AR
    val grammarProgress by viewModel.grammarProgress.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(initialTab.coerceIn(0, 4)) }
    var levelFilter by remember { mutableStateOf<JlptLevel?>(null) }
    var statusFilter by remember { mutableStateOf<GrammarStatus?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var expandedLessonId by remember { mutableStateOf<String?>(null) }
    var pendingScrollLessonId by remember { mutableStateOf<String?>(null) }

    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val lessonsById = remember(viewModel.grammar) { viewModel.grammar.associateBy { it.id } }
    val auditReport = remember(viewModel.grammar) { GrammarCurriculumAudit.audit(viewModel.grammar) }

    val filteredLessons = remember(viewModel.grammar, levelFilter, statusFilter, searchQuery, grammarProgress) {
        val q = searchQuery.trim().lowercase()
        viewModel.grammar.filter { lesson ->
            val levelOk = levelFilter == null || lesson.jlptLevel == levelFilter
            val statusOk = statusFilter == null ||
                GrammarCurriculumAudit.effectiveStatus(lesson.id, grammarProgress) == statusFilter
            val queryOk = q.isEmpty() ||
                lesson.name.lowercase().contains(q) ||
                lesson.structure.lowercase().contains(q) ||
                lesson.topic.lowercase().contains(q) ||
                AppLanguage.entries.any { lesson.meaning.get(it).lowercase().contains(q) }
            levelOk && statusOk && queryOk
        }
    }

    val filteredGrammarDiffs = remember(viewModel.grammarComparisons, levelFilter) {
        viewModel.grammarComparisons.filter { levelFilter == null || it.jlptLevel == levelFilter }
    }
    val filteredWordDiffs = remember(viewModel.wordComparisons, levelFilter) {
        viewModel.wordComparisons.filter { levelFilter == null || it.jlptLevel == levelFilter }
    }

    val bookmarkedGrammarDiffIds = remember(bookmarks) {
        bookmarks.filter { it.kind == BookmarkKind.GRAMMAR_DIFF && it.favorite }.map { it.entryId }.toSet()
    }
    val bookmarkedWordDiffIds = remember(bookmarks) {
        bookmarks.filter { it.kind == BookmarkKind.WORD_DIFF && it.favorite }.map { it.entryId }.toSet()
    }

    fun jumpToLesson(lessonId: String) {
        levelFilter = null
        statusFilter = null
        searchQuery = ""
        expandedLessonId = lessonId
        selectedTab = 1
        pendingScrollLessonId = lessonId
    }

    LaunchedEffect(pendingScrollLessonId, selectedTab, filteredLessons) {
        val targetId = pendingScrollLessonId ?: return@LaunchedEffect
        if (selectedTab == 1) {
            val idx = filteredLessons.indexOfFirst { it.id == targetId }
            if (idx >= 0) {
                listState.animateScrollToItem(idx)
            }
            pendingScrollLessonId = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(
                text = s.navGrammar,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "${viewModel.grammar.size} ${s.grammarLessons} (N5–N1+) · ${viewModel.grammarComparisons.size} ${s.grammarDiffs} · ${viewModel.wordComparisons.size} ${s.similarWords} · ${ConjugationEngine.verbs.size} verbs",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        PrimaryScrollableTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            edgePadding = 12.dp
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text(if (isArabic) "المسار" else "Path", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_path")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("${s.grammarLessons} (${viewModel.grammar.size})", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_lessons")
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text(s.grammarDiffs, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_diffs")
            )
            Tab(
                selected = selectedTab == 3,
                onClick = { selectedTab = 3 },
                text = { Text(s.similarWords, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_similar")
            )
            Tab(
                selected = selectedTab == 4,
                onClick = { selectedTab = 4 },
                text = { Text(if (isArabic) "التصريف" else "Conj. Lab", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_conjugation")
            )
        }

        // Level filter strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = levelFilter == null,
                onClick = { levelFilter = null },
                label = { Text(s.allLevels) },
                modifier = Modifier.testTag("grammar_filter_all")
            )
            JlptLevel.entries.forEach { lvl ->
                FilterChip(
                    selected = levelFilter == lvl,
                    onClick = { levelFilter = if (levelFilter == lvl) null else lvl },
                    label = { Text(lvl.label) },
                    modifier = Modifier.testTag("grammar_filter_${lvl.name.lowercase()}")
                )
            }
        }

        if (selectedTab == 1) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text(if (isArabic) "ابحث في القواعد بـ 6 لغات..." else "Search grammar in Japanese or 6 languages...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("grammar_search_input")
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = statusFilter == null,
                        onClick = { statusFilter = null },
                        label = { Text(if (isArabic) "كل الحالات" else "All Statuses") }
                    )
                    GrammarStatus.entries.forEach { st ->
                        FilterChip(
                            selected = statusFilter == st,
                            onClick = { statusFilter = if (statusFilter == st) null else st },
                            label = { Text(if (isArabic) st.labelAr else st.labelEn) },
                            modifier = Modifier.testTag("grammar_status_filter_${st.name.lowercase()}")
                        )
                    }
                }
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                0 -> item(key = "learning_path") {
                    GrammarLearningPathContent(
                        lessons = viewModel.grammar,
                        progressMap = grammarProgress,
                        auditReport = auditReport,
                        selectedLevel = levelFilter,
                        onSelectLevel = { lvl ->
                            levelFilter = lvl
                            if (lvl != null) {
                                selectedTab = 1
                                scope.launch { listState.scrollToItem(0) }
                            }
                        },
                        onOpenLesson = { jumpToLesson(it) }
                    )
                }

                1 -> {
                    if (filteredLessons.isEmpty()) {
                        item {
                            EmptyStateCard(
                                Icons.Default.Search,
                                s.noItemsFound,
                                if (isArabic) "جرب تغيير المستوى أو الحالة أو كلمة البحث." else "Try adjusting the level, status filter, or search query."
                            )
                        }
                    } else {
                        items(filteredLessons, key = { it.id }) { lesson ->
                            GrammarLessonCard(
                                lesson = lesson,
                                allLessons = viewModel.grammar,
                                lessonsById = lessonsById,
                                progress = grammarProgress[lesson.id],
                                expanded = expandedLessonId == lesson.id,
                                onToggleExpanded = {
                                    expandedLessonId = if (expandedLessonId == lesson.id) null else lesson.id
                                },
                                audioPlayer = audioPlayer,
                                activeAudioKey = activeAudioKey,
                                onSetStatus = { status -> viewModel.setGrammarStatus(lesson.id, status) },
                                onToggleKnown = { viewModel.toggleGrammarKnown(lesson.id) },
                                onToggleFavorite = { viewModel.toggleGrammarFavorite(lesson.id) },
                                onSaveNote = { viewModel.saveGrammarNote(lesson.id, it) },
                                onJumpToLesson = { jumpToLesson(it) }
                            )
                        }
                    }
                }

                2 -> items(filteredGrammarDiffs, key = { it.id }) { diff ->
                    GrammarComparisonCard(
                        item = diff,
                        bookmarked = diff.id in bookmarkedGrammarDiffIds,
                        audioPlayer = audioPlayer,
                        activeAudioKey = activeAudioKey,
                        onToggleBookmark = { viewModel.toggleBookmark(diff.id, BookmarkKind.GRAMMAR_DIFF) }
                    )
                }

                3 -> items(filteredWordDiffs, key = { it.id }) { diff ->
                    WordComparisonCard(
                        item = diff,
                        bookmarked = diff.id in bookmarkedWordDiffIds,
                        audioPlayer = audioPlayer,
                        activeAudioKey = activeAudioKey,
                        onToggleBookmark = { viewModel.toggleBookmark(diff.id, BookmarkKind.WORD_DIFF) }
                    )
                }

                4 -> item(key = "conjugation_lab") {
                    ConjugationLabContent(
                        audioPlayer = audioPlayer,
                        activeAudioKey = activeAudioKey,
                        levelFilter = levelFilter
                    )
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun GrammarComparisonCard(
    item: GrammarComparison,
    bookmarked: Boolean,
    audioPlayer: JapaneseAudioPlayer,
    activeAudioKey: String?,
    onToggleBookmark: () -> Unit
) {
    val explLang = LocalExplanationLanguage.current
    var expanded by remember { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .testTag("gdiff_${item.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                JlptBadge(item.jlptLevel)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.CompareArrows, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "${item.left}  vs  ${item.right}",
                    fontFamily = JapaneseFontFamily,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        if (bookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark comparison",
                        tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(item.sharedMeaning.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(item.mainDifference.get(explLang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.padding(top = 6.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        CompareBox(title = item.left, body = item.whenLeft.get(explLang), modifier = Modifier.weight(1f))
                        CompareBox(title = item.right, body = item.whenRight.get(explLang), modifier = Modifier.weight(1f))
                    }
                    GrammarInfoCallout(Icons.Default.Lightbulb, "When interchangeable", item.interchangeable)
                    GrammarInfoCallout(Icons.Default.Warning, "Not interchangeable", item.notInterchangeable, isWarning = true)
                    item.examples.forEachIndexed { exIdx, ex ->
                        val exKey = "gdiff_${item.id}_$exIdx"
                        val isPlaying = activeAudioKey == exKey
                        val bg by animateColorAsState(
                            if (isPlaying) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                            label = "gdBg"
                        )
                        Surface(
                            color = bg,
                            shape = RoundedCornerShape(12.dp),
                            border = if (isPlaying) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    JapaneseReadingText(ex.furigana, romaji = ex.romaji, fontSize = 15.sp)
                                    Text(ex.translations.get(explLang), style = MaterialTheme.typography.bodySmall)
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
                    Text(
                        text = "Tip: ${item.commonMistakes}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun WordComparisonCard(
    item: WordComparison,
    bookmarked: Boolean,
    audioPlayer: JapaneseAudioPlayer,
    activeAudioKey: String?,
    onToggleBookmark: () -> Unit
) {
    val explLang = LocalExplanationLanguage.current
    var expanded by remember { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .testTag("wdiff_${item.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                JlptBadge(item.jlptLevel)
                Spacer(Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${item.left} (${item.leftReading})  vs  ${item.right} (${item.rightReading})",
                        fontFamily = JapaneseFontFamily,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = item.meaningSummary.get(explLang),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        if (bookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Bookmark word comparison",
                        tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(item.nuanceExplanation.get(explLang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    GrammarInfoCallout(Icons.Default.Lightbulb, "Context & Register", "${item.contextNotes}\n${item.formalityNote}")
                    item.examples.forEachIndexed { exIdx, ex ->
                        val exKey = "wdiff_${item.id}_$exIdx"
                        val isPlaying = activeAudioKey == exKey
                        val bg by animateColorAsState(
                            if (isPlaying) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer,
                            label = "wdBg"
                        )
                        Surface(
                            color = bg,
                            shape = RoundedCornerShape(12.dp),
                            border = if (isPlaying) BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary) else null,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Column(modifier = Modifier.weight(1f)) {
                                    JapaneseReadingText(ex.furigana, romaji = ex.romaji, fontSize = 15.sp)
                                    Text(ex.translations.get(explLang), style = MaterialTheme.typography.bodySmall)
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
                    GrammarInfoCallout(Icons.Default.Warning, "Common Mistake", item.commonMistakes, isWarning = true)
                }
            }
        }
    }
}

@Composable
private fun CompareBox(title: String, body: String, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(title, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(4.dp))
            Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
        }
    }
}
