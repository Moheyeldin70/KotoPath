package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.domain.AppRoute
import com.example.domain.HepburnRomanizer
import com.example.domain.JlptLevel
import com.example.domain.NavPosition
import com.example.domain.PartOfSpeechCategory
import com.example.domain.PartOfSpeechClassifier
import com.example.domain.ReadingDisplayMode
import com.example.domain.SrsStatus
import com.example.ui.theme.JapaneseFontFamily
import com.example.ui.theme.LocalAppLanguage
import com.example.ui.theme.LocalAppStrings
import com.example.ui.theme.LocalInfoColor
import com.example.ui.theme.LocalReadingDisplayMode
import com.example.ui.theme.LocalSuccessColor

/**
 * Parses annotated furigana strings like "毎朝[まいあさ]パンを食[た]べます"
 * and renders crisp ruby text stacked neatly above kanji when enabled, wrapping cleanly across lines.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FuriganaText(
    annotatedText: String,
    showFurigana: Boolean,
    fontSize: TextUnit = 18.sp,
    color: Color = MaterialTheme.colorScheme.onSurface,
    furiganaColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    modifier: Modifier = Modifier
) {
    val tokens = HepburnRomanizer.parseRubyTokens(annotatedText)
    FlowRow(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(2.dp),
        horizontalArrangement = Arrangement.Start
    ) {
        tokens.forEach { token ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.align(Alignment.Bottom)
            ) {
                if (showFurigana && token.ruby != null) {
                    Text(
                        text = token.ruby,
                        fontFamily = JapaneseFontFamily,
                        fontSize = (fontSize.value * 0.48f).coerceAtLeast(9f).sp,
                        lineHeight = (fontSize.value * 0.56f).coerceAtLeast(11f).sp,
                        color = furiganaColor,
                        maxLines = 1
                    )
                }
                Text(
                    text = token.base,
                    fontFamily = JapaneseFontFamily,
                    fontSize = fontSize,
                    lineHeight = (fontSize.value * 1.28f).sp,
                    color = color,
                    fontWeight = if (token.ruby != null) FontWeight.Medium else FontWeight.Normal,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Global reading-display aware Japanese text renderer.
 * Reads [LocalReadingDisplayMode] by default so changing the setting updates every screen instantly.
 * Japanese stays visually primary; Furigana sits neatly above kanji; Revised Hepburn romaji sits underneath.
 * Study/Reading sessions may pass [overrideFurigana] to toggle furigana locally without mutating global settings.
 */
@Composable
fun JapaneseReadingText(
    annotatedText: String,
    romaji: String? = null,
    mode: ReadingDisplayMode = LocalReadingDisplayMode.current,
    overrideFurigana: Boolean? = null,
    fontSize: TextUnit = 18.sp,
    color: Color = MaterialTheme.colorScheme.onSurface,
    furiganaColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    romajiColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    modifier: Modifier = Modifier
) {
    val showFuri = overrideFurigana ?: mode.showsFurigana
    val showRomaji = mode.showsRomaji
    val resolvedRomaji = if (showRomaji) {
        romaji?.takeIf { it.isNotBlank() } ?: HepburnRomanizer.fromAnnotated(annotatedText)
    } else ""

    Column(
        modifier = modifier,
        horizontalAlignment = horizontalAlignment,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        FuriganaText(
            annotatedText = annotatedText,
            showFurigana = showFuri,
            fontSize = fontSize,
            color = color,
            furiganaColor = furiganaColor
        )
        if (showRomaji && resolvedRomaji.isNotBlank()) {
            Text(
                text = resolvedRomaji,
                style = MaterialTheme.typography.bodySmall,
                color = romajiColor
            )
        }
    }
}

/**
 * Convenience renderer for plain Japanese words that already have separate [word], [reading], and [romaji] fields.
 */
@Composable
fun JapaneseWordText(
    word: String,
    reading: String,
    romaji: String? = null,
    annotated: String? = null,
    mode: ReadingDisplayMode = LocalReadingDisplayMode.current,
    fontSize: TextUnit = 20.sp,
    color: Color = MaterialTheme.colorScheme.onSurface,
    modifier: Modifier = Modifier
) {
    val effectiveAnnotated = annotated?.takeIf { it.contains("[") }
        ?: if (word != reading && reading.isNotBlank()) "$word[$reading]" else word
    val effectiveRomaji = romaji?.takeIf { it.isNotBlank() }
        ?: HepburnRomanizer.romanizeKana(reading.ifBlank { word })
    JapaneseReadingText(
        annotatedText = effectiveAnnotated,
        romaji = effectiveRomaji,
        mode = mode,
        fontSize = fontSize,
        color = color,
        modifier = modifier
    )
}

