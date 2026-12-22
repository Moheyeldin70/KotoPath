package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.JlptLevel
import com.example.domain.NavPosition
import com.example.domain.ReadingDisplayMode
import com.example.domain.ThemeMode
import com.example.domain.UserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "kotopath_prefs")

class PreferencesStore(private val context: Context) {

    private object Keys {
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val JLPT_LEVEL = stringPreferencesKey("jlpt_level")
        val UI_LANG = stringPreferencesKey("ui_lang")
        val EXPLANATION_LANG = stringPreferencesKey("explanation_lang")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val ACCENT_HEX = stringPreferencesKey("accent_hex")
        val NAV_POSITION = stringPreferencesKey("nav_position")
        val START_DEST = stringPreferencesKey("start_dest")
        val CONTINUE_LAST = booleanPreferencesKey("continue_last")
        val LAST_ROUTE = stringPreferencesKey("last_route")
        val DAILY_NEW_VOCAB = intPreferencesKey("daily_new_vocab")
        val DAILY_REVIEWS = intPreferencesKey("daily_reviews")
        val DAILY_NEW_KANJI = intPreferencesKey("daily_new_kanji")
        val SESSION_MINUTES = intPreferencesKey("session_minutes")
        val READING_DISPLAY_MODE = stringPreferencesKey("reading_display_mode")
        val SHOW_ROMAJI = booleanPreferencesKey("show_romaji")
        val SHOW_FURIGANA = booleanPreferencesKey("show_furigana")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LONGEST_STREAK = intPreferencesKey("longest_streak")
        val LAST_STUDY_DATE = stringPreferencesKey("last_study_date")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val GUEST_MODE = booleanPreferencesKey("guest_mode")
    }

    val guestModeFlow: Flow<Boolean> = context.dataStore.data.map { p ->
        p[Keys.GUEST_MODE] ?: false
    }

    suspend fun setGuestMode(enabled: Boolean) {
        context.dataStore.edit { p ->
            p[Keys.GUEST_MODE] = enabled
        }
    }

