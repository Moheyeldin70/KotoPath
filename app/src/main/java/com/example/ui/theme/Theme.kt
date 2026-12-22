package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.domain.AppLanguage
import com.example.domain.ReadingDisplayMode
import com.example.domain.ThemeMode
import com.example.i18n.AppStrings
import com.example.i18n.UiStrings

// ========== EXACT LIGHT THEME — PALETTE 3752 ==========
val LightPrimaryOrange = Color(0xFFFF6500)
val LightSecondaryBrown = Color(0xFF795548)
val LightSuccessGreen = Color(0xFF2E7D32)
val LightIndigoInfo = Color(0xFF3949AB)
val LightWarmBackground = Color(0xFFFFF7ED)
val LightSurface = Color(0xFFFFFDF9)
val LightSurfaceVariant = Color(0xFFF6EADB)
val LightSurfaceContainerHigh = Color(0xFFEEE0CE)
val LightOnSurface = Color(0xFF261C17)
val LightOnSurfaceVariant = Color(0xFF5F4C42)
val LightOutline = Color(0xFFCCB8A6)
val LightOutlineVariant = Color(0xFFE6D7C7)

// ========== EXACT DARK THEME — PALETTE 4191 ==========
val DarkPrimaryOrange = Color(0xFFFF8A3D)
val DarkSuccessGreen = Color(0xFF66BB6A)
val DarkPeriwinkleInfo = Color(0xFF7986CB)
val DarkWarmCream = Color(0xFFF5EBE0)
val DarkBackground = Color(0xFF181412)
val DarkSurface = Color(0xFF211B18)
val DarkSurfaceVariant = Color(0xFF2D2520)
val DarkSurfaceContainerHigh = Color(0xFF382F29)
val DarkOnSurfaceVariant = Color(0xFFCBBBA9)
val DarkOutline = Color(0xFF5A4B40)
val DarkOutlineVariant = Color(0xFF3A3029)

val AccentPresets: List<Pair<String, String>> = listOf(
    "Persimmon" to "#FF6500",
    "Matcha" to "#2E7D32",
    "Indigo" to "#3949AB",
    "Sakura" to "#C2185B",
    "Teal" to "#00796B",
    "Ochre" to "#B45309",
    "Plum" to "#6A1B9A"
)

// Bundled local Google Fonts (no network downloadable fonts)
val LatinFontFamily = FontFamily(Font(R.font.plus_jakarta_sans, FontWeight.Normal))
val JapaneseFontFamily = FontFamily(Font(R.font.noto_sans_jp, FontWeight.Normal))
val ArabicFontFamily = FontFamily(Font(R.font.noto_sans_arabic, FontWeight.Normal))

val LocalAppStrings = staticCompositionLocalOf<UiStrings> { AppStrings.get(AppLanguage.EN) }
val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.EN }
val LocalExplanationLanguage = staticCompositionLocalOf { AppLanguage.EN }
val LocalReducedMotion = staticCompositionLocalOf { false }
val LocalSuccessColor = staticCompositionLocalOf { LightSuccessGreen }
val LocalInfoColor = staticCompositionLocalOf { LightIndigoInfo }
val LocalReadingDisplayMode = staticCompositionLocalOf { ReadingDisplayMode.FURIGANA_ONLY }

fun parseHexColor(hex: String, fallback: Color = LightPrimaryOrange): Color {
    return try {
        val clean = hex.trim().removePrefix("#")
        if (clean.length == 6) {
            Color(("FF$clean").toLong(16))
        } else {
            fallback
        }
    } catch (_: Exception) {
        fallback
    }
}

fun buildColorScheme(darkTheme: Boolean, accentHex: String): ColorScheme {
    val defaultHex = if (darkTheme) "#FF8A3D" else "#FF6500"
    val rawAccent = parseHexColor(accentHex, parseHexColor(defaultHex))
    val primary = if (darkTheme && rawAccent.luminance() < 0.18f) {
        lerp(rawAccent, Color.White, 0.35f)
    } else if (darkTheme && accentHex.equals("#FF6500", ignoreCase = true)) {
        DarkPrimaryOrange
    } else {
        rawAccent
    }
    val onPrimary = if (primary.luminance() > 0.45f) Color(0xFF1A120D) else Color(0xFFFFFFFF)

    return if (darkTheme) {
        val primaryContainer = lerp(primary, DarkBackground, 0.72f)
        val onPrimaryContainer = lerp(primary, DarkWarmCream, 0.65f)
        darkColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = DarkPeriwinkleInfo,
            onSecondary = Color(0xFF121629),
            secondaryContainer = Color(0xFF282E4A),
            onSecondaryContainer = Color(0xFFDDE1FF),
            tertiary = DarkSuccessGreen,
            onTertiary = Color(0xFF0E2911),
            tertiaryContainer = Color(0xFF1B3A1E),
            onTertiaryContainer = Color(0xFFC8EFC9),
            background = DarkBackground,
            onBackground = DarkWarmCream,
            surface = DarkSurface,
            onSurface = DarkWarmCream,
            surfaceVariant = DarkSurfaceVariant,
            onSurfaceVariant = DarkOnSurfaceVariant,
            surfaceContainerLowest = Color(0xFF14100E),
            surfaceContainerLow = DarkSurface,
            surfaceContainer = Color(0xFF261F1B),
            surfaceContainerHigh = DarkSurfaceContainerHigh,
            surfaceContainerHighest = Color(0xFF423730),
            outline = DarkOutline,
            outlineVariant = DarkOutlineVariant,
            error = Color(0xFFFFB4AB),
            onError = Color(0xFF690005),
            errorContainer = Color(0xFF93000A),
            onErrorContainer = Color(0xFFFFDAD6)
        )
    } else {
        val primaryContainer = lerp(primary, LightWarmBackground, 0.80f)
        val onPrimaryContainer = lerp(primary, Color.Black, 0.50f)
        lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = LightSecondaryBrown,
            onSecondary = Color.White,
            secondaryContainer = Color(0xFFEDE0D4),
            onSecondaryContainer = Color(0xFF3E2723),
            tertiary = LightSuccessGreen,
            onTertiary = Color.White,
            tertiaryContainer = Color(0xFFD7F0D8),
            onTertiaryContainer = Color(0xFF0F3B13),
            background = LightWarmBackground,
            onBackground = LightOnSurface,
            surface = LightSurface,
            onSurface = LightOnSurface,
            surfaceVariant = LightSurfaceVariant,
            onSurfaceVariant = LightOnSurfaceVariant,
            surfaceContainerLowest = Color.White,
            surfaceContainerLow = LightSurface,
            surfaceContainer = Color(0xFFFBF1E6),
            surfaceContainerHigh = LightSurfaceContainerHigh,
            surfaceContainerHighest = Color(0xFFE7D7C2),
            outline = LightOutline,
            outlineVariant = LightOutlineVariant,
            error = Color(0xFFB3261E),
            onError = Color.White,
            errorContainer = Color(0xFFF9DEDC),
            onErrorContainer = Color(0xFF410E0B)
        )
    }
}