@Composable
fun JlptBadge(level: JlptLevel, modifier: Modifier = Modifier) {
    val bg = when (level) {
        JlptLevel.N5 -> LocalSuccessColor.current.copy(alpha = 0.16f)
        JlptLevel.N4 -> Color(0xFF00796B).copy(alpha = 0.16f)
        JlptLevel.N3 -> LocalInfoColor.current.copy(alpha = 0.16f)
        JlptLevel.N2 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
        JlptLevel.N1 -> Color(0xFFC2185B).copy(alpha = 0.16f)
        JlptLevel.BEYOND_N1 -> Color(0xFF6A1B9A).copy(alpha = 0.20f)
    }
    val fg = when (level) {
        JlptLevel.N5 -> LocalSuccessColor.current
        JlptLevel.N4 -> Color(0xFF00796B)
        JlptLevel.N3 -> LocalInfoColor.current
        JlptLevel.N2 -> MaterialTheme.colorScheme.primary
        JlptLevel.N1 -> Color(0xFFC2185B)
        JlptLevel.BEYOND_N1 -> Color(0xFF8E24AA)
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = level.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = fg
        )
    }
}

@Composable
fun StatusPill(status: SrsStatus, modifier: Modifier = Modifier) {
    val (bg, fg, label) = when (status) {
        SrsStatus.NEW -> Triple(LocalInfoColor.current.copy(alpha = 0.15f), LocalInfoColor.current, "NEW")
        SrsStatus.LEARNING -> Triple(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f), MaterialTheme.colorScheme.primary, "LEARNING")
        SrsStatus.RELEARNING -> Triple(Color(0xFFD97706).copy(alpha = 0.18f), Color(0xFFD97706), "RELEARNING")
        SrsStatus.REVIEW -> Triple(Color(0xFFB45309).copy(alpha = 0.15f), Color(0xFFB45309), "REVIEW")
        SrsStatus.MASTERED -> Triple(LocalSuccessColor.current.copy(alpha = 0.15f), LocalSuccessColor.current, "MASTERED")
        SrsStatus.SUSPENDED -> Triple(MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant, "PAUSED")
        SrsStatus.BURIED -> Triple(MaterialTheme.colorScheme.outline.copy(alpha = 0.18f), MaterialTheme.colorScheme.onSurfaceVariant, "BURIED")
    }
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = fg)
    }
}

@Composable
fun PosBadge(
    rawPartOfSpeech: String,
    modifier: Modifier = Modifier,
    compact: Boolean = true
) {
    val lang = LocalAppLanguage.current
    val category = PartOfSpeechClassifier.primaryCategory(rawPartOfSpeech)
    val accent = when (category) {
        PartOfSpeechCategory.NOUN -> Color(0xFF3949AB)
        PartOfSpeechCategory.VERB -> Color(0xFFEF6C00)
        PartOfSpeechCategory.SURU_VERB -> Color(0xFFD84315)
        PartOfSpeechCategory.I_ADJ -> Color(0xFF00897B)
        PartOfSpeechCategory.NA_ADJ -> Color(0xFF0288D1)
        PartOfSpeechCategory.ADVERB -> Color(0xFF7B1FA2)
        PartOfSpeechCategory.PRONOUN -> Color(0xFFC2185B)
        PartOfSpeechCategory.COUNTER_NUMBER -> Color(0xFF546E7A)
        PartOfSpeechCategory.CONJUNCTION -> Color(0xFF558B2F)
        PartOfSpeechCategory.DETERMINER -> Color(0xFF6D4C41)
        PartOfSpeechCategory.EXPRESSION -> Color(0xFF8E24AA)
        PartOfSpeechCategory.IDIOM_PROVERB -> Color(0xFFAD1457)
        PartOfSpeechCategory.SUFFIX -> Color(0xFF455A64)
    }
    val text = if (compact) category.label.get(lang) else PartOfSpeechClassifier.displayLabel(rawPartOfSpeech, lang)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(accent.copy(alpha = 0.16f))
            .padding(horizontal = 7.dp, vertical = 3.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = accent,
            maxLines = 1
        )
    }
}

@Composable
fun AudioPlayButton(
    onClick: () -> Unit,
    contentDescription: String = "Play Japanese audio",
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier.testTag("audio_play_button")
    ) {
        Icon(
            Icons.Rounded.VolumeUp,
            contentDescription = contentDescription,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(22.dp)
        )
    }
}