    val profileFlow: Flow<UserProfile> = context.dataStore.data.map { p ->
        UserProfile(
            displayName = p[Keys.DISPLAY_NAME] ?: "Learner",
            jlptLevel = JlptLevel.fromName(p[Keys.JLPT_LEVEL]),
            uiLanguage = AppLanguage.fromCode(p[Keys.UI_LANG]),
            explanationLanguage = AppLanguage.fromCode(p[Keys.EXPLANATION_LANG]),
            themeMode = ThemeMode.fromName(p[Keys.THEME_MODE]),
            accentHex = p[Keys.ACCENT_HEX] ?: "#FF6500",
            navPosition = NavPosition.fromName(p[Keys.NAV_POSITION]),
            startDestination = AppRoute.fromRoute(p[Keys.START_DEST]),
            continueLastPage = p[Keys.CONTINUE_LAST] ?: true,
            lastRoute = AppRoute.fromRoute(p[Keys.LAST_ROUTE]),
            dailyNewVocab = p[Keys.DAILY_NEW_VOCAB] ?: 15,
            dailyReviews = p[Keys.DAILY_REVIEWS] ?: 60,
            dailyNewKanji = p[Keys.DAILY_NEW_KANJI] ?: 5,
            sessionMinutes = p[Keys.SESSION_MINUTES] ?: 20,
            readingDisplayMode = ReadingDisplayMode.fromName(p[Keys.READING_DISPLAY_MODE])
                ?: run {
                    val hasLegacy = p.contains(Keys.SHOW_FURIGANA) || p.contains(Keys.SHOW_ROMAJI)
                    if (hasLegacy) {
                        ReadingDisplayMode.fromLegacyFlags(
                            showFurigana = p[Keys.SHOW_FURIGANA] ?: true,
                            showRomaji = p[Keys.SHOW_ROMAJI] ?: false
                        )
                    } else {
                        ReadingDisplayMode.FURIGANA_ONLY
                    }
                },
            showRomaji = (ReadingDisplayMode.fromName(p[Keys.READING_DISPLAY_MODE])
                ?: if (p.contains(Keys.SHOW_FURIGANA) || p.contains(Keys.SHOW_ROMAJI)) {
                    ReadingDisplayMode.fromLegacyFlags(p[Keys.SHOW_FURIGANA] ?: true, p[Keys.SHOW_ROMAJI] ?: false)
                } else ReadingDisplayMode.FURIGANA_ONLY).showsRomaji,
            showFurigana = (ReadingDisplayMode.fromName(p[Keys.READING_DISPLAY_MODE])
                ?: if (p.contains(Keys.SHOW_FURIGANA) || p.contains(Keys.SHOW_ROMAJI)) {
                    ReadingDisplayMode.fromLegacyFlags(p[Keys.SHOW_FURIGANA] ?: true, p[Keys.SHOW_ROMAJI] ?: false)
                } else ReadingDisplayMode.FURIGANA_ONLY).showsFurigana,
            fontScale = p[Keys.FONT_SCALE] ?: 1.0f,
            reducedMotion = p[Keys.REDUCED_MOTION] ?: false,
            streakDays = p[Keys.STREAK_DAYS] ?: 0,
            longestStreak = p[Keys.LONGEST_STREAK] ?: 0,
            lastStudyDate = p[Keys.LAST_STUDY_DATE] ?: "",
            onboardingDone = p[Keys.ONBOARDING_DONE] ?: false,
            reminderEnabled = p[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = p[Keys.REMINDER_HOUR] ?: 20,
            reminderMinute = p[Keys.REMINDER_MINUTE] ?: 0
        )
    }

    suspend fun saveProfile(profile: UserProfile) {
        context.dataStore.edit { p ->
            p[Keys.DISPLAY_NAME] = profile.displayName.take(80).ifBlank { "Learner" }
            p[Keys.JLPT_LEVEL] = profile.jlptLevel.name
            p[Keys.UI_LANG] = profile.uiLanguage.code
            p[Keys.EXPLANATION_LANG] = profile.explanationLanguage.code
            p[Keys.THEME_MODE] = profile.themeMode.name
            p[Keys.ACCENT_HEX] = profile.accentHex
            p[Keys.NAV_POSITION] = profile.navPosition.name
            p[Keys.START_DEST] = profile.startDestination.route
            p[Keys.CONTINUE_LAST] = profile.continueLastPage
            p[Keys.LAST_ROUTE] = profile.lastRoute.route
            p[Keys.DAILY_NEW_VOCAB] = profile.dailyNewVocab.coerceIn(1, 200)
            p[Keys.DAILY_REVIEWS] = profile.dailyReviews.coerceIn(5, 1000)
            p[Keys.DAILY_NEW_KANJI] = profile.dailyNewKanji.coerceIn(1, 100)
            p[Keys.SESSION_MINUTES] = profile.sessionMinutes.coerceIn(5, 240)
            p[Keys.READING_DISPLAY_MODE] = profile.readingDisplayMode.name
            p[Keys.SHOW_ROMAJI] = profile.readingDisplayMode.showsRomaji
            p[Keys.SHOW_FURIGANA] = profile.readingDisplayMode.showsFurigana
            p[Keys.FONT_SCALE] = profile.fontScale.coerceIn(0.8f, 1.5f)
            p[Keys.REDUCED_MOTION] = profile.reducedMotion
            p[Keys.STREAK_DAYS] = profile.streakDays
            p[Keys.LONGEST_STREAK] = profile.longestStreak
            p[Keys.LAST_STUDY_DATE] = profile.lastStudyDate
            p[Keys.ONBOARDING_DONE] = profile.onboardingDone
            p[Keys.REMINDER_ENABLED] = profile.reminderEnabled
            p[Keys.REMINDER_HOUR] = profile.reminderHour.coerceIn(0, 23)
            p[Keys.REMINDER_MINUTE] = profile.reminderMinute.coerceIn(0, 59)
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
