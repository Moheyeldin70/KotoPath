package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.audio.JapaneseAudioPlayer
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.ConjugationEngine
import com.example.domain.ConjugationVerb
import com.example.domain.CustomList
import com.example.domain.GrammarLesson
import com.example.domain.JlptLevel
import com.example.domain.KanjiEntry
import com.example.domain.PartOfSpeechClassifier
import com.example.domain.VocabEntry
import com.example.domain.VocabVerificationStatus
import com.example.domain.WordComparison
import com.example.ui.KotoPathViewModel
import com.example.ui.components.AudioPlayButton
import com.example.ui.components.CompactAudioPair
import com.example.ui.components.EmptyStateCard
import com.example.ui.components.JapaneseWordText
import com.example.ui.components.JlptBadge
import com.example.ui.components.PosBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalExplanationLanguage

private sealed interface DictResult {
    val rank: Int
    val jlptLevel: JlptLevel
    val key: String

    data class Vocab(val entry: VocabEntry, override val rank: Int) : DictResult {
        override val jlptLevel: JlptLevel get() = entry.jlptLevel
        override val key = "v_${entry.id}"
    }

    data class Kanji(val entry: KanjiEntry, override val rank: Int) : DictResult {
        override val jlptLevel: JlptLevel get() = entry.jlptLevel
        override val key = "k_${entry.id}"
    }

    data class Grammar(val entry: GrammarLesson, override val rank: Int) : DictResult {
        override val jlptLevel: JlptLevel get() = entry.jlptLevel
        override val key = "g_${entry.id}"
    }

    data class WordDiff(val entry: WordComparison, override val rank: Int) : DictResult {
        override val jlptLevel: JlptLevel get() = entry.jlptLevel
        override val key = "w_${entry.id}"
    }
}

