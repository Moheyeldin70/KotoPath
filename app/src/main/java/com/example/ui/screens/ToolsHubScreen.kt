package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.domain.JapaneseToolsData
import com.example.domain.JlptLevel
import com.example.ui.KotoPathViewModel
import com.example.ui.components.JlptBadge
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalExplanationLanguage
import com.example.ui.theme.LocalSuccessColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ToolsHubScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: JapaneseAudioPlayer,
    onBack: () -> Unit
) {
    BackHandler { onBack() }
    val explLang = LocalExplanationLanguage.current
    val journalEntries by viewModel.journalEntries.collectAsStateWithLifecycle()
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    var selectedTab by remember { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Icon(Icons.Default.Build, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.width(8.dp))
            Text("Learning Tools Hub", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }

        PrimaryScrollableTabRow(selectedTabIndex = selectedTab, containerColor = MaterialTheme.colorScheme.surface) {
            Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Particles") }, modifier = Modifier.testTag("tools_tab_particles"))
            Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Counters") }, modifier = Modifier.testTag("tools_tab_counters"))
            Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Builder") }, modifier = Modifier.testTag("tools_tab_builder"))
            Tab(selected = selectedTab == 3, onClick = { selectedTab = 3 }, text = { Text("Journal") }, modifier = Modifier.testTag("tools_tab_journal"))
            Tab(selected = selectedTab == 4, onClick = { selectedTab = 4 }, text = { Text("Culture") }, modifier = Modifier.testTag("tools_tab_culture"))
            Tab(selected = selectedTab == 5, onClick = { selectedTab = 5 }, text = { Text("Kana") }, modifier = Modifier.testTag("tools_tab_kana"))
        }

        when (selectedTab) {
            // ==================== TAB 0: PARTICLES ====================
            0 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(JapaneseToolsData.particles, key = { it.symbol }) { p ->
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(12.dp)) {
                                        Text(p.symbol, fontFamily = JapaneseFontFamily, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                                    }
                                    Column {
                                        Text(p.roleLabel.get(explLang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(p.romaji, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                IconButton(onClick = { audioPlayer.play(p.exampleJp, slow = false, repeat = 1, activeKey = "pt_${p.symbol}") }) {
                                    Icon(Icons.Rounded.VolumeUp, contentDescription = "Listen example", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            Text(p.explanation.get(explLang), style = MaterialTheme.typography.bodySmall)
                            Text("${p.exampleJp}  (${p.exampleReading})", fontFamily = JapaneseFontFamily, fontWeight = FontWeight.Medium)
                            Text(p.exampleTranslation.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Tip: ${p.contrastTip}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }

            // ==================== TAB 1: COUNTERS ====================
            1 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(JapaneseToolsData.counters, key = { it.kanji }) { c ->
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(12.dp)) {
                                        Text(c.kanji, fontFamily = JapaneseFontFamily, fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                                    }
                                    Column {
                                        Text("${c.reading} • Q: ${c.questionWord}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(c.usage.get(explLang), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                                IconButton(onClick = { audioPlayer.play(c.samples.joinToString("、") { it.second }, slow = true, repeat = 1, activeKey = "ct_${c.kanji}") }) {
                                    Icon(Icons.Rounded.VolumeUp, contentDescription = "Listen counter", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                c.samples.forEach { (num, read) ->
                                    Surface(
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                        shape = RoundedCornerShape(10.dp),
                                        modifier = Modifier.clickable { audioPlayer.speak(read) }
                                    ) {
                                        Text("$num ($read)", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp))
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // ==================== TAB 2: SENTENCE BUILDER ====================
            2 -> {
                var idx by remember { mutableIntStateOf(0) }
                val tpl = JapaneseToolsData.sentenceTemplates[idx % JapaneseToolsData.sentenceTemplates.size]
                val pool = remember(tpl.id) { (tpl.correctOrder + tpl.extraDistractor).shuffled() }
                val chosen = remember(tpl.id) { mutableStateListOf<String>() }
                var checked by remember(tpl.id) { mutableStateOf(false) }
                val isCorrect = chosen.toList() == tpl.correctOrder

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(22.dp)) {
                            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Text(tpl.patternName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                    JlptBadge(tpl.level)
                                }
                                Text(tpl.targetMeaning.get(explLang), style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                                Surface(
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        if (chosen.isEmpty()) "Tap tiles below to build the sentence…" else chosen.joinToString(" "),
                                        fontFamily = JapaneseFontFamily,
                                        style = MaterialTheme.typography.titleMedium,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    pool.forEach { token ->
                                        val used = token in chosen
                                        Surface(
                                            color = if (used) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.primaryContainer,
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                                            modifier = Modifier.clickable(enabled = !checked) {
                                                if (used) chosen.remove(token) else chosen.add(token)
                                            }
                                        ) {
                                            Text(token, fontFamily = JapaneseFontFamily, modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp))
                                        }
                                    }
                                }
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(onClick = { chosen.clear(); checked = false }, modifier = Modifier.weight(1f)) { Text("Reset") }
                                    Button(onClick = {
                                        checked = true
                                        audioPlayer.speak(tpl.correctOrder.joinToString(""))
                                    }, enabled = chosen.isNotEmpty(), modifier = Modifier.weight(1f)) { Text("Check") }
                                }
                                if (checked) {
                                    Surface(
                                        color = if (isCorrect) LocalSuccessColor.current.copy(alpha = 0.18f) else MaterialTheme.colorScheme.errorContainer,
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                            if (isCorrect) Icon(Icons.Default.CheckCircle, null, tint = LocalSuccessColor.current)
                                            Text(
                                                if (isCorrect) "Exact match! ${tpl.correctOrder.joinToString("")}" else "Try: ${tpl.correctOrder.joinToString("")}",
                                                fontFamily = JapaneseFontFamily
                                            )
                                        }
                                    }
                                    Button(onClick = { idx++ }, modifier = Modifier.fillMaxWidth()) { Text("Next Pattern") }
                                }
                            }
                        }
                    }
                }
            }

            // ==================== TAB 3: WRITING STUDIO & JOURNAL ====================
            3 -> {
                var title by remember { mutableStateOf("") }
                var bodyJp by remember { mutableStateOf("") }
                var note by remember { mutableStateOf("") }
                var level by remember { mutableStateOf(profile.jlptLevel) }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(20.dp)) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Japanese Writing Journal", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth().testTag("journal_title_input"))
                                OutlinedTextField(value = bodyJp, onValueChange = { bodyJp = it }, label = { Text("Japanese Paragraph") }, minLines = 3, modifier = Modifier.fillMaxWidth().testTag("journal_body_input"))
                                OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Translation / Self-note") }, modifier = Modifier.fillMaxWidth())
                                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    JlptLevel.entries.forEach { lvl ->
                                        FilterChip(selected = level == lvl, onClick = { level = lvl }, label = { Text(lvl.label) })
                                    }
                                }
                                Button(
                                    onClick = {
                                        viewModel.saveJournalEntry(title = title, bodyJapanese = bodyJp, translationNote = note, jlptLevel = level)
                                        title = ""; bodyJp = ""; note = ""
                                    },
                                    enabled = bodyJp.isNotBlank(),
                                    modifier = Modifier.fillMaxWidth().testTag("save_journal_button")
                                ) { Text("Save Journal Entry") }
                            }
                        }
                    }
                    items(journalEntries, key = { it.id }) { entry ->
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(16.dp)) {
                            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Text(entry.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        JlptBadge(entry.jlptLevel)
                                    }
                                    Row {
                                        IconButton(onClick = { audioPlayer.speak(entry.bodyJapanese) }) {
                                            Icon(Icons.Rounded.VolumeUp, contentDescription = "Read aloud", tint = MaterialTheme.colorScheme.primary)
                                        }
                                        IconButton(onClick = { viewModel.deleteJournalEntry(entry.id) }) {
                                            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                                        }
                                    }
                                }
                                Text(entry.bodyJapanese, fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.bodyMedium)
                                if (entry.translationNote.isNotBlank()) {
                                    Text(entry.translationNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }

            // ==================== TAB 4: CULTURE & ETIQUETTE ====================
            4 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(JapaneseToolsData.cultureModules, key = { it.id }) { m ->
                    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(18.dp)) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Column(Modifier.weight(1f)) {
                                    Text(m.title.get(explLang), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(m.category, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = { audioPlayer.speak(m.keyPhraseJp) }) {
                                    Icon(Icons.Rounded.VolumeUp, contentDescription = "Listen phrase", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                            Text(m.summary.get(explLang), style = MaterialTheme.typography.bodySmall)
                            Text("Tip: ${m.etiquetteTip.get(explLang)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Surface(color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f), shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                Text("${m.keyPhraseJp} — ${m.keyPhraseMeaning}", fontFamily = JapaneseFontFamily, style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(10.dp))
                            }
                        }
                    }
                }
            }

            // ==================== TAB 5: KANA REFERENCE ====================
            5 -> {
                var showKatakana by remember { mutableStateOf(false) }
                val rows = if (showKatakana) JapaneseToolsData.katakanaRows else JapaneseToolsData.hiraganaRows
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(selected = !showKatakana, onClick = { showKatakana = false }, label = { Text("Hiragana (ひらがな)") })
                            FilterChip(selected = showKatakana, onClick = { showKatakana = true }, label = { Text("Katakana (カタカナ)") })
                        }
                    }
                    items(rows, key = { it.first }) { (label, pairs) ->
                        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface), shape = RoundedCornerShape(16.dp)) {
                            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    pairs.forEach { (kana, rom) ->
                                        Surface(
                                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier.size(56.dp).clickable { audioPlayer.speak(kana) }
                                        ) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                                Text(kana, fontFamily = JapaneseFontFamily, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                                Text(rom, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
