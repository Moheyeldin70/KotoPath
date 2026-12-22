package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.AppLanguage
import com.example.domain.JlptLevel
import com.example.domain.NavPosition
import com.example.domain.ThemeMode
import com.example.domain.UserProfile
import com.example.ui.theme.AccentPresets
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.parseHexColor

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun OnboardingScreen(
    initialProfile: UserProfile,
    onComplete: (
        uiLang: AppLanguage,
        explLang: AppLanguage,
        level: JlptLevel,
        dailyVocab: Int,
        dailyKanji: Int,
        theme: ThemeMode,
        accentHex: String,
        navPosition: NavPosition
    ) -> Unit
) {
    val s = LocalAppStrings.current
    var step by remember { mutableIntStateOf(0) }
    var uiLang by remember { mutableStateOf(initialProfile.uiLanguage) }
    var explLang by remember { mutableStateOf(initialProfile.explanationLanguage) }
    var level by remember { mutableStateOf(initialProfile.jlptLevel) }
    var dailyVocab by remember { mutableIntStateOf(initialProfile.dailyNewVocab) }
    var dailyKanji by remember { mutableIntStateOf(initialProfile.dailyNewKanji) }
    var theme by remember { mutableStateOf(initialProfile.themeMode) }
    var accentHex by remember { mutableStateOf(initialProfile.accentHex) }
    var navPos by remember { mutableStateOf(initialProfile.navPosition) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp)
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    s.onboardingWelcome,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.weight(1f)
                )
                TextButton(
                    onClick = {
                        onComplete(uiLang, explLang, level, dailyVocab, dailyKanji, theme, accentHex, navPos)
                    },
                    modifier = Modifier.testTag("onboarding_skip_button")
                ) {
                    Text(s.skip)
                }
            }

            LinearProgressIndicator(
                progress = { (step + 1) / 3f },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(8.dp))
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(165.dp)
                    .clip(RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_onboarding_path),
                    contentDescription = "Japanese learning path illustration",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            when (step) {
                0 -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Text(s.uiLanguageLabel, style = MaterialTheme.typography.titleMedium)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                AppLanguage.entries.forEach { lang ->
                                    FilterChip(
                                        selected = uiLang == lang,
                                        onClick = { uiLang = lang },
                                        label = { Text(lang.nativeName) }
                                    )
                                }
                            }
                            Text(s.explanationLanguageLabel, style = MaterialTheme.typography.titleMedium)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                AppLanguage.entries.forEach { lang ->
                                    FilterChip(
                                        selected = explLang == lang,
                                        onClick = { explLang = lang },
                                        label = { Text(lang.nativeName) }
                                    )
                                }
                            }
                        }
                    }
                }

                1 -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Text("Starting JLPT Level", style = MaterialTheme.typography.titleMedium)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                JlptLevel.entries.forEach { jlpt ->
                                    FilterChip(
                                        selected = level == jlpt,
                                        onClick = { level = jlpt },
                                        label = { Text(jlpt.label) }
                                    )
                                }
                            }
                            Text("New vocabulary per day: $dailyVocab", style = MaterialTheme.typography.titleSmall)
                            Slider(
                                value = dailyVocab.toFloat(),
                                onValueChange = { dailyVocab = it.toInt() },
                                valueRange = 5f..50f
                            )
                            Text("New kanji per day: $dailyKanji", style = MaterialTheme.typography.titleSmall)
                            Slider(
                                value = dailyKanji.toFloat(),
                                onValueChange = { dailyKanji = it.toInt() },
                                valueRange = 1f..20f
                            )
                        }
                    }
                }

                2 -> {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            Text(s.themeLabel, style = MaterialTheme.typography.titleMedium)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                ThemeMode.entries.forEach { tm ->
                                    FilterChip(
                                        selected = theme == tm,
                                        onClick = { theme = tm },
                                        label = { Text(tm.name.lowercase().replaceFirstChar { it.uppercase() }) }
                                    )
                                }
                            }
                            Text(s.accentColorLabel, style = MaterialTheme.typography.titleMedium)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                AccentPresets.forEach { (name, hex) ->
                                    val selected = accentHex.equals(hex, ignoreCase = true)
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .clip(CircleShape)
                                            .background(parseHexColor(hex))
                                            .border(
                                                width = if (selected) 3.dp else 1.dp,
                                                color = if (selected) MaterialTheme.colorScheme.onSurface else Color.Transparent,
                                                shape = CircleShape
                                            )
                                            .clickable { accentHex = hex }
                                            .testTag("onboard_accent_$name")
                                    )
                                }
                            }
                            Text(s.navPositionLabel, style = MaterialTheme.typography.titleMedium)
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                NavPosition.entries.forEach { pos ->
                                    FilterChip(
                                        selected = navPos == pos,
                                        onClick = { navPos = pos },
                                        label = { Text(pos.name.lowercase().replaceFirstChar { it.uppercase() }) }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                if (step > 0) {
                    TextButton(
                        onClick = { step-- },
                        modifier = Modifier.weight(1f).height(52.dp)
                    ) {
                        Text("Back")
                    }
                }
                Button(
                    onClick = {
                        if (step < 2) step++
                        else onComplete(uiLang, explLang, level, dailyVocab, dailyKanji, theme, accentHex, navPos)
                    },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(2f)
                        .height(52.dp)
                        .testTag("onboarding_next_button")
                ) {
                    Text(if (step < 2) s.next else s.getStarted, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(Modifier.width(4.dp))
        }
    }
    }
}
