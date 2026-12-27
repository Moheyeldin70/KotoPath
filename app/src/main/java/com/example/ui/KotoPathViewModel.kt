package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.KotoPathRepository
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.BookmarkItem
import com.example.domain.BookmarkKind
import com.example.domain.CardEntityType
import com.example.domain.CustomList
import com.example.domain.FsrsOptimizer
import com.example.domain.FsrsWeightsBackup
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.JournalEntryRecord
import com.example.domain.KanjiEntry
import com.example.domain.KanjiProgress
import com.example.domain.NavPosition
import com.example.domain.VocabKanjiGraph
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import com.example.domain.QuizQuestion
import com.example.domain.QuizRecord
import com.example.domain.ReadingDisplayMode
import com.example.domain.ReadingNoteRecord
import com.example.domain.ReviewDirection
import com.example.domain.ReviewLogRecord
import com.example.domain.ReviewRating
import com.example.domain.SrsCardRecord
import com.example.domain.SrsCardType
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
import com.example.domain.SrsTrack
import com.example.domain.StudyLog
import com.example.domain.SyncState
import com.example.domain.ThemeMode
import com.example.domain.UserProfile
import com.example.domain.VocabEntry
import com.example.domain.VocabProgress
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

class KotoPathViewModel(
    private val repository: KotoPathRepository,
    val currentUserId: String,
    private val authDisplayName: String?,
    private val authEmail: String?,
    private val authPhotoUrl: String?,
    val isGuest: Boolean = false
) : ViewModel() {

    val vocabState: StateFlow<List<VocabEntry>> = repository.vocabState
    val kanjiState: StateFlow<List<KanjiEntry>> = repository.kanjiState
    val graphState: StateFlow<VocabKanjiGraph> = repository.graphState
    val vocabContentVersion: StateFlow<String> = repository.vocabContentVersion
    val vocabImportStatus: StateFlow<String?> = repository.vocabImportStatus
    val vocab: List<VocabEntry>
        get() = repository.vocab
    val kanji: List<KanjiEntry>
        get() = repository.kanji
    val graph: VocabKanjiGraph
        get() = repository.graphState.value

    private val _focusedKanjiId = MutableStateFlow<String?>(null)
    val focusedKanjiId: StateFlow<String?> = _focusedKanjiId.asStateFlow()

    fun focusKanji(kanjiId: String) {
        _focusedKanjiId.value = kanjiId
    }

    fun clearFocusedKanji() {
        _focusedKanjiId.value = null
    }
    val grammar = repository.grammar
    val grammarComparisons = repository.grammarComparisons
    val wordComparisons = repository.wordComparisons
    val readings = repository.readings

    val profile: StateFlow<UserProfile> = repository.profileFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), UserProfile())

    private val _isProfileLoaded = MutableStateFlow(false)
    val isProfileLoaded: StateFlow<Boolean> = _isProfileLoaded.asStateFlow()

    private val _onboardingCompleted = MutableStateFlow(false)
    val onboardingCompleted: StateFlow<Boolean> = _onboardingCompleted.asStateFlow()

    val vocabProgress: StateFlow<Map<String, VocabProgress>> = repository.vocabProgressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    val kanjiProgress: StateFlow<Map<String, KanjiProgress>> = repository.kanjiProgressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    val grammarProgress: StateFlow<Map<String, GrammarProgress>> = repository.grammarProgressFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    val bookmarks: StateFlow<List<BookmarkItem>> = repository.bookmarksFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val customLists: StateFlow<List<CustomList>> = repository.customListsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val quizHistory: StateFlow<List<QuizRecord>> = repository.quizHistoryFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val studyLogs: StateFlow<List<StudyLog>> = repository.studyLogsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val srsCards: StateFlow<Map<String, SrsCardRecord>> = repository.srsCardsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    val reviewLogs: StateFlow<List<ReviewLogRecord>> = repository.reviewLogsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val readingNotes: StateFlow<Map<String, ReadingNoteRecord>> = repository.readingNotesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyMap())

    val journalEntries: StateFlow<List<JournalEntryRecord>> = repository.journalEntriesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    val fsrsBackups: StateFlow<List<FsrsWeightsBackup>> = repository.fsrsBackupsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    private val _optimizationOutcome = MutableStateFlow<FsrsOptimizer.OptimizationOutcome?>(null)
    val optimizationOutcome: StateFlow<FsrsOptimizer.OptimizationOutcome?> = _optimizationOutcome.asStateFlow()

    private val _isOptimizing = MutableStateFlow(false)
    val isOptimizing: StateFlow<Boolean> = _isOptimizing.asStateFlow()

    private val _syncState = MutableStateFlow(SyncState.IDLE)
    val syncState: StateFlow<SyncState> = _syncState.asStateFlow()

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage.asStateFlow()

    private val _activeQuizQuestions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val activeQuizQuestions: StateFlow<List<QuizQuestion>> = _activeQuizQuestions.asStateFlow()

    private val _currentQuizMeta = MutableStateFlow<Pair<QuizMode, JlptLevel?>>(QuizMode.MIXED to null)
    val currentQuizMeta: StateFlow<Pair<QuizMode, JlptLevel?>> = _currentQuizMeta.asStateFlow()

    init {
        viewModelScope.launch {
            repository.initializeVocabCatalog()
        }
        viewModelScope.launch {
            val localProfile = repository.profileFlow.first()
            if (localProfile.onboardingDone) {
                _onboardingCompleted.value = true
            }
            _isProfileLoaded.value = true

            if (isGuest) {
                _syncState.value = SyncState.LOCAL_ONLY
            } else {
                // Merge remote profile without ever resetting completed onboarding back to false
                repository.observeRemoteProfile()
                    .catch { e ->
                        if (e is CancellationException) throw e
                        _syncState.value = SyncState.OFFLINE
                    }
                    .collect { remoteProfile ->
                        val latestLocal = repository.profileFlow.first()
                        val keepOnboardingDone = latestLocal.onboardingDone || _onboardingCompleted.value
                        if (remoteProfile != null) {
                            val merged = if (keepOnboardingDone && !remoteProfile.onboardingDone) {
                                remoteProfile.copy(onboardingDone = true)
                            } else {
                                remoteProfile
                            }
                            if (merged.onboardingDone) {
                                _onboardingCompleted.value = true
                            }
                            if (merged.onboardingDone != remoteProfile.onboardingDone) {
                                repository.saveProfile(merged)
                            } else {
                                repository.saveLocalProfileOnly(merged)
                            }
                        } else {
                            val seeded = latestLocal.copy(
                                displayName = authDisplayName?.takeIf { it.isNotBlank() } ?: latestLocal.displayName,
                                email = authEmail,
                                photoUrl = authPhotoUrl,
                                onboardingDone = keepOnboardingDone
                            )
                            if (seeded.onboardingDone) {
                                _onboardingCompleted.value = true
                            }
                            repository.saveProfile(seeded)
                        }
                    }
            }
        }
        if (!isGuest) {
            syncNow()
        }
    }

    fun clearToast() {
        _toastMessage.value = null
    }

    fun showToast(msg: String) {
        _toastMessage.value = msg
    }

    fun syncNow() {
        if (isGuest) {
            _syncState.value = SyncState.LOCAL_ONLY
            return
        }
        viewModelScope.launch {
            _syncState.value = SyncState.SYNCING
            repository.syncAll()
                .onSuccess { _syncState.value = SyncState.SYNCED }
                .onFailure { _syncState.value = SyncState.OFFLINE }
        }
    }

    fun updateProfile(transform: (UserProfile) -> UserProfile) {
        viewModelScope.launch {
            val current = repository.profileFlow.first()
            val next = transform(current).let { updated ->
                if (current.onboardingDone || _onboardingCompleted.value) {
                    updated.copy(onboardingDone = true)
                } else {
                    updated
                }
            }
            if (next.onboardingDone) {
                _onboardingCompleted.value = true
            }
            repository.saveProfile(next)
                .onSuccess { _syncState.value = if (isGuest) SyncState.LOCAL_ONLY else SyncState.SYNCED }
                .onFailure { _syncState.value = if (isGuest) SyncState.LOCAL_ONLY else SyncState.OFFLINE }
        }
    }

    fun setReadingDisplayMode(mode: ReadingDisplayMode) {
        updateProfile {
            it.copy(
                readingDisplayMode = mode,
                showFurigana = mode.showsFurigana,
                showRomaji = mode.showsRomaji
            )
        }
    }

    fun completeOnboarding(
        uiLang: AppLanguage,
        explLang: AppLanguage,
        level: JlptLevel,
        dailyVocab: Int,
        dailyKanji: Int,
        theme: ThemeMode,
        accentHex: String,
        navPosition: NavPosition
    ) {
        _onboardingCompleted.value = true
        updateProfile {
            it.copy(
                displayName = authDisplayName?.takeIf { n -> n.isNotBlank() } ?: it.displayName,
                email = authEmail ?: it.email,
                photoUrl = authPhotoUrl ?: it.photoUrl,
                uiLanguage = uiLang,
                explanationLanguage = explLang,
                jlptLevel = level,
                dailyNewVocab = dailyVocab,
                dailyNewKanji = dailyKanji,
                themeMode = theme,
                accentHex = accentHex,
                navPosition = navPosition,
                onboardingDone = true
            )
        }
    }

    fun recordLastRoute(route: AppRoute) {
        if (profile.value.lastRoute != route && route != AppRoute.SETTINGS) {
            updateProfile { it.copy(lastRoute = route) }
        }
    }

    // ==================== VOCABULARY SRS ====================
    fun reviewVocab(
        entryId: String,
        rating: ReviewRating,
        direction: ReviewDirection = ReviewDirection.JP_TO_MEANING,
        responseTimeMillis: Long = 0L
    ) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val config = profile.value.toSrsConfig()
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            val wasNew = current.status == SrsStatus.NEW
            val elapsedDays = if (current.lastReviewAtMillis > 0L) {
                ((now - current.lastReviewAtMillis).toDouble() / SrsEngine.DAY_MILLIS).coerceAtLeast(0.0)
            } else 0.0
            val cardKey = "${CardEntityType.VOCAB.name}_${entryId}_${direction.name}"
            val existingCard = srsCards.value[cardKey]
            val res = SrsEngine.review(
                currentStatus = current.status,
                difficulty = current.difficulty,
                stability = current.stability,
                easeFactor = current.easeFactor,
                reps = current.reps,
                lapses = current.lapses,
                lastReviewAtMillis = current.lastReviewAtMillis,
                rating = rating,
                nowMillis = now,
                config = config,
                learningStepIndex = existingCard?.learningStepIndex ?: 0,
                step = existingCard?.step,
                dueAtMillis = current.dueAtMillis.takeIf { it > 0L } ?: now
            )
            val updated = current.copy(
                status = res.status,
                difficulty = res.difficulty,
                stability = res.stability,
                intervalDays = res.intervalDays,
                easeFactor = res.easeFactor,
                reps = res.reps,
                lapses = res.lapses,
                dueAtMillis = res.dueAtMillis,
                lastReviewAtMillis = res.lastReviewAtMillis,
                known = res.status == SrsStatus.MASTERED || res.status == SrsStatus.REVIEW || current.known
            )
            repository.saveVocabProgress(updated)
            val cardType = when (direction) {
                ReviewDirection.MEANING_TO_JP -> SrsCardType.VOCAB_MEANING_TO_JP
                ReviewDirection.AUDIO_TO_WORD -> SrsCardType.VOCAB_AUDIO_TO_WORD
                ReviewDirection.KANJI_TO_READING -> SrsCardType.VOCAB_KANJI_TO_READING
                ReviewDirection.CONTEXT_SENTENCE -> SrsCardType.VOCAB_SENTENCE_CLOZE
                else -> SrsCardType.VOCAB_JP_TO_MEANING
            }
            repository.saveSrsCard(
                SrsCardRecord(
                    cardKey = cardKey,
                    entityId = entryId,
                    entityType = CardEntityType.VOCAB,
                    direction = direction,
                    status = res.status,
                    difficulty = res.difficulty,
                    stability = res.stability,
                    intervalDays = res.intervalDays,
                    easeFactor = res.easeFactor,
                    reps = res.reps,
                    lapses = res.lapses,
                    learningStepIndex = res.learningStepIndex,
                    dueAtMillis = res.dueAtMillis,
                    lastReviewAtMillis = res.lastReviewAtMillis,
                    updatedAtMillis = now,
                    step = res.step,
                    track = if (direction == ReviewDirection.AUDIO_TO_WORD) SrsTrack.LISTENING else SrsTrack.VOCAB,
                    cardType = cardType,
                    createdAtMillis = existingCard?.createdAtMillis?.takeIf { it > 0L } ?: now,
                    fsrsVersion = SrsEngine.FSRS_VERSION
                )
            )
            repository.insertReviewLog(
                ReviewLogRecord(
                    id = "rl_${UUID.randomUUID().toString().take(12)}",
                    entityId = entryId,
                    entityType = CardEntityType.VOCAB,
                    direction = direction,
                    rating = rating,
                    stateBefore = current.status,
                    stabilityBefore = current.stability,
                    stabilityAfter = res.stability,
                    difficultyBefore = current.difficulty,
                    difficultyAfter = res.difficulty,
                    elapsedDays = elapsedDays,
                    scheduledDays = res.intervalDays,
                    responseTimeMillis = responseTimeMillis,
                    reviewedAtMillis = now,
                    scheduledAtMillis = current.dueAtMillis,
                    desiredRetention = config.desiredRetention,
                    weightsVersion = config.weightsVersion
                )
            )
            repository.recordActivity(
                reviewsDelta = 1,
                newWordsDelta = if (wasNew) 1 else 0,
                minutesDelta = 0
            )
            // Vocab -> Kanji knowledge-graph synergy: bump exposure count on already-tracked linked kanji
            // without disrupting their independent FSRS-6 due schedule.
            if (rating == ReviewRating.GOOD || rating == ReviewRating.EASY) {
                val entry = vocab.firstOrNull { it.id == entryId }
                if (entry != null) {
                    val linkedKanji = graph.kanjiForVocab(entry)
                    val currentKanjiMap = kanjiProgress.value
                    linkedKanji.forEach { k ->
                        val kp = currentKanjiMap[k.id]
                        if (kp != null) {
                            repository.saveKanjiProgress(
                                kp.copy(practicedCount = kp.practicedCount + 1, updatedAtMillis = now)
                            )
                        }
                    }
                }
            }
        }
    }

    fun reviewDirectionCard(
        entityId: String,
        entityType: CardEntityType,
        direction: ReviewDirection,
        rating: ReviewRating,
        responseTimeMillis: Long = 0L
    ) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val config = profile.value.toSrsConfig()
            val cardKey = "${entityType.name}_${entityId}_${direction.name}"
            val current = srsCards.value[cardKey] ?: SrsCardRecord(
                cardKey = cardKey,
                entityId = entityId,
                entityType = entityType,
                direction = direction
            )
            val elapsedDays = if (current.lastReviewAtMillis > 0L) {
                ((now - current.lastReviewAtMillis).toDouble() / SrsEngine.DAY_MILLIS).coerceAtLeast(0.0)
            } else 0.0
            val res = SrsEngine.review(
                currentStatus = current.status,
                difficulty = current.difficulty,
                stability = current.stability,
                easeFactor = current.easeFactor,
                reps = current.reps,
                lapses = current.lapses,
                lastReviewAtMillis = current.lastReviewAtMillis,
                rating = rating,
                nowMillis = now,
                config = config,
                learningStepIndex = current.learningStepIndex,
                step = current.step,
                dueAtMillis = current.dueAtMillis.takeIf { it > 0L } ?: now
            )
            repository.saveSrsCard(
                current.copy(
                    status = res.status,
                    difficulty = res.difficulty,
                    stability = res.stability,
                    intervalDays = res.intervalDays,
                    easeFactor = res.easeFactor,
                    reps = res.reps,
                    lapses = res.lapses,
                    learningStepIndex = res.learningStepIndex,
                    step = res.step,
                    dueAtMillis = res.dueAtMillis,
                    lastReviewAtMillis = res.lastReviewAtMillis,
                    updatedAtMillis = now,
                    createdAtMillis = current.createdAtMillis.takeIf { it > 0L } ?: now,
                    fsrsVersion = SrsEngine.FSRS_VERSION
                )
            )
            repository.insertReviewLog(
                ReviewLogRecord(
                    id = "rl_${UUID.randomUUID().toString().take(12)}",
                    entityId = entityId,
                    entityType = entityType,
                    direction = direction,
                    rating = rating,
                    stateBefore = current.status,
                    stabilityBefore = current.stability,
                    stabilityAfter = res.stability,
                    difficultyBefore = current.difficulty,
                    difficultyAfter = res.difficulty,
                    elapsedDays = elapsedDays,
                    scheduledDays = res.intervalDays,
                    responseTimeMillis = responseTimeMillis,
                    reviewedAtMillis = now,
                    scheduledAtMillis = current.dueAtMillis,
                    desiredRetention = config.desiredRetention,
                    weightsVersion = config.weightsVersion
                )
            )
            repository.recordActivity(reviewsDelta = 1, minutesDelta = 0)
        }
    }

    fun saveVocabFromReading(entryId: String) {
        viewModelScope.launch {
            val existing = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            val updated = existing.copy(
                favorite = true,
                status = if (existing.status == SrsStatus.NEW) SrsStatus.LEARNING else existing.status,
                dueAtMillis = if (existing.dueAtMillis == 0L) System.currentTimeMillis() else existing.dueAtMillis
            )
            repository.saveVocabProgress(updated)
            _toastMessage.value = "Saved to SRS & favorites"
        }
    }

    fun setVocabKnown(entryId: String, known: Boolean) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            val now = System.currentTimeMillis()
            val config = profile.value.toSrsConfig()
            if (known) {
                val res = SrsEngine.markAsKnown(nowMillis = now, config = config)
                repository.saveVocabProgress(
                    current.copy(
                        known = true,
                        status = res.status,
                        difficulty = res.difficulty,
                        stability = res.stability,
                        intervalDays = res.intervalDays,
                        reps = maxOf(current.reps, 1),
                        dueAtMillis = res.dueAtMillis,
                        lastReviewAtMillis = now
                    )
                )
                _toastMessage.value = "Marked as known (${res.intervalDays}d FSRS-6 interval)"
            } else {
                repository.saveVocabProgress(
                    current.copy(
                        known = false,
                        status = SrsStatus.NEW,
                        intervalDays = 0,
                        stability = 0.0,
                        dueAtMillis = 0L
                    )
                )
            }
        }
    }

    fun markVocabAsKnown(entryId: String) = setVocabKnown(entryId, true)

    fun addToSrsQueue(entryId: String) {
        viewModelScope.launch {
            val existing = vocabProgress.value[entryId]
            if (existing != null && existing.status != SrsStatus.NEW && existing.status != SrsStatus.SUSPENDED) {
                _toastMessage.value = "Already in your SRS queue"
                return@launch
            }
            val now = System.currentTimeMillis()
            repository.saveVocabProgress(
                (existing ?: VocabProgress(entryId = entryId)).copy(
                    status = SrsStatus.LEARNING,
                    dueAtMillis = now
                )
            )
            _toastMessage.value = "Added to SRS review queue"
        }
    }

    fun buryVocabUntilTomorrow(entryId: String) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val tomorrow = SrsEngine.nextLocalMidnightMillis(now)
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(current.copy(status = SrsStatus.BURIED, dueAtMillis = tomorrow))
            val cardKey = "${CardEntityType.VOCAB.name}_${entryId}_${ReviewDirection.JP_TO_MEANING.name}"
            val card = srsCards.value[cardKey] ?: SrsCardRecord(
                cardKey = cardKey,
                entityId = entryId,
                entityType = CardEntityType.VOCAB,
                direction = ReviewDirection.JP_TO_MEANING
            )
            repository.saveSrsCard(card.copy(status = SrsStatus.BURIED, buriedUntilMillis = tomorrow, dueAtMillis = tomorrow))
            _toastMessage.value = "Buried until tomorrow"
        }
    }

    fun rescheduleVocab(entryId: String, daysFromNow: Int) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val clamped = daysFromNow.coerceIn(0, 365)
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            val newDue = now + clamped * SrsEngine.DAY_MILLIS
            repository.saveVocabProgress(
                current.copy(
                    status = if (current.status == SrsStatus.NEW) SrsStatus.REVIEW else current.status,
                    dueAtMillis = newDue,
                    intervalDays = clamped.coerceAtLeast(1)
                )
            )
            _toastMessage.value = if (clamped == 0) "Rescheduled for today" else "Rescheduled in ${clamped}d"
        }
    }

    fun toggleVocabFavorite(entryId: String) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(current.copy(favorite = !current.favorite))
        }
    }

    fun setVocabSuspended(entryId: String, suspended: Boolean) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(
                current.copy(status = if (suspended) SrsStatus.SUSPENDED else if (current.reps > 0) SrsStatus.REVIEW else SrsStatus.NEW)
            )
            _toastMessage.value = if (suspended) "Card suspended" else "Card resumed"
        }
    }

    fun resetVocab(entryId: String) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(
                VocabProgress(entryId = entryId, favorite = current.favorite, note = current.note)
            )
            _toastMessage.value = "Card scheduling reset"
        }
    }

    fun saveVocabNote(entryId: String, note: String) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(current.copy(note = note.take(1000)))
            _toastMessage.value = "Note saved"
        }
    }

    // ==================== FSRS-6 PARAMETER OPTIMIZATION ====================
    fun runFsrsOptimization() {
        viewModelScope.launch {
            _isOptimizing.value = true
            try {
                val allLogs = repository.getAllReviewLogsAsc()
                val currentWeights = SrsEngine.parseWeights(profile.value.fsrsWeightsCsv)
                val outcome = FsrsOptimizer.optimize(allLogs, currentWeights)
                _optimizationOutcome.value = outcome
                _toastMessage.value = outcome.message
            } finally {
                _isOptimizing.value = false
            }
        }
    }

    fun applyOptimizedWeights() {
        val outcome = _optimizationOutcome.value ?: return
        if (!outcome.succeeded || !outcome.improved) return
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val prevCsv = SrsEngine.formatWeightsCsv(outcome.previousWeights)
            val nextCsv = SrsEngine.formatWeightsCsv(outcome.optimizedWeights)
            val newVersion = "fsrs6-opt-${now / 1000L}"
            repository.saveFsrsBackup(
                FsrsWeightsBackup(
                    id = "bk_${now}",
                    weightsCsv = prevCsv,
                    weightsVersion = profile.value.fsrsWeightsVersion,
                    optimizedAtMillis = now,
                    reviewCountUsed = outcome.reviewCountUsed,
                    logLossBefore = outcome.logLossBefore,
                    logLossAfter = outcome.logLossAfter,
                    brierBefore = outcome.brierBefore,
                    brierAfter = outcome.brierAfter,
                    note = "Backup before applying $newVersion"
                )
            )
            updateProfile {
                it.copy(
                    previousFsrsWeightsCsv = prevCsv,
                    fsrsWeightsCsv = nextCsv,
                    fsrsWeightsVersion = newVersion,
                    lastFsrsOptimizedAtMillis = now
                )
            }
            _optimizationOutcome.value = null
            _toastMessage.value = "Optimized FSRS-6 weights applied ($newVersion)"
        }
    }

    fun clearOptimizationPreview() {
        _optimizationOutcome.value = null
    }

    fun restorePreviousWeights() {
        val prev = profile.value.previousFsrsWeightsCsv
        if (prev.isBlank()) {
            restoreDefaultWeights()
            return
        }
        updateProfile {
            it.copy(
                fsrsWeightsCsv = prev,
                previousFsrsWeightsCsv = it.fsrsWeightsCsv,
                fsrsWeightsVersion = "fsrs6-restored"
            )
        }
        _toastMessage.value = "Restored previous FSRS-6 parameters"
    }

    fun restoreDefaultWeights() {
        updateProfile {
            it.copy(
                previousFsrsWeightsCsv = it.fsrsWeightsCsv,
                fsrsWeightsCsv = "",
                fsrsWeightsVersion = SrsEngine.DEFAULT_WEIGHTS_VERSION
            )
        }
        _toastMessage.value = "Restored official FSRS-6 default parameters"
    }

    // ==================== KANJI SRS & TRACING ====================
    fun reviewKanji(
        entryId: String,
        rating: ReviewRating,
        direction: ReviewDirection = ReviewDirection.KANJI_TO_READING,
        responseTimeMillis: Long = 0L
    ) {
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val config = profile.value.toSrsConfig()
            val current = kanjiProgress.value[entryId] ?: KanjiProgress(entryId = entryId)
            val elapsedDays = if (current.lastReviewAtMillis > 0L) {
                ((now - current.lastReviewAtMillis).toDouble() / SrsEngine.DAY_MILLIS).coerceAtLeast(0.0)
            } else 0.0
            val res = SrsEngine.review(
                currentStatus = current.status,
                difficulty = current.difficulty,
                stability = current.stability,
                easeFactor = current.easeFactor,
                reps = current.reps,
                lapses = current.lapses,
                lastReviewAtMillis = current.lastReviewAtMillis,
                rating = rating,
                nowMillis = now,
                config = config,
                dueAtMillis = current.dueAtMillis.takeIf { it > 0L } ?: now
            )
            repository.saveKanjiProgress(
                current.copy(
                    status = res.status,
                    difficulty = res.difficulty,
                    stability = res.stability,
                    intervalDays = res.intervalDays,
                    easeFactor = res.easeFactor,
                    reps = res.reps,
                    lapses = res.lapses,
                    dueAtMillis = res.dueAtMillis,
                    lastReviewAtMillis = res.lastReviewAtMillis
                )
            )
            repository.insertReviewLog(
                ReviewLogRecord(
                    id = "rl_${UUID.randomUUID().toString().take(12)}",
                    entityId = entryId,
                    entityType = CardEntityType.KANJI,
                    direction = direction,
                    rating = rating,
                    stateBefore = current.status,
                    stabilityBefore = current.stability,
                    stabilityAfter = res.stability,
                    difficultyBefore = current.difficulty,
                    difficultyAfter = res.difficulty,
                    elapsedDays = elapsedDays,
                    scheduledDays = res.intervalDays,
                    responseTimeMillis = responseTimeMillis,
                    reviewedAtMillis = now,
                    scheduledAtMillis = current.dueAtMillis,
                    desiredRetention = config.desiredRetention,
                    weightsVersion = config.weightsVersion
                )
            )
            repository.recordActivity(reviewsDelta = 1, kanjiDelta = 1, minutesDelta = 0)
        }
    }

    fun recordKanjiPractice(entryId: String) {
        viewModelScope.launch {
            val current = kanjiProgress.value[entryId] ?: KanjiProgress(entryId = entryId)
            repository.saveKanjiProgress(
                current.copy(
                    practicedCount = current.practicedCount + 1,
                    status = if (current.status == SrsStatus.NEW) SrsStatus.LEARNING else current.status
                )
            )
            repository.recordActivity(kanjiDelta = 1, minutesDelta = 1)
        }
    }

    fun toggleKanjiFavorite(entryId: String) {
        viewModelScope.launch {
            val current = kanjiProgress.value[entryId] ?: KanjiProgress(entryId = entryId)
            repository.saveKanjiProgress(current.copy(favorite = !current.favorite))
        }
    }

    fun saveKanjiNote(entryId: String, note: String) {
        viewModelScope.launch {
            val current = kanjiProgress.value[entryId] ?: KanjiProgress(entryId = entryId)
            repository.saveKanjiProgress(current.copy(note = note.take(1000)))
            _toastMessage.value = "Note saved"
        }
    }

    // ==================== GRAMMAR ====================
    fun toggleGrammarCompleted(entryId: String) {
        viewModelScope.launch {
            val current = grammarProgress.value[entryId] ?: GrammarProgress(entryId = entryId)
            val nextDone = !current.completed
            repository.saveGrammarProgress(
                current.copy(
                    completed = nextDone,
                    masteryPercent = if (nextDone) 100 else 0,
                    status = if (nextDone) GrammarStatus.MASTERED else GrammarStatus.NOT_STARTED,
                    known = nextDone
                )
            )
            if (nextDone) repository.recordActivity(grammarDelta = 1, minutesDelta = 2)
        }
    }

    fun setGrammarStatus(entryId: String, status: GrammarStatus) {
        viewModelScope.launch {
            val current = grammarProgress.value[entryId] ?: GrammarProgress(entryId = entryId)
            val percent = when (status) {
                GrammarStatus.NOT_STARTED -> 0
                GrammarStatus.LEARNING -> 25
                GrammarStatus.PRACTICING -> 55
                GrammarStatus.UNDER_REVIEW -> 80
                GrammarStatus.MASTERED -> 100
            }
            val wasMastered = current.status == GrammarStatus.MASTERED || current.completed
            val nowMastered = status == GrammarStatus.MASTERED
            repository.saveGrammarProgress(
                current.copy(
                    completed = nowMastered,
                    masteryPercent = percent,
                    status = status,
                    known = status.isKnown
                )
            )
            if (!wasMastered && nowMastered) {
                repository.recordActivity(grammarDelta = 1, minutesDelta = 2)
            }
        }
    }

    fun toggleGrammarKnown(entryId: String) {
        viewModelScope.launch {
            val current = grammarProgress.value[entryId] ?: GrammarProgress(entryId = entryId)
            val nowKnown = !(current.known || current.completed || current.status.isKnown)
            repository.saveGrammarProgress(
                current.copy(
                    completed = nowKnown && current.status == GrammarStatus.MASTERED,
                    masteryPercent = if (nowKnown) maxOf(current.masteryPercent, 80) else 0,
                    status = if (nowKnown) GrammarStatus.UNDER_REVIEW else GrammarStatus.NOT_STARTED,
                    known = nowKnown
                )
            )
        }
    }

    fun toggleGrammarFavorite(entryId: String) {
        viewModelScope.launch {
            val current = grammarProgress.value[entryId] ?: GrammarProgress(entryId = entryId)
            repository.saveGrammarProgress(current.copy(favorite = !current.favorite))
        }
    }

    fun saveGrammarNote(entryId: String, note: String) {
        viewModelScope.launch {
            val current = grammarProgress.value[entryId] ?: GrammarProgress(entryId = entryId)
            repository.saveGrammarProgress(current.copy(note = note.take(1000)))
            _toastMessage.value = "Note saved"
        }
    }

    // ==================== BOOKMARKS & COLLECTIONS ====================
    fun toggleBookmark(entryId: String, kind: BookmarkKind) {
        viewModelScope.launch {
            val existing = bookmarks.value.firstOrNull { it.entryId == entryId && it.kind == kind }
            repository.toggleBookmark(entryId, kind, existing)
        }
    }

    fun createCustomList(title: String, description: String, category: String = "VOCAB") {
        if (title.isBlank()) return
        viewModelScope.launch {
            val id = "list_${UUID.randomUUID().toString().take(8)}"
            repository.saveCustomList(CustomList(id, title.trim().take(80), description.trim().take(300), category))
            _toastMessage.value = "Collection created"
        }
    }

    fun addItemToList(listId: String, entryId: String) {
        viewModelScope.launch {
            val list = customLists.value.firstOrNull { it.id == listId } ?: return@launch
            if (entryId !in list.itemIds) {
                repository.saveCustomList(list.copy(itemIds = list.itemIds + entryId))
                _toastMessage.value = "Added to ${list.title}"
            }
        }
    }

    fun deleteCustomList(listId: String) {
        viewModelScope.launch {
            repository.deleteCustomList(listId)
        }
    }

    // ==================== INTELLIGENT QUIZ ====================
    fun startQuiz(
        mode: QuizMode,
        pool: QuizPool,
        level: JlptLevel?,
        count: Int,
        customListId: String? = null
    ) {
        val listIds = customLists.value.firstOrNull { it.id == customListId }?.itemIds?.toSet() ?: emptySet()
        val questions = QuizEngine.generateQuiz(
            mode = mode,
            pool = pool,
            level = level,
            count = count,
            lang = profile.value.explanationLanguage,
            vocab = vocab,
            kanji = kanji,
            grammar = grammar,
            readings = readings,
            vocabProgress = vocabProgress.value,
            kanjiProgress = kanjiProgress.value,
            grammarProgress = grammarProgress.value,
            customListItemIds = listIds
        )
        _currentQuizMeta.value = mode to level
        _activeQuizQuestions.value = questions
        if (questions.isEmpty()) {
            _toastMessage.value = "No eligible items match this filter yet."
        }
    }

    fun finishQuiz(score: Int, total: Int, weakIds: List<String>, durationSeconds: Int) {
        viewModelScope.launch {
            val (mode, level) = _currentQuizMeta.value
            val accuracy = if (total > 0) (score.toDouble() / total) * 100.0 else 0.0
            val record = QuizRecord(
                id = "q_${UUID.randomUUID().toString().take(10)}",
                mode = mode.name,
                jlptLevel = level ?: profile.value.jlptLevel,
                score = score,
                total = total.coerceAtLeast(1),
                accuracy = accuracy,
                weakIds = weakIds.distinct().take(50),
                durationSeconds = durationSeconds.coerceAtLeast(1),
                completedAtMillis = System.currentTimeMillis()
            )
            repository.saveQuizRecord(record)
        }
    }

    fun clearActiveQuiz() {
        _activeQuizQuestions.value = emptyList()
    }

    // ==================== VOCAB CATALOG IMPORT ====================
    fun importVocabPackJson(rawJson: String, onDone: (Result<Int>) -> Unit = {}) {
        viewModelScope.launch {
            val res = repository.importVocabPackJson(rawJson)
            res.onSuccess { count ->
                _toastMessage.value = "Imported $count vocabulary entries"
            }.onFailure { err ->
                _toastMessage.value = "Import failed: ${err.message ?: "invalid JSON"}"
            }
            onDone(res)
        }
    }

    // ==================== READING NOTES & JOURNAL ====================
    fun saveReadingNote(record: ReadingNoteRecord) {
        viewModelScope.launch {
            repository.saveReadingNote(record)
            if (record.completed) {
                repository.recordActivity(minutesDelta = maxOf(1, record.timeSpentSeconds / 60))
            }
            _toastMessage.value = "Reading progress saved"
        }
    }

    fun saveJournalEntry(
        id: String? = null,
        title: String,
        bodyJapanese: String,
        translationNote: String,
        jlptLevel: JlptLevel
    ) {
        if (title.isBlank() && bodyJapanese.isBlank()) return
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val existing = id?.let { target -> journalEntries.value.firstOrNull { it.id == target } }
            val record = JournalEntryRecord(
                id = existing?.id ?: "jr_${UUID.randomUUID().toString().take(10)}",
                title = title.trim().take(120).ifBlank { "Journal Entry" },
                bodyJapanese = bodyJapanese.trim().take(4000),
                translationNote = translationNote.trim().take(2000),
                jlptLevel = jlptLevel,
                createdAtMillis = existing?.createdAtMillis ?: now,
                updatedAtMillis = now
            )
            repository.saveJournalEntry(record)
            repository.recordActivity(minutesDelta = 2)
            _toastMessage.value = "Journal entry saved"
        }
    }

    fun deleteJournalEntry(id: String) {
        viewModelScope.launch {
            repository.deleteJournalEntry(id)
            _toastMessage.value = "Entry deleted"
        }
    }

    fun recordMockExamResult(level: JlptLevel, score: Int, total: Int, weakIds: List<String>, durationSeconds: Int) {
        viewModelScope.launch {
            val accuracy = if (total > 0) (score.toDouble() / total) * 100.0 else 0.0
            val record = QuizRecord(
                id = "mock_${UUID.randomUUID().toString().take(10)}",
                mode = "MOCK_EXAM_${level.label}",
                jlptLevel = level,
                score = score,
                total = total.coerceAtLeast(1),
                accuracy = accuracy,
                weakIds = weakIds.distinct().take(50),
                durationSeconds = durationSeconds.coerceAtLeast(1),
                completedAtMillis = System.currentTimeMillis()
            )
            repository.saveQuizRecord(record)
        }
    }

    // ==================== BACKUP & ACCOUNT ====================
    suspend fun exportJson(): String = repository.exportBackupJson()
    suspend fun exportCsv(): String = repository.exportVocabCsv()
    suspend fun importJson(content: String): Result<Int> = repository.importBackupJson(content)
    suspend fun deleteAccountData(): Result<Unit> {
        val result = repository.clearLocalAndRemoteAccountData()
        _onboardingCompleted.value = false
        return result
    }
}
