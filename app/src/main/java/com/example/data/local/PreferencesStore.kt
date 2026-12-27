package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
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
        val DAILY_NEW_GRAMMAR = intPreferencesKey("daily_new_grammar")
        val MAX_REVIEWS_PER_DAY = intPreferencesKey("max_reviews_per_day")
        val DESIRED_RETENTION = floatPreferencesKey("desired_retention")
        val MAX_INTERVAL_DAYS = intPreferencesKey("max_interval_days")
        val LEARNING_STEPS_CSV = stringPreferencesKey("learning_steps_csv")
        val RELEARNING_STEPS_CSV = stringPreferencesKey("relearning_steps_csv")
        val ENABLE_FSRS = booleanPreferencesKey("enable_fsrs")
        val ENABLE_FUZZING = booleanPreferencesKey("enable_fuzzing")
        val DAILY_NEW_EXPRESSIONS = intPreferencesKey("daily_new_expressions")
        val FSRS_WEIGHTS_CSV = stringPreferencesKey("fsrs_weights_csv")
        val PREVIOUS_FSRS_WEIGHTS_CSV = stringPreferencesKey("previous_fsrs_weights_csv")
        val FSRS_WEIGHTS_VERSION = stringPreferencesKey("fsrs_weights_version")
        val LAST_FSRS_OPTIMIZED_AT = longPreferencesKey("last_fsrs_optimized_at")
        val ENABLED_TRACKS_CSV = stringPreferencesKey("enabled_tracks_csv")
        val ENABLED_CARD_TYPES_CSV = stringPreferencesKey("enabled_card_types_csv")
        val RECOVERY_MODE_ENABLED = booleanPreferencesKey("recovery_mode_enabled")
        val STUDY_DAYS_MASK = intPreferencesKey("study_days_mask")
        val AUDIO_OFFLINE_ONLY = booleanPreferencesKey("audio_offline_only")
        val NEW_CARD_ORDER = stringPreferencesKey("new_card_order")
        val REVIEW_ORDER = stringPreferencesKey("review_order")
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
            reminderMinute = p[Keys.REMINDER_MINUTE] ?: 0,
            dailyNewGrammar = p[Keys.DAILY_NEW_GRAMMAR] ?: 3,
            dailyNewExpressions = p[Keys.DAILY_NEW_EXPRESSIONS] ?: 5,
            maxReviewsPerDay = p[Keys.MAX_REVIEWS_PER_DAY] ?: 200,
            desiredRetention = (p[Keys.DESIRED_RETENTION] ?: 0.90f).toDouble().coerceIn(0.70, 0.97),
            maxIntervalDays = p[Keys.MAX_INTERVAL_DAYS] ?: 36500,
            learningStepsCsv = p[Keys.LEARNING_STEPS_CSV] ?: "1,10",
            relearningStepsCsv = p[Keys.RELEARNING_STEPS_CSV] ?: "10",
            enableFsrs = p[Keys.ENABLE_FSRS] ?: true,
            enableFuzzing = p[Keys.ENABLE_FUZZING] ?: true,
            fsrsWeightsCsv = p[Keys.FSRS_WEIGHTS_CSV] ?: "",
            previousFsrsWeightsCsv = p[Keys.PREVIOUS_FSRS_WEIGHTS_CSV] ?: "",
            fsrsWeightsVersion = p[Keys.FSRS_WEIGHTS_VERSION] ?: "fsrs6-default",
            lastFsrsOptimizedAtMillis = p[Keys.LAST_FSRS_OPTIMIZED_AT] ?: 0L,
            enabledTracksCsv = p[Keys.ENABLED_TRACKS_CSV] ?: "VOCAB,KANJI,GRAMMAR,EXPRESSIONS,LISTENING,READING",
            enabledCardTypesCsv = p[Keys.ENABLED_CARD_TYPES_CSV] ?: "",
            recoveryModeEnabled = p[Keys.RECOVERY_MODE_ENABLED] ?: false,
            studyDaysMask = p[Keys.STUDY_DAYS_MASK] ?: 0b1111111,
            audioOfflineOnly = p[Keys.AUDIO_OFFLINE_ONLY] ?: false,
            newCardOrder = p[Keys.NEW_CARD_ORDER] ?: "SEQUENTIAL",
            reviewOrder = p[Keys.REVIEW_ORDER] ?: "DUE_DATE"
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
            p[Keys.DAILY_NEW_GRAMMAR] = profile.dailyNewGrammar.coerceIn(1, 50)
            p[Keys.DAILY_NEW_EXPRESSIONS] = profile.dailyNewExpressions.coerceIn(0, 100)
            p[Keys.MAX_REVIEWS_PER_DAY] = profile.maxReviewsPerDay.coerceIn(10, 2000)
            p[Keys.DESIRED_RETENTION] = profile.desiredRetention.coerceIn(0.70, 0.97).toFloat()
            p[Keys.MAX_INTERVAL_DAYS] = profile.maxIntervalDays.coerceIn(7, 36500)
            p[Keys.LEARNING_STEPS_CSV] = profile.learningStepsCsv.ifBlank { "1,10" }
            p[Keys.RELEARNING_STEPS_CSV] = profile.relearningStepsCsv.ifBlank { "10" }
            p[Keys.ENABLE_FSRS] = profile.enableFsrs
            p[Keys.ENABLE_FUZZING] = profile.enableFuzzing
            p[Keys.FSRS_WEIGHTS_CSV] = profile.fsrsWeightsCsv
            p[Keys.PREVIOUS_FSRS_WEIGHTS_CSV] = profile.previousFsrsWeightsCsv
            p[Keys.FSRS_WEIGHTS_VERSION] = profile.fsrsWeightsVersion.ifBlank { "fsrs6-default" }
            p[Keys.LAST_FSRS_OPTIMIZED_AT] = profile.lastFsrsOptimizedAtMillis
            p[Keys.ENABLED_TRACKS_CSV] = profile.enabledTracksCsv.ifBlank { "VOCAB,KANJI,GRAMMAR,EXPRESSIONS,LISTENING,READING" }
            p[Keys.ENABLED_CARD_TYPES_CSV] = profile.enabledCardTypesCsv
            p[Keys.RECOVERY_MODE_ENABLED] = profile.recoveryModeEnabled
            p[Keys.STUDY_DAYS_MASK] = profile.studyDaysMask
            p[Keys.AUDIO_OFFLINE_ONLY] = profile.audioOfflineOnly
            p[Keys.NEW_CARD_ORDER] = profile.newCardOrder
            p[Keys.REVIEW_ORDER] = profile.reviewOrder
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}