@Composable
fun EmptyStateCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(40.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

data class NavItemSpec(
    val route: AppRoute,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

/**
 * Genuine 4-position customizable navigation scaffold:
 * BOTTOM (M3 NavigationBar), TOP (dedicated horizontal tab bar),
 * LEFT (vertical NavigationRail on start edge), RIGHT (vertical NavigationRail on end edge).
 */
@Composable
fun AdaptiveNavScaffold(
    navPosition: NavPosition,
    currentRoute: AppRoute,
    onNavigate: (AppRoute) -> Unit,
    content: @Composable () -> Unit
) {
    val s = LocalAppStrings.current
    val items = listOf(
        NavItemSpec(AppRoute.DASHBOARD, s.navHome, Icons.Filled.Home, Icons.Outlined.Home),
        NavItemSpec(AppRoute.VOCAB, s.navVocab, Icons.Filled.Style, Icons.Outlined.Style),
        NavItemSpec(AppRoute.KANJI, s.navKanji, Icons.Filled.Brush, Icons.Outlined.Brush),
        NavItemSpec(AppRoute.GRAMMAR, s.navGrammar, Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook),
        NavItemSpec(AppRoute.DICTIONARY, s.navDictionary, Icons.Filled.Search, Icons.Outlined.Search),
        NavItemSpec(AppRoute.PRONUNCIATION, s.navPronunciation, Icons.Filled.RecordVoiceOver, Icons.Filled.RecordVoiceOver),
        NavItemSpec(AppRoute.QUIZ, s.navQuiz, Icons.Filled.Quiz, Icons.Outlined.Quiz),
        NavItemSpec(AppRoute.SETTINGS, s.navSettings, Icons.Filled.Settings, Icons.Outlined.Settings)
    )

    // Keep bottom bar crisp with 5 primary destinations; side/top bars expose up to 7 smoothly
    val compactItems = listOf(
        NavItemSpec(AppRoute.DASHBOARD, s.navHome, Icons.Filled.Home, Icons.Outlined.Home),
        NavItemSpec(AppRoute.VOCAB, s.navVocab, Icons.Filled.Style, Icons.Outlined.Style),
        NavItemSpec(AppRoute.KANJI, s.navKanji, Icons.Filled.Brush, Icons.Outlined.Brush),
        NavItemSpec(AppRoute.GRAMMAR, s.navGrammar, Icons.AutoMirrored.Filled.MenuBook, Icons.AutoMirrored.Outlined.MenuBook),
        NavItemSpec(AppRoute.SETTINGS, s.navSettings, Icons.Filled.Settings, Icons.Outlined.Settings)
    )

    when (navPosition) {
        NavPosition.BOTTOM -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .statusBarsPadding()
                ) {
                    content()
                }
                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface,
                    windowInsets = WindowInsets(0, 0, 0, 0),
                    modifier = Modifier.navigationBarsPadding()
                ) {
                    compactItems.forEach { item ->
                        val selected = currentRoute == item.route ||
                            (item.route == AppRoute.DASHBOARD && (currentRoute == AppRoute.REVIEW || currentRoute == AppRoute.STATS || currentRoute == AppRoute.READING || currentRoute == AppRoute.DICTIONARY || currentRoute == AppRoute.QUIZ))
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = { onNavigate(item.route) },
                            icon = {
                                Icon(
                                    if (currentRoute == item.route) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = {
                                Text(item.label, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            },
                            modifier = Modifier.testTag("nav_${item.route.route}")
                        )
                    }
                }
            }
        }

        NavPosition.TOP -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .statusBarsPadding()
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 8.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items.forEach { item ->
                            val selected = currentRoute == item.route
                            val bg = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent
                            val fg = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(bg)
                                    .clickable { onNavigate(item.route) }
                                    .padding(horizontal = 12.dp, vertical = 12.dp)
                                    .testTag("nav_top_${item.route.route}"),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label,
                                    tint = fg,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = item.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = fg,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .navigationBarsPadding()
                ) {
                    content()
                }
            }
        }

        NavPosition.LEFT -> {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Spacer(Modifier.height(6.dp))
                    items.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { onNavigate(item.route) },
                            icon = {
                                Icon(
                                    if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label, maxLines = 1, fontSize = 10.sp) },
                            modifier = Modifier.testTag("nav_left_${item.route.route}")
                        )
                    }
                }
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    content()
                }
            }
        }

        NavPosition.RIGHT -> {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .statusBarsPadding()
                    .navigationBarsPadding()
            ) {
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    content()
                }
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxHeight()
                ) {
                    Spacer(Modifier.height(6.dp))
                    items.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationRailItem(
                            selected = selected,
                            onClick = { onNavigate(item.route) },
                            icon = {
                                Icon(
                                    if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label
                                )
                            },
                            label = { Text(item.label, maxLines = 1, fontSize = 10.sp) },
                            modifier = Modifier.testTag("nav_right_${item.route.route}")
                        )
                    }
                }
            }
        }
    }
}
