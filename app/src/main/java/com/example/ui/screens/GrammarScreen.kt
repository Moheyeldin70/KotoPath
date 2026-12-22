package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CompareArrows
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.BookmarkBorder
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
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.domain.BookmarkKind
import com.example.domain.GrammarComparison
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel
import com.example.domain.WordComparison
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioPlayButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.animateColorAsState
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.FuriganaText
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor

@Composable
fun GrammarScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    initialTab: Int = 0
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val grammarProgress by viewModel.grammarProgress.collectAsStateWithLifecycle()
    val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()

    var selectedTab by remember { mutableIntStateOf(initialTab) }
    var levelFilter by remember { mutableStateOf<JlptLevel?>(null) }

    val filteredLessons = remember(viewModel.grammar, levelFilter) {
        viewModel.grammar.filter { levelFilter == null || it.jlptLevel == levelFilter }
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
                text = "${viewModel.grammar.size} ${s.grammarLessons} · ${viewModel.grammarComparisons.size} ${s.grammarDiffs} · ${viewModel.wordComparisons.size} ${s.similarWords}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        PrimaryTabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text(s.grammarLessons, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_lessons")
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text(s.grammarDiffs, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_diffs")
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text(s.similarWords, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                modifier = Modifier.testTag("grammar_tab_similar")
            )
        }

        // Level filter strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp),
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

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (selectedTab) {
                0 -> items(filteredLessons, key = { it.id }) { lesson ->
                    val progress = grammarProgress[lesson.id]
                    GrammarLessonCard(
                        lesson = lesson,
                        completed = progress?.completed == true,
                        favorite = progress?.favorite == true,
                        savedNote = progress?.note ?: "",
                        showFurigana = profile.showFurigana,
                        showRomaji = profile.showRomaji,
                        audioPlayer = audioPlayer,
                        activeAudioKey = activeAudioKey,
                        onToggleCompleted = { viewModel.toggleGrammarCompleted(lesson.id) },
                        onToggleFavorite = { viewModel.toggleGrammarFavorite(lesson.id) },
                        onSaveNote = { viewModel.saveGrammarNote(lesson.id, it) }
                    )
                }

                1 -> items(filteredGrammarDiffs, key = { it.id }) { diff ->
                    GrammarComparisonCard(
                        item = diff,
                        bookmarked = diff.id in bookmarkedGrammarDiffIds,
                        showFurigana = profile.showFurigana,
                        showRomaji = profile.showRomaji,
                        audioPlayer = audioPlayer,
                        activeAudioKey = activeAudioKey,
                        onToggleBookmark = { viewModel.toggleBookmark(diff.id, BookmarkKind.GRAMMAR_DIFF) }
                    )
                }

                2 -> items(filteredWordDiffs, key = { it.id }) { diff ->
                    WordComparisonCard(
                        item = diff,
                        bookmarked = diff.id in bookmarkedWordDiffIds,
                        showFurigana = profile.showFurigana,
                        showRomaji = profile.showRomaji,
                        audioPlayer = audioPlayer,
                        activeAudioKey = activeAudioKey,
                        onToggleBookmark = { viewModel.toggleBookmark(diff.id, BookmarkKind.WORD_DIFF) }
                    )
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun GrammarLessonCard(
    lesson: GrammarLesson,
    completed: Boolean,
    favorite: Boolean,
    savedNote: String,
    showFurigana: Boolean,
    showRomaji: Boolean,
    audioPlayer: JapaneseAudioPlayer,
    activeAudioKey: String?,
    onToggleCompleted: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSaveNote: (String) -> Unit
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    var expanded by remember { mutableStateOf(false) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var noteDraft by remember(savedNote) { mutableStateOf(savedNote) }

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
                    .clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        JlptBadge(lesson.jlptLevel)
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                lesson.topic,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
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
                IconButton(onClick = onToggleCompleted) {
                    Icon(
                        if (completed) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = "Mark lesson complete",
                        tint = if (completed) LocalSuccessColor.current else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Structure pill always visible
            Spacer(Modifier.height(8.dp))
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = lesson.structure,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(
                    modifier = Modifier.padding(top = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = lesson.explanation.get(explLang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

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

                    // Conjugation Table
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                "Conjugation & Register",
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

                    // Examples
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
                                Column(modifier = Modifier.weight(1f)) {
                                    FuriganaText(ex.furigana, showFurigana = showFurigana, fontSize = 16.sp)
                                    if (showRomaji) {
                                        Text(ex.romaji, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text(ex.translations.get(explLang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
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

                    // Usage, Mistake, Tip
                    InfoCallout(Icons.Default.Lightbulb, s.mnemonic, lesson.memoryTip)
                    InfoCallout(Icons.Default.Warning, s.commonMistake, lesson.commonMistakes, isWarning = true)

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
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)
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
                            onClick = onToggleCompleted,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(if (completed) "Completed" else "Mark Complete")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GrammarComparisonCard(
    item: GrammarComparison,
    bookmarked: Boolean,
    showFurigana: Boolean,
    showRomaji: Boolean,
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
                    InfoCallout(Icons.Default.Lightbulb, "When interchangeable", item.interchangeable)
                    InfoCallout(Icons.Default.Warning, "Not interchangeable", item.notInterchangeable, isWarning = true)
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
                                    FuriganaText(ex.furigana, showFurigana = showFurigana, fontSize = 15.sp)
                                    if (showRomaji) {
                                        Text(ex.romaji, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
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
    showFurigana: Boolean,
    showRomaji: Boolean,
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
                    InfoCallout(Icons.Default.Lightbulb, "Context & Register", "${item.contextNotes}\n${item.formalityNote}")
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
                                    FuriganaText(ex.furigana, showFurigana = showFurigana, fontSize = 15.sp)
                                    if (showRomaji) {
                                        Text(ex.romaji, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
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
                    InfoCallout(Icons.Default.Warning, "Common Mistake", item.commonMistakes, isWarning = true)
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

@Composable
private fun InfoCallout(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    text: String,
    isWarning: Boolean = false
) {
    val bg = if (isWarning) MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f) else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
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
