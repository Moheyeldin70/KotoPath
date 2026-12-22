package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.NoteAlt
import androidx.compose.material.icons.filled.PauseCircle
import androidx.compose.material.icons.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.audio.PitchAccentData
import com.example.domain.JlptLevel
import com.example.domain.ReviewRating
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
import com.example.domain.VocabEntry
import com.example.domain.VocabProgress
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioControlBar
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.FuriganaText
import com.example.ui.components.JlptBadge
import com.example.ui.components.PitchAccentChart
import com.example.ui.components.StatusPill
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VocabularyScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val progressMap by viewModel.vocabProgress.collectAsStateWithLifecycle()
    val customLists by viewModel.customLists.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()

    var modeTab by remember { mutableIntStateOf(0) } // 0 = SRS Study, 1 = Browser
    var selectedLevel by remember { mutableStateOf<JlptLevel?>(null) }
    var onlyFavorites by remember { mutableStateOf(false) }
    var statusFilter by remember { mutableStateOf<SrsStatus?>(null) }
    var showAnswer by remember { mutableStateOf(false) }
    var showMoreDetails by remember { mutableStateOf(false) }
    var noteDialogEntry by remember { mutableStateOf<VocabEntry?>(null) }
    var listDialogEntry by remember { mutableStateOf<VocabEntry?>(null) }
    var browseDetailEntry by remember { mutableStateOf<VocabEntry?>(null) }

    val filteredList = remember(selectedLevel, onlyFavorites, statusFilter, progressMap) {
        viewModel.vocab.filter { entry ->
            val p = progressMap[entry.id]
            (selectedLevel == null || entry.jlptLevel == selectedLevel) &&
                (!onlyFavorites || p?.favorite == true) &&
                (statusFilter == null || (p?.status ?: SrsStatus.NEW) == statusFilter)
        }
    }

    val studyQueue = remember(filteredList, progressMap) {
        val now = System.currentTimeMillis()
        filteredList.filter { entry ->
            val p = progressMap[entry.id]
            p == null || SrsEngine.isDue(p.status, p.dueAtMillis, now)
        }.ifEmpty { filteredList.filter { progressMap[it.id]?.status != SrsStatus.SUSPENDED } }
    }

    val currentCard = studyQueue.firstOrNull()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(10.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = modeTab == 0,
                    onClick = { modeTab = 0 },
                    shape = SegmentedButtonDefaults.itemShape(0, 2),
                    modifier = Modifier.testTag("vocab_tab_study")
                ) { Text("SRS Study (${studyQueue.size})") }
                SegmentedButton(
                    selected = modeTab == 1,
                    onClick = { modeTab = 1 },
                    shape = SegmentedButtonDefaults.itemShape(1, 2),
                    modifier = Modifier.testTag("vocab_tab_browse")
                ) { Text("Browse (${filteredList.size})") }
            }

            // JLPT Filter Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(vertical = 8.dp),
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
                FilterChip(
                    selected = onlyFavorites,
                    onClick = { onlyFavorites = !onlyFavorites },
                    label = { Text(s.favorites) }
                )
            }

            if (modeTab == 0) {
                if (currentCard == null) {
                    Spacer(Modifier.height(24.dp))
                    EmptyStateCard(
                        icon = Icons.Outlined.Style,
                        title = "Session Complete",
                        subtitle = s.noItemsFound
                    )
                } else {
                    val p = progressMap[currentCard.id] ?: VocabProgress(entryId = currentCard.id)
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            shape = RoundedCornerShape(26.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        JlptBadge(currentCard.jlptLevel)
                                        StatusPill(p.status)
                                    }
                                    Row {
                                        AudioPlayButton(onClick = { audioPlayer.speak(currentCard.word) })
                                        IconButton(onClick = { viewModel.toggleVocabFavorite(currentCard.id) }) {
                                            Icon(
                                                if (p.favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                                contentDescription = s.favorites,
                                                tint = if (p.favorite) Color(0xFFC2185B) else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }

                                Spacer(Modifier.height(8.dp))
                                if (showAnswer && profile.showFurigana) {
                                    FuriganaText(
                                        annotatedText = currentCard.furigana,
                                        showFurigana = true,
                                        fontSize = 40.sp,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                } else {
                                    Text(
                                        text = currentCard.word,
                                        fontFamily = JapaneseFontFamily,
                                        fontSize = 42.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }

                                AudioControlBar(
                                    audioPlayer = audioPlayer,
                                    text = currentCard.word,
                                    activeKey = "vword_${currentCard.id}",
                                    isActive = activeAudioKey == "vword_${currentCard.id}"
                                )

                                if (showAnswer) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        if (profile.showRomaji) {
                                            Text(
                                                "${currentCard.reading}  •  ${currentCard.romaji}",
                                                style = MaterialTheme.typography.titleSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        } else {
                                            Text(
                                                currentCard.reading,
                                                fontFamily = JapaneseFontFamily,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        AudioPlayButton(
                                            onClick = { audioPlayer.play(currentCard.reading, activeKey = "vread_${currentCard.id}") },
                                            contentDescription = "Play kana reading"
                                        )
                                    }
                                    PitchAccentData.forVocab(currentCard.id)?.let { pitch ->
                                        PitchAccentChart(pitch)
                                    }
                                }

                                if (!showAnswer) {
                                    Spacer(Modifier.height(14.dp))
                                    Button(
                                        onClick = { showAnswer = true },
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("flashcard_show_answer")
                                    ) { Text(s.showAnswer, fontWeight = FontWeight.Bold) }
                                } else {
                                    HorizontalDivider(Modifier.padding(vertical = 4.dp))
                                    Text(
                                        currentCard.meanings.get(explLang),
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        "${currentCard.partOfSpeech}  •  ${currentCard.topic}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )

                                    // Example sentence
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant,
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                            Row(
                                                Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(s.examples, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                                CompactAudioPair(
                                                    audioPlayer = audioPlayer,
                                                    text = currentCard.example.japanese,
                                                    activeKey = "vex_${currentCard.id}",
                                                    isActive = activeAudioKey == "vex_${currentCard.id}",
                                                    showRepeat = true
                                                )
                                            }
                                            FuriganaText(
                                                annotatedText = currentCard.example.furigana,
                                                showFurigana = profile.showFurigana,
                                                fontSize = 16.sp
                                            )
                                            Text(
                                                currentCard.example.translations.get(explLang),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    // Progressive Disclosure toggle
                                    TextButton(onClick = { showMoreDetails = !showMoreDetails }) {
                                        Text(if (showMoreDetails) s.hideDetails else s.showMore)
                                        Icon(
                                            if (showMoreDetails) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                            contentDescription = null
                                        )
                                    }

                                    AnimatedVisibility(visible = showMoreDetails) {
                                        Column(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            DetailRow(s.usageNote, currentCard.usageNote.get(explLang))
                                            DetailRow(s.mnemonic, currentCard.mnemonic)
                                            DetailRow(s.commonMistake, currentCard.commonMistake)
                                            if (currentCard.collocations.isNotEmpty()) {
                                                DetailRow(s.collocations, currentCard.collocations.joinToString(" • "))
                                            }
                                            if (currentCard.synonyms.isNotEmpty()) {
                                                DetailRow(s.synonyms, currentCard.synonyms.joinToString(", "))
                                            }
                                            if (currentCard.antonyms.isNotEmpty()) {
                                                DetailRow(s.antonyms, currentCard.antonyms.joinToString(", "))
                                            }
                                            // All 6 languages quick grid
                                            Surface(
                                                color = MaterialTheme.colorScheme.surfaceContainer,
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier.fillMaxWidth()
                                            ) {
                                                Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                                    Text("EN: ${currentCard.meanings.en}  |  AR: ${currentCard.meanings.ar}", style = MaterialTheme.typography.bodySmall)
                                                    Text("FR: ${currentCard.meanings.fr}  |  DE: ${currentCard.meanings.de}", style = MaterialTheme.typography.bodySmall)
                                                    Text("ES: ${currentCard.meanings.es}  |  ZH: ${currentCard.meanings.zh}", style = MaterialTheme.typography.bodySmall)
                                                }
                                            }
                                            Text(
                                                "FSRS • D: ${"%.1f".format(p.difficulty)} • S: ${"%.1f".format(p.stability)}d • Reps: ${p.reps} • Lapses: ${p.lapses}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }

                                    // Card Utility Actions
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        TextButton(onClick = { viewModel.setVocabKnown(currentCard.id, !p.known); showAnswer = false }) {
                                            Icon(Icons.Default.CheckCircle, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(if (p.known) s.markUnknown else s.markKnown)
                                        }
                                        TextButton(onClick = { noteDialogEntry = currentCard }) {
                                            Icon(Icons.Default.NoteAlt, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(s.addNote)
                                        }
                                        TextButton(onClick = { listDialogEntry = currentCard }) {
                                            Icon(Icons.Default.PlaylistAdd, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(s.customLists)
                                        }
                                        TextButton(onClick = { viewModel.setVocabSuspended(currentCard.id, true); showAnswer = false }) {
                                            Icon(Icons.Default.PauseCircle, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(s.suspend)
                                        }
                                        TextButton(onClick = { viewModel.resetVocab(currentCard.id); showAnswer = false }) {
                                            Icon(Icons.Default.Refresh, null, Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(s.resetProgress)
                                        }
                                    }
                                }
                            }
                        }

                        if (showAnswer) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                SrsRatingButton(
                                    label = s.again,
                                    interval = SrsEngine.formatIntervalPreview(p, ReviewRating.AGAIN),
                                    color = Color(0xFFD32F2F),
                                    modifier = Modifier.weight(1f).testTag("srs_again")
                                ) {
                                    viewModel.reviewVocab(currentCard.id, ReviewRating.AGAIN)
                                    showAnswer = false
                                    showMoreDetails = false
                                }
                                SrsRatingButton(
                                    label = s.hard,
                                    interval = SrsEngine.formatIntervalPreview(p, ReviewRating.HARD),
                                    color = Color(0xFFE65100),
                                    modifier = Modifier.weight(1f).testTag("srs_hard")
                                ) {
                                    viewModel.reviewVocab(currentCard.id, ReviewRating.HARD)
                                    showAnswer = false
                                    showMoreDetails = false
                                }
                                SrsRatingButton(
                                    label = s.good,
                                    interval = SrsEngine.formatIntervalPreview(p, ReviewRating.GOOD),
                                    color = LocalSuccessColor.current,
                                    modifier = Modifier.weight(1f).testTag("srs_good")
                                ) {
                                    viewModel.reviewVocab(currentCard.id, ReviewRating.GOOD)
                                    showAnswer = false
                                    showMoreDetails = false
                                }
                                SrsRatingButton(
                                    label = s.easy,
                                    interval = SrsEngine.formatIntervalPreview(p, ReviewRating.EASY),
                                    color = LocalInfoColor.current,
                                    modifier = Modifier.weight(1f).testTag("srs_easy")
                                ) {
                                    viewModel.reviewVocab(currentCard.id, ReviewRating.EASY)
                                    showAnswer = false
                                    showMoreDetails = false
                                }
                            }
                        }
                    }
                }
            } else {
                // Status Filter Row
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(selected = statusFilter == null, onClick = { statusFilter = null }, label = { Text("All States") })
                    SrsStatus.entries.forEach { st ->
                        FilterChip(
                            selected = statusFilter == st,
                            onClick = { statusFilter = if (statusFilter == st) null else st },
                            label = { Text(st.name.lowercase().replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredList, key = { it.id }) { entry ->
                        val p = progressMap[entry.id] ?: VocabProgress(entryId = entry.id)
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth().clickable { browseDetailEntry = entry }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(entry.word, fontFamily = JapaneseFontFamily, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                        Text(entry.reading, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text(entry.meanings.get(explLang), style = MaterialTheme.typography.bodyMedium)
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        JlptBadge(entry.jlptLevel)
                                        StatusPill(p.status)
                                    }
                                }
                                Row {
                                    CompactAudioPair(
                                        audioPlayer = audioPlayer,
                                        text = entry.word,
                                        activeKey = "vlist_${entry.id}",
                                        isActive = activeAudioKey == "vlist_${entry.id}"
                                    )
                                    IconButton(onClick = { viewModel.toggleVocabFavorite(entry.id) }) {
                                        Icon(
                                            if (p.favorite) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                            contentDescription = s.favorites,
                                            tint = if (p.favorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(Modifier.height(16.dp)) }
                }
            }
        }
    }

    noteDialogEntry?.let { entry ->
        val existingNote = progressMap[entry.id]?.note ?: ""
        var draft by remember(entry.id) { mutableStateOf(existingNote) }
        AlertDialog(
            onDismissRequest = { noteDialogEntry = null },
            title = { Text("${entry.word} — ${s.addNote}") },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.saveVocabNote(entry.id, draft)
                    noteDialogEntry = null
                }) { Text(s.save) }
            },
            dismissButton = {
                TextButton(onClick = { noteDialogEntry = null }) { Text(s.cancel) }
            }
        )
    }

    listDialogEntry?.let { entry ->
        var newListName by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { listDialogEntry = null },
            title = { Text("${s.customLists}: ${entry.word}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    customLists.forEach { list ->
                        OutlinedButton(
                            onClick = {
                                viewModel.addItemToList(list.id, entry.id)
                                listDialogEntry = null
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("${list.title} (${list.itemIds.size})") }
                    }
                    OutlinedTextField(
                        value = newListName,
                        onValueChange = { newListName = it },
                        label = { Text("New collection name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (newListName.isNotBlank()) {
                        viewModel.createCustomList(newListName, "")
                        newListName = ""
                    } else listDialogEntry = null
                }) { Text(if (newListName.isNotBlank()) "Create" else s.save) }
            },
            dismissButton = { TextButton(onClick = { listDialogEntry = null }) { Text(s.cancel) } }
        )
    }

    browseDetailEntry?.let { entry ->
        val p = progressMap[entry.id] ?: VocabProgress(entryId = entry.id)
        AlertDialog(
            onDismissRequest = { browseDetailEntry = null },
            title = { Text("${entry.word} (${entry.reading})", fontFamily = JapaneseFontFamily) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    AudioControlBar(
                        audioPlayer = audioPlayer,
                        text = entry.word,
                        activeKey = "vdlg_${entry.id}",
                        isActive = activeAudioKey == "vdlg_${entry.id}"
                    )
                    Text(entry.meanings.get(explLang), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    PitchAccentData.forVocab(entry.id)?.let { pitch ->
                        PitchAccentChart(pitch)
                    }
                    DetailRow(s.examples, "${entry.example.japanese}\n${entry.example.translations.get(explLang)}")
                    CompactAudioPair(
                        audioPlayer = audioPlayer,
                        text = entry.example.japanese,
                        activeKey = "vdlg_ex_${entry.id}",
                        isActive = activeAudioKey == "vdlg_ex_${entry.id}",
                        showRepeat = true
                    )
                    DetailRow(s.usageNote, entry.usageNote.get(explLang))
                    DetailRow(s.mnemonic, entry.mnemonic)
                    DetailRow(s.commonMistake, entry.commonMistake)
                    if (p.note.isNotBlank()) DetailRow(s.addNote, p.note)
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.setVocabKnown(entry.id, !p.known)
                    browseDetailEntry = null
                }) { Text(if (p.known) s.markUnknown else s.markKnown) }
            },
            dismissButton = {
                TextButton(onClick = { browseDetailEntry = null }) { Text(s.cancel) }
            }
        )
    }
}

@Composable
private fun SrsRatingButton(
    label: String,
    interval: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.White),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier.height(58.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(interval, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.88f))
        }
    }
}

@Composable
private fun DetailRow(title: String, body: String) {
    Column(Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
        Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
    }
}