private fun buildTypography(uiLanguage: AppLanguage, fontScale: Float): Typography {
    val family = when (uiLanguage) {
        AppLanguage.AR -> ArabicFontFamily
        AppLanguage.ZH -> JapaneseFontFamily
        else -> LatinFontFamily
    }
    val s = fontScale.coerceIn(0.85f, 1.35f)
    return Typography(
        displaySmall = TextStyle(fontFamily = family, fontWeight = FontWeight.Bold, fontSize = (32 * s).sp, lineHeight = (38 * s).sp, letterSpacing = (-0.5).sp),
        headlineMedium = TextStyle(fontFamily = family, fontWeight = FontWeight.Bold, fontSize = (24 * s).sp, lineHeight = (30 * s).sp, letterSpacing = (-0.25).sp),
        headlineSmall = TextStyle(fontFamily = family, fontWeight = FontWeight.SemiBold, fontSize = (20 * s).sp, lineHeight = (26 * s).sp),
        titleLarge = TextStyle(fontFamily = family, fontWeight = FontWeight.SemiBold, fontSize = (18 * s).sp, lineHeight = (24 * s).sp),
        titleMedium = TextStyle(fontFamily = family, fontWeight = FontWeight.SemiBold, fontSize = (16 * s).sp, lineHeight = (22 * s).sp),
        titleSmall = TextStyle(fontFamily = family, fontWeight = FontWeight.Medium, fontSize = (14 * s).sp, lineHeight = (20 * s).sp),
        bodyLarge = TextStyle(fontFamily = family, fontWeight = FontWeight.Normal, fontSize = (15 * s).sp, lineHeight = (22 * s).sp),
        bodyMedium = TextStyle(fontFamily = family, fontWeight = FontWeight.Normal, fontSize = (14 * s).sp, lineHeight = (20 * s).sp),
        bodySmall = TextStyle(fontFamily = family, fontWeight = FontWeight.Normal, fontSize = (12 * s).sp, lineHeight = (16 * s).sp),
        labelLarge = TextStyle(fontFamily = family, fontWeight = FontWeight.SemiBold, fontSize = (14 * s).sp, lineHeight = (18 * s).sp),
        labelMedium = TextStyle(fontFamily = family, fontWeight = FontWeight.Medium, fontSize = (12 * s).sp, lineHeight = (16 * s).sp),
        labelSmall = TextStyle(fontFamily = family, fontWeight = FontWeight.Medium, fontSize = (11 * s).sp, lineHeight = (14 * s).sp)
    )
}

private val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KotoPathTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    accentHex: String = "#FF6500",
    uiLanguage: AppLanguage = AppLanguage.EN,
    explanationLanguage: AppLanguage = uiLanguage,
    readingDisplayMode: ReadingDisplayMode = ReadingDisplayMode.FURIGANA_ONLY,
    fontScale: Float = 1.0f,
    reducedMotion: Boolean = false,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val darkTheme = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> systemDark
    }
    val colorScheme = remember(darkTheme, accentHex) { buildColorScheme(darkTheme, accentHex) }
    val typography = remember(uiLanguage, fontScale) { buildTypography(uiLanguage, fontScale) }
    val strings = remember(uiLanguage) { AppStrings.get(uiLanguage) }
    val layoutDirection = if (uiLanguage.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    val successColor = if (darkTheme) DarkSuccessGreen else LightSuccessGreen
    val infoColor = if (darkTheme) DarkPeriwinkleInfo else LightIndigoInfo

    CompositionLocalProvider(
        LocalAppStrings provides strings,
        LocalAppLanguage provides uiLanguage,
        LocalExplanationLanguage provides explanationLanguage,
        LocalReadingDisplayMode provides readingDisplayMode,
        LocalLayoutDirection provides layoutDirection,
        LocalReducedMotion provides reducedMotion,
        LocalSuccessColor provides successColor,
        LocalInfoColor provides infoColor
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = AppShapes,
            content = content
        )
    }
}