@Composable
fun DictionaryScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    onNavigate: (AppRoute) -> Unit
) {
    val s = LocalAppStrings.current
    val explLang = LocalExplanationLanguage.current
    val customLists by viewModel.customLists.collectAsStateWithLifecycle()
    val vocabList by viewModel.vocabState.collectAsStateWithLifecycle()
    val kanjiList by viewModel.kanjiState.collectAsStateWithLifecycle()
    val vocabProgress by viewModel.vocabProgress.collectAsStateWithLifecycle()
    val graph by viewModel.graphState.collectAsStateWithLifecycle()
    val activeAudioKey by audioPlayer.activePlaybackKey.collectAsStateWithLifecycle()

    var tab by remember { mutableIntStateOf(0) }
    var query by remember { mutableStateOf("") }
    var levelFilter by remember { mutableStateOf<JlptLevel?>(null) }
    var showCreateListDialog by remember { mutableStateOf(false) }
    var activeList by remember { mutableStateOf<CustomList?>(null) }
    var searchHistory by remember { mutableStateOf(listOf<String>()) }
    var exploredVerb by remember { mutableStateOf<ConjugationVerb?>(null) }

    fun normalizeKana(text: String): String = buildString(text.length) {
        text.forEach { ch ->
            if (ch in '\u30A1'..'\u30F6') append((ch.code - 0x60).toChar())
            else append(ch.lowercaseChar())
        }
    }

    val (results, totalMatches) = remember(query, levelFilter, vocabList, kanjiList, viewModel.grammar, viewModel.wordComparisons) {
        val q = normalizeKana(query.trim())
        val list = mutableListOf<DictResult>()

        fun matchesAnyLang(text: com.example.domain.MultiText): Boolean =
            AppLanguage.entries.any { text.get(it).lowercase().contains(q) }

        vocabList.filter { levelFilter == null || it.jlptLevel == levelFilter }.forEach { v ->
            val wNorm = normalizeKana(v.word)
            val rNorm = normalizeKana(v.reading)
            val romNorm = v.romaji.lowercase()
            val rank = when {
                q.isEmpty() -> 5
                wNorm == q || rNorm == q || romNorm == q -> 0
                wNorm.startsWith(q) || rNorm.startsWith(q) || romNorm.startsWith(q) -> 1
                wNorm.contains(q) || rNorm.contains(q) || romNorm.contains(q) -> 2
                matchesAnyLang(v.meanings) -> 3
                PartOfSpeechClassifier.matchesSearch(v.partOfSpeech, q) -> 4
                else -> 99
            }
            if (rank < 99) list.add(DictResult.Vocab(v, rank))
        }

        kanjiList.filter { levelFilter == null || it.jlptLevel == levelFilter }.forEach { k ->
            val rank = when {
                q.isEmpty() -> 6
                k.character == q -> 0
                k.onyomi.any { normalizeKana(it).contains(q) } || k.kunyomi.any { normalizeKana(it.replace(".", "")).contains(q) } -> 2
                k.radical == q -> 2
                matchesAnyLang(k.meanings) -> 3
                else -> 99
            }
            if (rank < 99) list.add(DictResult.Kanji(k, rank))
        }

        viewModel.grammar.filter { levelFilter == null || it.jlptLevel == levelFilter }.forEach { g ->
            val rank = when {
                q.isEmpty() -> 7
                g.name.lowercase().contains(q) || g.structure.lowercase().contains(q) -> 1
                matchesAnyLang(g.meaning) -> 3
                else -> 99
            }
            if (rank < 99) list.add(DictResult.Grammar(g, rank))
        }

        viewModel.wordComparisons.filter { levelFilter == null || it.jlptLevel == levelFilter }.forEach { w ->
            val rank = when {
                q.isEmpty() -> 8
                w.left.contains(q) || w.right.contains(q) || w.leftReading.contains(q) || w.rightReading.contains(q) -> 2
                matchesAnyLang(w.meaningSummary) -> 4
                else -> 99
            }
            if (rank < 99) list.add(DictResult.WordDiff(w, rank))
        }

        val sorted = list.sortedWith(compareBy({ it.rank }, { it.jlptLevel.rank }))
        sorted.take(150) to sorted.size
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            Text(s.navDictionary, style = MaterialTheme.typography.headlineMedium)
        }

        PrimaryTabRow(selectedTabIndex = tab, containerColor = MaterialTheme.colorScheme.surface) {
            Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Search") }, modifier = Modifier.testTag("dict_tab_search"))
            Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text(s.customLists) }, modifier = Modifier.testTag("dict_tab_lists"))
        }

        if (tab == 0) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = { next ->
                        query = next
                        val trimmed = next.trim()
                        if (trimmed.length >= 2 && trimmed !in searchHistory) {
                            searchHistory = (listOf(trimmed) + searchHistory).take(6)
                        }
                    },
                    placeholder = { Text(s.searchHint) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { query = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dictionary_search_input")
                )
                if (searchHistory.isNotEmpty() && query.isBlank()) {
                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        searchHistory.forEach { prev ->
                            FilterChip(
                                selected = false,
                                onClick = { query = prev },
                                label = { Text(prev) }
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(selected = levelFilter == null, onClick = { levelFilter = null }, label = { Text(s.allLevels) })
                    JlptLevel.entries.forEach { lvl ->
                        FilterChip(
                            selected = levelFilter == lvl,
                            onClick = { levelFilter = if (levelFilter == lvl) null else lvl },
                            label = { Text(lvl.label) }
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (results.isEmpty()) {
                    item { EmptyStateCard(Icons.Default.Search, s.noItemsFound, "Try searching kanji, hiragana, romaji, or any of the 6 languages.") }
                } else {
                    item(key = "dict_match_summary") {
                        Text(
                            "Showing ${results.size} of $totalMatches matches (${vocabList.size} vocab · ${kanjiList.size} kanji)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                    }
                }
                items(results, key = { it.key }) { item ->
                    when (item) {
                        is DictResult.Vocab -> {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onNavigate(AppRoute.VOCAB) }
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            JlptBadge(item.entry.jlptLevel)
                                            PosBadge(item.entry.partOfSpeech)
                                            if (item.entry.verificationStatus == VocabVerificationStatus.PARTIAL) {
                                                Surface(
                                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                                    shape = RoundedCornerShape(6.dp)
                                                ) {
                                                    Text(
                                                        "JMdict",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                        JapaneseWordText(
                                            word = item.entry.word,
                                            reading = item.entry.reading,
                                            romaji = item.entry.romaji,
                                            annotated = item.entry.furigana,
                                            fontSize = 18.sp
                                        )
                                        Text(item.entry.meanings.get(explLang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        val conjMatch = remember(item.entry.word) {
                                            ConjugationEngine.verbs.firstOrNull { it.dictionary == item.entry.word }
                                        }
                                        val linkedKanji = remember(item.entry.id, graph) {
                                            graph.kanjiForVocab(item.entry)
                                        }
                                        if (linkedKanji.isNotEmpty() || conjMatch != null) {
                                            Row(
                                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                modifier = Modifier
                                                    .padding(top = 4.dp)
                                                    .horizontalScroll(rememberScrollState())
                                            ) {
                                                linkedKanji.forEach { k ->
                                                    Surface(
                                                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                                                        shape = RoundedCornerShape(8.dp),
                                                        modifier = Modifier
                                                            .clickable {
                                                                viewModel.focusKanji(k.id)
                                                                onNavigate(AppRoute.KANJI)
                                                            }
                                                            .testTag("dict_kanji_link_${k.id}")
                                                    ) {
                                                        Text(
                                                            k.character,
                                                            fontFamily = JapaneseFontFamily,
                                                            style = MaterialTheme.typography.labelMedium,
                                                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                        )
                                                    }
                                                }
                                                if (conjMatch != null) {
                                                    Text(
                                                        "15 Forms →",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        fontWeight = FontWeight.Bold,
                                                        color = MaterialTheme.colorScheme.primary,
                                                        modifier = Modifier
                                                            .clickable { exploredVerb = conjMatch }
                                                            .padding(horizontal = 6.dp, vertical = 4.dp)
                                                    )
                                                }
                                            }
                                        }
                                        val entryProgress = vocabProgress[item.entry.id]
                                        val isQueued = entryProgress != null && entryProgress.status != com.example.domain.SrsStatus.NEW
                                        val isKnown = entryProgress?.known == true
                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.padding(top = 4.dp)
                                        ) {
                                            TextButton(
                                                onClick = { viewModel.addToSrsQueue(item.entry.id) },
                                                enabled = !isQueued,
                                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                                modifier = Modifier.testTag("dict_add_srs_${item.entry.id}")
                                            ) {
                                                Text(
                                                    if (isQueued) "In SRS" else "+ SRS",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                            TextButton(
                                                onClick = { viewModel.markVocabAsKnown(item.entry.id) },
                                                enabled = !isKnown,
                                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp),
                                                modifier = Modifier.testTag("dict_mark_known_${item.entry.id}")
                                            ) {
                                                Text(
                                                    if (isKnown) "Known" else "Mark Known",
                                                    style = MaterialTheme.typography.labelSmall
                                                )
                                            }
                                        }
                                    }
                                    CompactAudioPair(
                                        audioPlayer = audioPlayer,
                                        text = item.entry.reading,
                                        activeKey = "dv_${item.entry.id}",
                                        isActive = activeAudioKey == "dv_${item.entry.id}",
                                        vocabId = item.entry.id
                                    )
                                }
                            }
                        }

                        is DictResult.Kanji -> {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.focusKanji(item.entry.id)
                                        onNavigate(AppRoute.KANJI)
                                    }
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text(item.entry.character, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            JlptBadge(item.entry.jlptLevel)
                                            val gradeBadge = when {
                                                !item.entry.isJoyo -> "Hyōgai"
                                                item.entry.schoolGrade == "S" -> "Jōyō · S"
                                                !item.entry.schoolGrade.isNullOrBlank() -> "Jōyō · G${item.entry.schoolGrade}"
                                                else -> "Jōyō"
                                            }
                                            Text("$gradeBadge · ${item.entry.strokeCount} strokes", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        Text(item.entry.meanings.get(explLang), style = MaterialTheme.typography.titleMedium)
                                        Text("On: ${item.entry.onyomi.joinToString(", ")}  Kun: ${item.entry.kunyomi.joinToString(", ")}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    CompactAudioPair(
                                        audioPlayer = audioPlayer,
                                        text = item.entry.kunyomi.firstOrNull()?.replace(".", "") ?: item.entry.onyomi.firstOrNull() ?: item.entry.character,
                                        activeKey = "dk_${item.entry.id}",
                                        isActive = activeAudioKey == "dk_${item.entry.id}"
                                    )
                                }
                            }
                        }

                        is DictResult.Grammar -> {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onNavigate(AppRoute.GRAMMAR) }
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            JlptBadge(item.entry.jlptLevel)
                                            Text("GRAMMAR", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                        }
                                        Text(item.entry.name, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.titleMedium)
                                        Text(item.entry.meaning.get(explLang), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    item.entry.examples.firstOrNull()?.let { ex ->
                                        CompactAudioPair(
                                            audioPlayer = audioPlayer,
                                            text = ex.japanese,
                                            activeKey = "dg_${item.entry.id}",
                                            isActive = activeAudioKey == "dg_${item.entry.id}"
                                        )
                                    }
                                }
                            }
                        }

                        is DictResult.WordDiff -> {
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onNavigate(AppRoute.GRAMMAR) }
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                            JlptBadge(item.entry.jlptLevel)
                                            Text("SIMILAR WORDS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                                        }
                                        Text("${item.entry.left} vs ${item.entry.right}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.titleMedium)
                                        Text(item.entry.meaningSummary.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    CompactAudioPair(
                                        audioPlayer = audioPlayer,
                                        text = "${item.entry.left}、${item.entry.right}",
                                        activeKey = "dw_${item.entry.id}",
                                        isActive = activeAudioKey == "dw_${item.entry.id}"
                                    )
                                }
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(24.dp)) }
            }
        } else {
            // Custom Collections tab
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Button(
                        onClick = { showCreateListDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("create_collection_button")
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Text("  New Collection")
                    }
                }
                if (customLists.isEmpty()) {
                    item {
                        EmptyStateCard(
                            Icons.Default.Add,
                            "No custom collections yet",
                            "Create themed decks (Travel, Business, JLPT N3 review) and add vocabulary cards directly from flashcards."
                        )
                    }
                }
                items(customLists, key = { it.id }) { list ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { activeList = list }
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(list.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                if (list.description.isNotBlank()) {
                                    Text(list.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text("${list.itemIds.size} items · ${list.category}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                            IconButton(onClick = { viewModel.deleteCustomList(list.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete collection", tint = MaterialTheme.colorScheme.error)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCreateListDialog) {
        var title by remember { mutableStateOf("") }
        var desc by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreateListDialog = false },
            title = { Text("New Collection") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, singleLine = true, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description (optional)") }, modifier = Modifier.fillMaxWidth())
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.createCustomList(title, desc)
                    showCreateListDialog = false
                }) { Text(s.save) }
            },
            dismissButton = {
                TextButton(onClick = { showCreateListDialog = false }) { Text(s.cancel) }
            }
        )
    }

    if (activeList != null) {
        val list = activeList!!
        val members = vocabList.filter { it.id in list.itemIds }
        AlertDialog(
            onDismissRequest = { activeList = null },
            title = { Text(list.title) },
            text = {
                if (members.isEmpty()) {
                    Text("No words added yet. Use the bookmark/list icon on any vocabulary card to add items here.")
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        members.forEach { v ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                JapaneseWordText(
                                    word = v.word,
                                    reading = v.reading,
                                    romaji = v.romaji,
                                    annotated = v.furigana,
                                    fontSize = 16.sp
                                )
                                Text("— ${v.meanings.get(explLang)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { activeList = null }) { Text("Close") }
            }
        )
    }

    if (exploredVerb != null) {
        val verb = exploredVerb!!
        val forms = remember(verb.id) { ConjugationEngine.extended15Forms(verb) }
        AlertDialog(
            onDismissRequest = { exploredVerb = null },
            modifier = Modifier.testTag("verb_explorer_dialog"),
            title = {
                Column {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            verb.dictionary,
                            fontFamily = JapaneseFontFamily,
                            style = MaterialTheme.typography.headlineSmall
                        )
                        JlptBadge(verb.jlptLevel)
                    }
                    Text(
                        "${verb.reading} · ${verb.group.shortLabel} · ${verb.meaning.get(explLang)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            text = {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(360.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(forms, key = { it.label }) { entry ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        entry.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Text(
                                        entry.value,
                                        fontFamily = JapaneseFontFamily,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (entry.note.isNotBlank()) {
                                        Text(
                                            entry.note,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                CompactAudioPair(
                                    audioPlayer = audioPlayer,
                                    text = entry.value,
                                    activeKey = "ve_${verb.id}_${entry.label}",
                                    isActive = activeAudioKey == "ve_${verb.id}_${entry.label}"
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(
                    onClick = { exploredVerb = null },
                    modifier = Modifier.testTag("verb_explorer_close_button")
                ) { Text("Close") }
            }
        )
    }
}
