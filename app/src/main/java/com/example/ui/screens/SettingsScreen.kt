package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Upload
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
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.JlptLevel
import com.example.domain.NavPosition
import com.example.domain.ReadingDisplayMode
import com.example.domain.SyncState
import com.example.domain.ThemeMode
import com.example.notifications.StudyReminderScheduler
import com.example.ui.KotoPathViewModel
import com.example.ui.auth.signOut
import com.example.ui.components.JapaneseReadingText
import com.example.ui.theme.AccentPresets
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalSuccessColor
import com.example.ui.theme.parseHexColor
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(
    viewModel: KotoPathViewModel,
    audioPlayer: com.example.audio.JapaneseAudioPlayer? = null,
    onRequestSignIn: () -> Unit = {},
    onSignedOut: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }
    val s = LocalAppStrings.current
    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val syncState by viewModel.syncState.collectAsStateWithLifecycle()

    var hexDraft by remember(profile.accentHex) { mutableStateOf(profile.accentHex) }
    var showDeleteConfirm by remember { mutableStateOf(false) }

    // SAF Backup & Restore launchers (zero broad storage permissions)
    val exportJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val data = viewModel.exportJson()
                    context.contentResolver.openOutputStream(uri)?.use { it.write(data.toByteArray()) }
                }.onSuccess { viewModel.showToast("JSON backup exported") }
                    .onFailure { viewModel.showToast("Export failed: ${it.localizedMessage}") }
            }
        }
    }

    val exportCsvLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("text/csv")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val data = viewModel.exportCsv()
                    context.contentResolver.openOutputStream(uri)?.use { it.write(data.toByteArray()) }
                }.onSuccess { viewModel.showToast("Vocabulary CSV exported") }
                    .onFailure { viewModel.showToast("CSV export failed: ${it.localizedMessage}") }
            }
        }
    }

    val importJsonLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: ""
                }.onSuccess { text ->
                    viewModel.importJson(text)
                        .onSuccess { count -> viewModel.showToast("Imported $count records") }
                        .onFailure { viewModel.showToast("Invalid backup JSON") }
                }.onFailure { viewModel.showToast("Could not read file") }
            }
        }
    }

    val notifPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.updateProfile { it.copy(reminderEnabled = true) }
            StudyReminderScheduler.schedule(context, true, profile.reminderHour, profile.reminderMinute)
            viewModel.showToast("Daily study reminder enabled")
        } else {
            viewModel.updateProfile { it.copy(reminderEnabled = false) }
            viewModel.showToast("Notification permission denied")
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(s.settings, style = MaterialTheme.typography.headlineMedium)
        }

        // Account & Cloud Sync
        item {
            val isArabic = profile.uiLanguage == AppLanguage.AR
            val fbUser = remember(viewModel.currentUserId) {
                com.google.firebase.Firebase.auth.currentUser
            }
            SettingsCard(title = s.accountSync) {
                if (viewModel.isGuest) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(
                            Icons.Default.CloudOff,
                            contentDescription = "Local guest mode",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                if (isArabic) "وضع الضيف (محلي فقط)" else "Guest Mode (Local only)",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                if (isArabic) "تقدمك محفوظ على هذا الجهاز. سجّل الدخول لمزامنته سحابياً عبر أجهزتك."
                                else "Your progress is saved on this device. Sign in to sync across devices.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Button(
                        onClick = onRequestSignIn,
                        modifier = Modifier.fillMaxWidth().testTag("settings_sign_in")
                    ) {
                        Text(if (isArabic) "تسجيل الدخول والمزامنة السحابية" else "Sign in to sync progress")
                    }
                    TextButton(
                        onClick = { showDeleteConfirm = true },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.testTag("settings_delete_account")
                    ) {
                        Icon(Icons.Default.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(if (isArabic) "مسح البيانات المحلية" else "Clear local data")
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Icon(
                            if (syncState == SyncState.OFFLINE || syncState == SyncState.ERROR) Icons.Default.CloudOff else Icons.Default.CloudDone,
                            contentDescription = "Cloud sync status",
                            tint = if (syncState == SyncState.SYNCED) LocalSuccessColor.current else MaterialTheme.colorScheme.primary
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(profile.displayName, style = MaterialTheme.typography.titleMedium)
                            Text(profile.email ?: "Account connected", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Text("Sync status: ${syncState.name}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    if (fbUser != null && !fbUser.isEmailVerified && !fbUser.email.isNullOrBlank()) {
                        TextButton(
                            onClick = {
                                fbUser.sendEmailVerification()
                                    .addOnSuccessListener {
                                        viewModel.showToast(
                                            if (isArabic) "تم إرسال رابط التفعيل إلى بريدك."
                                            else "Verification email sent."
                                        )
                                    }
                                    .addOnFailureListener {
                                        viewModel.showToast(
                                            it.localizedMessage ?: "Failed to send verification email"
                                        )
                                    }
                            },
                            modifier = Modifier.testTag("settings_verify_email")
                        ) {
                            Text(if (isArabic) "إرسال رابط تأكيد البريد الإلكتروني" else "Send email verification link")
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = { viewModel.syncNow() },
                            modifier = Modifier.weight(1f).testTag("settings_sync_now")
                        ) {
                            Icon(Icons.Default.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(s.syncNow)
                        }
                        OutlinedButton(
                            onClick = { signOut(credentialManager, scope) { onSignedOut() } },
                            modifier = Modifier.weight(1f).testTag("settings_sign_out")
                        ) {
                            Icon(Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(s.signOut)
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(s.emailProviderNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    TextButton(
                        onClick = { showDeleteConfirm = true },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.testTag("settings_delete_account")
                    ) {
                        Icon(Icons.Default.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(s.deleteAccount)
                    }
                }
            }
        }

        // Languages
        item {
            SettingsCard(title = "${s.uiLanguageLabel} & ${s.explanationLanguageLabel}") {
                Text(s.uiLanguageLabel, style = MaterialTheme.typography.labelLarge)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppLanguage.entries.forEach { lang ->
                        FilterChip(
                            selected = profile.uiLanguage == lang,
                            onClick = { viewModel.updateProfile { it.copy(uiLanguage = lang) } },
                            label = { Text(lang.nativeName) },
                            modifier = Modifier.testTag("ui_lang_${lang.code}")
                        )
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(s.explanationLanguageLabel, style = MaterialTheme.typography.labelLarge)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AppLanguage.entries.forEach { lang ->
                        FilterChip(
                            selected = profile.explanationLanguage == lang,
                            onClick = { viewModel.updateProfile { it.copy(explanationLanguage = lang) } },
                            label = { Text(lang.nativeName) },
                            modifier = Modifier.testTag("expl_lang_${lang.code}")
                        )
                    }
                }
            }
        }

        // Theme & Dynamic Custom Accent Color
        item {
            SettingsCard(title = "${s.themeLabel} & ${s.accentColorLabel}") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ThemeMode.entries.forEach { mode ->
                        FilterChip(
                            selected = profile.themeMode == mode,
                            onClick = { viewModel.updateProfile { it.copy(themeMode = mode) } },
                            label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) },
                            modifier = Modifier.testTag("theme_${mode.name.lowercase()}")
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Default.Palette, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(s.accentColorLabel, style = MaterialTheme.typography.labelLarge)
                }
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()).padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AccentPresets.forEach { (name, hex) ->
                        val c = parseHexColor(hex)
                        val selected = profile.accentHex.equals(hex, ignoreCase = true)
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(c)
                                .border(
                                    width = if (selected) 3.dp else 1.dp,
                                    color = if (selected) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                                    shape = CircleShape
                                )
                                .clickable {
                                    hexDraft = hex
                                    viewModel.updateProfile { it.copy(accentHex = hex) }
                                }
                                .testTag("accent_${name.lowercase()}")
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = hexDraft,
                        onValueChange = { if (it.length <= 7) hexDraft = it.uppercase() },
                        label = { Text(s.customHexLabel) },
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("custom_hex_input")
                    )
                    Button(
                        onClick = {
                            val clean = hexDraft.trim().removePrefix("#")
                            if (clean.matches(Regex("[0-9A-Fa-f]{6}"))) {
                                viewModel.updateProfile { it.copy(accentHex = "#${clean.uppercase()}") }
                            } else {
                                viewModel.showToast("Enter a 6-digit hex code like #FF6500")
                            }
                        }
                    ) { Text("Apply") }
                    IconButton(onClick = {
                        hexDraft = "#FF6500"
                        viewModel.updateProfile { it.copy(accentHex = "#FF6500") }
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = s.resetDefault)
                    }
                }
            }
        }

        // Navigation Position & Startup Destination
        item {
            SettingsCard(title = s.navPositionLabel) {
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    NavPosition.entries.forEach { pos ->
                        FilterChip(
                            selected = profile.navPosition == pos,
                            onClick = { viewModel.updateProfile { it.copy(navPosition = pos) } },
                            label = { Text(pos.name.lowercase().replaceFirstChar { it.uppercase() }) },
                            modifier = Modifier.testTag("nav_pos_${pos.name.lowercase()}")
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Text(s.startPageLabel, style = MaterialTheme.typography.labelLarge)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(AppRoute.DASHBOARD, AppRoute.VOCAB, AppRoute.KANJI, AppRoute.GRAMMAR, AppRoute.DICTIONARY, AppRoute.READING, AppRoute.QUIZ).forEach { r ->
                        FilterChip(
                            selected = profile.startDestination == r,
                            onClick = { viewModel.updateProfile { it.copy(startDestination = r) } },
                            label = { Text(r.name.lowercase().replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(s.continueLastPage, style = MaterialTheme.typography.bodyMedium)
                    Switch(
                        checked = profile.continueLastPage,
                        onCheckedChange = { checked -> viewModel.updateProfile { it.copy(continueLastPage = checked) } }
                    )
                }
            }
        }

        // JLPT Level & Daily Targets
        item {
            SettingsCard(title = s.dailyTargetsLabel) {
                Text("Active JLPT Level", style = MaterialTheme.typography.labelLarge)
                Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    JlptLevel.entries.forEach { lvl ->
                        FilterChip(
                            selected = profile.jlptLevel == lvl,
                            onClick = { viewModel.updateProfile { it.copy(jlptLevel = lvl) } },
                            label = { Text(lvl.label) }
                        )
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text("New vocabulary / day: ${profile.dailyNewVocab}", style = MaterialTheme.typography.bodyMedium)
                Slider(
                    value = profile.dailyNewVocab.toFloat(),
                    onValueChange = { v -> viewModel.updateProfile { it.copy(dailyNewVocab = v.roundToInt()) } },
                    valueRange = 5f..40f
                )
                Text("Daily reviews cap: ${profile.dailyReviews}", style = MaterialTheme.typography.bodyMedium)
                Slider(
                    value = profile.dailyReviews.toFloat(),
                    onValueChange = { v -> viewModel.updateProfile { it.copy(dailyReviews = v.roundToInt()) } },
                    valueRange = 20f..200f
                )
                Text("New kanji / day: ${profile.dailyNewKanji}", style = MaterialTheme.typography.bodyMedium)
                Slider(
                    value = profile.dailyNewKanji.toFloat(),
                    onValueChange = { v -> viewModel.updateProfile { it.copy(dailyNewKanji = v.roundToInt()) } },
                    valueRange = 1f..15f
                )
            }
        }

        // Dedicated Japanese Reading Display section
        item {
            val isArabic = LocalAppLanguage.current == AppLanguage.AR
            SettingsCard(
                title = if (isArabic) "عرض القراءة اليابانية" else "Japanese Reading Display"
            ) {
                Text(
                    text = if (isArabic) {
                        "تطبيق فوري على المفردات والكانجي والقواعد والقراءة والاختبارات والقاموس."
                    } else {
                        "Applies immediately across Vocabulary, Kanji, Grammar, Dictionary, Reading, Flashcards, Quizzes, and Pronunciation."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                ReadingDisplayMode.entries.forEach { mode ->
                    val selected = profile.readingDisplayMode == mode
                    val title = if (isArabic) mode.labelAr else mode.labelEn
                    val subtitle = when (mode) {
                        ReadingDisplayMode.FURIGANA_ONLY -> if (isArabic) "موصى به (الافتراضي) — قراءة فوق الكانجي" else "Default · Recommended — readings above kanji"
                        ReadingDisplayMode.ROMAJI_ONLY -> if (isArabic) "نسخ هيبورن اللاتيني أسفل الجملة فقط" else "Revised Hepburn romanization below Japanese only"
                        ReadingDisplayMode.BOTH -> if (isArabic) "عرض الفوريغانا والروماجي معاً" else "Shows Furigana above kanji and Hepburn below"
                        ReadingDisplayMode.NEITHER -> if (isArabic) "النص الياباني فقط للتدريب المتقدم" else "Pure Japanese only for immersion practice"
                    }
                    Surface(
                        color = if (selected) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.setReadingDisplayMode(mode) }
                            .testTag("reading_mode_${mode.name.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selected,
                                onClick = { viewModel.setReadingDisplayMode(mode) }
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = subtitle,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("reading_mode_preview")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isArabic) "معاينة مباشرة" else "Live Preview",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        JapaneseReadingText(
                            annotatedText = "毎朝[まいあさ]パンを食[た]べます。",
                            mode = profile.readingDisplayMode,
                            fontSize = 18.sp
                        )
                        Text(
                            text = if (isArabic) "أتناول الخبز كل صباح." else "I eat bread every morning.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Accessibility preferences
        item {
            SettingsCard(title = s.accessibilityLabel) {
                ToggleRow("Reduced motion", profile.reducedMotion) { v -> viewModel.updateProfile { it.copy(reducedMotion = v) } }
                Text("Text scale: ${(profile.fontScale * 100).roundToInt()}%", style = MaterialTheme.typography.bodyMedium)
                Slider(
                    value = profile.fontScale,
                    onValueChange = { v -> viewModel.updateProfile { it.copy(fontScale = v) } },
                    valueRange = 0.85f..1.3f
                )
            }
        }

        // 100% Human-Recorded Audio & Offline JLPT Packs
        if (audioPlayer != null) {
            item {
                val stats by audioPlayer.audioStats.collectAsStateWithLifecycle()
                val sources by audioPlayer.audioSources.collectAsStateWithLifecycle()
                val dlState by audioPlayer.repository.downloadState.collectAsStateWithLifecycle()
                val packCounts by audioPlayer.repository.downloadedPackCounts.collectAsStateWithLifecycle()
                val packBytes by audioPlayer.repository.downloadedPackBytes.collectAsStateWithLifecycle()
                val speechRate by audioPlayer.speechRate.collectAsStateWithLifecycle()
                val cacheCount by audioPlayer.cachedClipCount.collectAsStateWithLifecycle()
                val cacheBytes by audioPlayer.cacheSizeBytes.collectAsStateWithLifecycle()
                val cacheMb = "%.1f".format(cacheBytes / (1024.0 * 1024.0))

                SettingsCard(title = "Human Audio & Offline Packs") {
                    Text(
                        "100% natural native-speaker recordings — zero synthetic TTS fallback.",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (stats.totalVocab > 0) {
                        val pct = "%.1f".format(stats.vocabWithHumanAudio * 100.0 / stats.totalVocab)
                        Text(
                            "Verified coverage: ${stats.vocabWithHumanAudio} / ${stats.totalVocab} vocab ($pct%) · ${stats.vocabWithoutHumanAudio} unavailable · ${stats.joyoWithExampleVocabAudio} / ${stats.joyoTotal} Jōyō · ${stats.vocabSentencesWithHumanAudio} sentences · ${stats.distinctSpeakers} speakers",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    ToggleRow(
                        label = "Offline-only audio mode",
                        checked = profile.audioOfflineOnly,
                        onCheckedChange = { checked ->
                            audioPlayer.setOfflineOnly(checked)
                            viewModel.updateProfile { it.copy(audioOfflineOnly = checked) }
                        }
                    )
                    Text("Playback speed: ${"%.2f".format(speechRate)}×", style = MaterialTheme.typography.bodyMedium)
                    Slider(
                        value = speechRate,
                        onValueChange = { audioPlayer.setRate(it) },
                        valueRange = 0.6f..1.4f
                    )
                    Text("Downloadable JLPT Audio Packs (on demand)", style = MaterialTheme.typography.labelLarge)
                    JlptLevel.entries.forEach { lvl ->
                        val avail = stats.byLevelMatched[lvl] ?: 0
                        val dlCount = packCounts[lvl] ?: 0
                        val dlMb = "%.1f".format((packBytes[lvl] ?: 0L) / (1024.0 * 1024.0))
                        val estMb = "%.1f".format((stats.byLevelEstimatedBytes[lvl] ?: 0L) / (1024.0 * 1024.0))
                        val isActive = dlState.activeLevel == lvl
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text("${lvl.label} Pack · $dlCount / $avail clips", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                Text(
                                    if (isActive) "Downloading ${dlState.downloadedCount}/${dlState.totalCount}…"
                                    else if (dlCount > 0) "Downloaded ($dlMb MB)"
                                    else "Est. ~$estMb MB",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isActive) {
                                TextButton(onClick = { audioPlayer.repository.cancelDownload() }) { Text("Cancel") }
                            } else if (dlCount >= avail && avail > 0) {
                                TextButton(onClick = { audioPlayer.repository.deleteOfflinePack(lvl) }) { Text("Delete") }
                            } else {
                                OutlinedButton(
                                    enabled = avail > 0 && dlState.activeLevel == null,
                                    onClick = { audioPlayer.repository.startOfflinePackDownload(lvl) }
                                ) { Text("Download") }
                            }
                        }
                    }
                    dlState.lastError?.let { err ->
                        Text(err, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.error)
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Stream cache: $cacheCount clips ($cacheMb MB)", style = MaterialTheme.typography.bodySmall)
                        OutlinedButton(onClick = {
                            audioPlayer.clearAudioCache()
                            viewModel.showToast("Audio stream cache cleared")
                        }) { Text("Clear Cache") }
                    }
                    if (sources.isNotEmpty()) {
                        HorizontalDivider(Modifier.padding(vertical = 4.dp))
                        Text("Credited Audio Sources", style = MaterialTheme.typography.labelMedium)
                        sources.forEach { src ->
                            Text(
                                "• ${src.name} (${src.license})",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Study Reminders
        item {
            SettingsCard(title = s.remindersLabel) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Daily reminder", style = MaterialTheme.typography.bodyMedium)
                    }
                    Switch(
                        checked = profile.reminderEnabled,
                        onCheckedChange = { enable ->
                            if (!enable) {
                                viewModel.updateProfile { it.copy(reminderEnabled = false) }
                                StudyReminderScheduler.schedule(context, false, profile.reminderHour, profile.reminderMinute)
                            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                            ) {
                                notifPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                            } else {
                                viewModel.updateProfile { it.copy(reminderEnabled = true) }
                                StudyReminderScheduler.schedule(context, true, profile.reminderHour, profile.reminderMinute)
                            }
                        }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        String.format("Time: %02d:%02d", profile.reminderHour, profile.reminderMinute),
                        style = MaterialTheme.typography.titleSmall
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        OutlinedButton(onClick = {
                            val h = (profile.reminderHour + 23) % 24
                            viewModel.updateProfile { it.copy(reminderHour = h) }
                            if (profile.reminderEnabled) StudyReminderScheduler.schedule(context, true, h, profile.reminderMinute)
                        }) { Text("-1h") }
                        OutlinedButton(onClick = {
                            val h = (profile.reminderHour + 1) % 24
                            viewModel.updateProfile { it.copy(reminderHour = h) }
                            if (profile.reminderEnabled) StudyReminderScheduler.schedule(context, true, h, profile.reminderMinute)
                        }) { Text("+1h") }
                    }
                }
            }
        }

        // Backup & Export (SAF)
        item {
            SettingsCard(title = s.backupExportLabel) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = { exportJsonLauncher.launch("kotopath_backup.json") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(s.exportJson, maxLines = 1)
                    }
                    OutlinedButton(
                        onClick = { importJsonLauncher.launch(arrayOf("application/json", "*/*")) },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Upload, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(s.importJson, maxLines = 1)
                    }
                }
                Spacer(Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { exportCsvLauncher.launch("kotopath_vocab.csv") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(s.exportCsv)
                }
            }
        }

        // Collapsible Official FSRS-6 Scheduler & Optimizer Settings
        item {
            var expanded by remember { mutableStateOf(false) }
            val optOutcome by viewModel.optimizationOutcome.collectAsStateWithLifecycle()
            val isOptimizing by viewModel.isOptimizing.collectAsStateWithLifecycle()
            val reviewLogs by viewModel.reviewLogs.collectAsStateWithLifecycle()
            val enabledTracks = remember(profile.enabledTracksCsv) { profile.toSrsConfig().enabledTracks }

            SettingsCard(title = "FSRS-6 Scheduler & Optimizer") {
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded }.testTag("toggle_advanced_fsrs"),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        if (expanded) "Hide FSRS-6 parameters" else "Retention ${(profile.desiredRetention * 100).roundToInt()}% · ${profile.fsrsWeightsVersion} · ${enabledTracks.size} tracks",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(if (expanded) "▲" else "▼", color = MaterialTheme.colorScheme.primary)
                }
                if (expanded) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Engine: Official FSRS-6 (${com.example.domain.SrsEngine.LIBRARY_COORDINATE}, 21 parameters)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    ToggleRow(
                        label = "Recovery Mode (reduce new cards on backlog)",
                        checked = profile.recoveryModeEnabled,
                        onCheckedChange = { checked -> viewModel.updateProfile { it.copy(recoveryModeEnabled = checked) } }
                    )
                    ToggleRow(
                        label = "Interval fuzzing (prevent review clumping)",
                        checked = profile.enableFuzzing,
                        onCheckedChange = { checked -> viewModel.updateProfile { it.copy(enableFuzzing = checked) } }
                    )
                    Text("Desired Retention: ${(profile.desiredRetention * 100).roundToInt()}%", style = MaterialTheme.typography.labelLarge)
                    Text(
                        "Higher retention increases daily reviews; lower retention gives longer intervals.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Slider(
                        value = profile.desiredRetention.toFloat(),
                        onValueChange = { v -> viewModel.updateProfile { it.copy(desiredRetention = v.toDouble()) } },
                        valueRange = 0.70f..0.97f
                    )
                    Text("Enabled Learning Tracks", style = MaterialTheme.typography.labelLarge)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        com.example.domain.SrsTrack.entries.forEach { track ->
                            val selected = track in enabledTracks
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    val next = if (selected && enabledTracks.size > 1) enabledTracks - track else enabledTracks + track
                                    viewModel.updateProfile { it.copy(enabledTracksCsv = next.joinToString(",") { t -> t.name }) }
                                },
                                label = { Text(track.labelEn.substringBefore(" ")) }
                            )
                        }
                    }
                    Text("Daily New Quotas", style = MaterialTheme.typography.labelLarge)
                    Text("Grammar: ${profile.dailyNewGrammar} · Expressions: ${profile.dailyNewExpressions}", style = MaterialTheme.typography.bodySmall)
                    Slider(
                        value = profile.dailyNewGrammar.toFloat(),
                        onValueChange = { v -> viewModel.updateProfile { it.copy(dailyNewGrammar = v.roundToInt()) } },
                        valueRange = 0f..20f
                    )
                    Text("Max Reviews / Day: ${profile.maxReviewsPerDay}", style = MaterialTheme.typography.labelLarge)
                    Slider(
                        value = profile.maxReviewsPerDay.toFloat(),
                        onValueChange = { v -> viewModel.updateProfile { it.copy(maxReviewsPerDay = v.roundToInt()) } },
                        valueRange = 20f..500f
                    )
                    Text("Study Days", style = MaterialTheme.typography.labelLarge)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        listOf("M", "T", "W", "T", "F", "S", "S").forEachIndexed { idx, dLabel ->
                            val bit = 1 shl idx
                            val active = (profile.studyDaysMask and bit) != 0
                            FilterChip(
                                selected = active,
                                onClick = {
                                    val nextMask = if (active) profile.studyDaysMask and bit.inv() else profile.studyDaysMask or bit
                                    if (nextMask != 0) viewModel.updateProfile { it.copy(studyDaysMask = nextMask) }
                                },
                                label = { Text(dLabel) }
                            )
                        }
                    }
                    Text("New Card Order", style = MaterialTheme.typography.labelLarge)
                    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("SEQUENTIAL", "RANDOM", "DIFFICULTY_ASC").forEach { ord ->
                            FilterChip(
                                selected = profile.newCardOrder == ord,
                                onClick = { viewModel.updateProfile { it.copy(newCardOrder = ord) } },
                                label = { Text(ord.replace("_", " ")) }
                            )
                        }
                    }
                    HorizontalDivider(Modifier.padding(vertical = 6.dp))
                    Text("Parameter Optimizer (Opt-in)", style = MaterialTheme.typography.labelLarge)
                    Text(
                        "Review logs available: ${reviewLogs.size} (min ${com.example.domain.FsrsOptimizer.MIN_REVIEW_LOGS} required). Weights are never auto-applied.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            enabled = !isOptimizing,
                            onClick = { viewModel.runFsrsOptimization() },
                            modifier = Modifier.testTag("fsrs_optimize_button")
                        ) { Text(if (isOptimizing) "Optimizing…" else "Optimize FSRS-6") }
                        if (profile.previousFsrsWeightsCsv.isNotBlank()) {
                            OutlinedButton(onClick = { viewModel.restorePreviousWeights() }) { Text("Revert") }
                        }
                        TextButton(onClick = { viewModel.restoreDefaultWeights() }) { Text("Defaults") }
                    }
                    optOutcome?.let { out ->
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(out.message, style = MaterialTheme.typography.bodySmall)
                                if (out.succeeded && out.improved) {
                                    Text(
                                        "LogLoss: ${"%.4f".format(out.logLossBefore)} → ${"%.4f".format(out.logLossAfter)} · Brier: ${"%.4f".format(out.brierBefore)} → ${"%.4f".format(out.brierAfter)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(onClick = { viewModel.applyOptimizedWeights() }) { Text("Apply Weights") }
                                        TextButton(onClick = { viewModel.clearOptimizationPreview() }) { Text("Dismiss") }
                                    }
                                }
                            }
                        }
                    }
                    Text("Learning Steps: ${profile.learningStepsCsv} min · Relearning: ${profile.relearningStepsCsv} min · Max Interval: ${profile.maxIntervalDays}d", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        // Curriculum & Open-Data Attribution
        item {
            val vocabList by viewModel.vocabState.collectAsStateWithLifecycle()
            val kanjiList by viewModel.kanjiState.collectAsStateWithLifecycle()
            val joyoCount = remember(kanjiList) { kanjiList.count { it.isJoyo } }
            val verifiedCount = remember(vocabList) {
                vocabList.count { it.verificationStatus == com.example.domain.VocabVerificationStatus.VERIFIED }
            }
            SettingsCard(title = "Curriculum & Open-Data Licenses") {
                Text(
                    "Vocabulary: ${vocabList.size} entries ($verifiedCount full 6-lang · ${vocabList.size - verifiedCount} JMdict partial)",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    "Kanji: ${kanjiList.size} unique ($joyoCount / 2,136 official Jōyō · ${kanjiList.size - joyoCount} Hyōgai)",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    "• EDRDG (JMdict 3.6.2, KANJIDIC2, KRADFILE, Tanaka Corpus): CC BY-SA 4.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "• open-dict-data/wikidict-ja (AR/ZH glosses): CC0 1.0 Public Domain",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "• Official Jōyō Kanji table (常用漢字表): MEXT (Japan). JLPT tags on expanded items are estimated.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "• Human Audio: Tofugu/WaniKani (CC BY-SA 4.0), Wikimedia Commons Lingua Libre (CC BY 4.0 / CC BY-SA 4.0), Tatoeba Audio Corpus (CC BY 2.0 FR).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "• SRS Engine: open-spaced-repetition/java-fsrs (MIT License, official FSRS-6).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Transparency Note
        item {
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = s.curriculumNotice,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }

    if (showDeleteConfirm) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text(if (viewModel.isGuest) "Clear local data?" else "Delete account data?") },
            text = {
                Text(
                    if (viewModel.isGuest) {
                        "This clears all your KotoPath progress, SRS history, notes, bookmarks, and collections saved on this device."
                    } else {
                        "This clears all your KotoPath progress, SRS history, notes, bookmarks, and collections locally and in Cloud Firestore, then signs you out."
                    }
                )
            },
            confirmButton = {
                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    onClick = {
                        showDeleteConfirm = false
                        scope.launch {
                            viewModel.deleteAccountData()
                            if (viewModel.isGuest) {
                                viewModel.showToast("Local data cleared")
                            } else {
                                signOut(credentialManager, scope) { onSignedOut() }
                            }
                        }
                    }
                ) { Text(if (viewModel.isGuest) "Clear Data" else "Delete & Sign Out") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) { Text(s.cancel) }
            }
        )
    }
}

@Composable
private fun SettingsCard(title: String, content: @Composable () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
