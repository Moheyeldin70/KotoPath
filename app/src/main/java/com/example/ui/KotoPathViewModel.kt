package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.repository.KotoPathRepository
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.BookmarkItem
import com.example.domain.BookmarkKind
import com.example.domain.CustomList
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.KanjiProgress
import com.example.domain.NavPosition
import com.example.domain.QuizEngine
import com.example.domain.QuizMode
import com.example.domain.QuizPool
import com.example.domain.QuizQuestion
import com.example.domain.QuizRecord
import com.example.domain.ReadingDisplayMode
import com.example.domain.ReviewRating
import com.example.domain.SrsEngine
import com.example.domain.SrsStatus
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
    val vocabContentVersion: StateFlow<String> = repository.vocabContentVersion
    val vocabImportStatus: StateFlow<String?> = repository.vocabImportStatus
    val vocab: List<VocabEntry>
        get() = repository.vocab
    val kanji = repository.kanji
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
    fun reviewVocab(entryId: String, rating: ReviewRating) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            val wasNew = current.status == SrsStatus.NEW
            val res = SrsEngine.review(
                currentStatus = current.status,
                difficulty = current.difficulty,
                stability = current.stability,
                easeFactor = current.easeFactor,
                reps = current.reps,
                lapses = current.lapses,
                lastReviewAtMillis = current.lastReviewAtMillis,
                rating = rating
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
            repository.recordActivity(
                reviewsDelta = 1,
                newWordsDelta = if (wasNew) 1 else 0,
                minutesDelta = 0
            )
        }
    }

    fun setVocabKnown(entryId: String, known: Boolean) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(
                current.copy(
                    known = known,
                    status = if (known) SrsStatus.MASTERED else SrsStatus.NEW,
                    intervalDays = if (known) 30 else 0,
                    stability = if (known) 30.0 else 0.0,
                    dueAtMillis = if (known) System.currentTimeMillis() + 30L * 86_400_000L else 0L
                )
            )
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
            repository.saveVocabProgress(current.copy(status = if (suspended) SrsStatus.SUSPENDED else SrsStatus.NEW))
        }
    }

    fun resetVocab(entryId: String) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(
                VocabProgress(entryId = entryId, favorite = current.favorite, note = current.note)
            )
        }
    }

    fun saveVocabNote(entryId: String, note: String) {
        viewModelScope.launch {
            val current = vocabProgress.value[entryId] ?: VocabProgress(entryId = entryId)
            repository.saveVocabProgress(current.copy(note = note.take(1000)))
            _toastMessage.value = "Note saved"
        }
    }

    // ==================== KANJI SRS & TRACING ====================
    fun reviewKanji(entryId: String, rating: ReviewRating) {
        viewModelScope.launch {
            val current = kanjiProgress.value[entryId] ?: KanjiProgress(entryId = entryId)
            val res = SrsEngine.review(
                currentStatus = current.status,
                difficulty = current.difficulty,
                stability = current.stability,
                easeFactor = current.easeFactor,
                reps = current.reps,
                lapses = current.lapses,
                lastReviewAtMillis = current.lastReviewAtMillis,
                rating = rating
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
