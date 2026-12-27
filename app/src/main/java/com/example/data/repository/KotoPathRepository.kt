package com.example.data.repository

import android.content.res.AssetManager
import com.example.data.curriculum.ComparisonSeed
import com.example.data.curriculum.GrammarSeed
import com.example.data.curriculum.KanjiJsonImporter
import com.example.data.curriculum.KanjiSeed
import com.example.data.curriculum.ReadingSeed
import com.example.data.curriculum.VocabJsonImporter
import com.example.data.curriculum.VocabSeed
import com.example.data.local.BookmarkEntity
import com.example.data.local.CustomListEntity
import com.example.data.local.FsrsWeightsBackupEntity
import com.example.data.local.GrammarProgressEntity
import com.example.data.local.JournalEntryEntity
import com.example.data.local.KanjiProgressEntity
import com.example.data.local.KotoPathDao
import com.example.data.local.PreferencesStore
import com.example.data.local.QuizRecordEntity
import com.example.data.local.ReadingNoteEntity
import com.example.data.local.ReviewLogEntity
import com.example.data.local.SrsCardEntity
import com.example.data.local.StudyLogEntity
import com.example.data.local.VocabCatalogEntity
import com.example.data.local.VocabCatalogMetaEntity
import com.example.data.local.VocabCategoryEntity
import com.example.data.local.VocabProgressEntity
import com.example.data.remote.FirestoreSyncService
import com.example.domain.BookmarkItem
import com.example.domain.BookmarkKind
import com.example.domain.CustomList
import com.example.domain.FsrsWeightsBackup
import com.example.domain.GrammarProgress
import com.example.domain.JlptLevel
import com.example.domain.JournalEntryRecord
import com.example.domain.KanjiEntry
import com.example.domain.KanjiProgress
import com.example.domain.QuizRecord
import com.example.domain.ReadingNoteRecord
import com.example.domain.ReviewLogRecord
import com.example.domain.SrsCardRecord
import com.example.domain.SrsStatus
import com.example.domain.StudyLog
import com.example.domain.UserProfile
import com.example.domain.VocabEntry
import com.example.domain.VocabKanjiGraph
import com.example.domain.VocabProgress
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class KotoPathRepository(
    private val dao: KotoPathDao,
    private val prefs: PreferencesStore,
    private val remote: FirestoreSyncService,
    private val userId: String,
    val isGuest: Boolean = false,
    private val assetManager: AssetManager? = null
) {
    private val cloudEnabled: Boolean
        get() = !isGuest && userId.isNotBlank()

    private fun List<VocabEntry>.sortedByLevel(): List<VocabEntry> =
        sortedWith(compareBy({ it.jlptLevel.rank }, { it.id }))

    private val _vocabState = MutableStateFlow(VocabSeed.entries.sortedByLevel())
    val vocabState: StateFlow<List<VocabEntry>> = _vocabState.asStateFlow()

    private val _kanjiState = MutableStateFlow(KanjiSeed.entries)
    val kanjiState: StateFlow<List<KanjiEntry>> = _kanjiState.asStateFlow()

    private val _graphState = MutableStateFlow(VocabKanjiGraph(_vocabState.value, _kanjiState.value))
    val graphState: StateFlow<VocabKanjiGraph> = _graphState.asStateFlow()

    private fun refreshGraph() {
        _graphState.value = VocabKanjiGraph(_vocabState.value, _kanjiState.value)
    }

    private val _vocabContentVersion = MutableStateFlow("1.0.0-seed")
    val vocabContentVersion: StateFlow<String> = _vocabContentVersion.asStateFlow()

    private val _vocabImportStatus = MutableStateFlow<String?>(null)
    val vocabImportStatus: StateFlow<String?> = _vocabImportStatus.asStateFlow()

    // Live curriculum getters backed by the reactive Room/JSON catalogs
    val vocab: List<VocabEntry>
        get() = _vocabState.value
    val kanji: List<KanjiEntry>
        get() = _kanjiState.value
    val grammar = GrammarSeed.lessons
    val grammarComparisons = ComparisonSeed.grammarComparisons
    val wordComparisons = ComparisonSeed.wordComparisons
    val readings = ReadingSeed.passages

    suspend fun initializeVocabCatalog() = withContext(Dispatchers.IO) {
        try {
            val am = assetManager
            // Always ensure complete official 2,136 Jōyō Kanji dataset is merged with KanjiSeed
            if (am != null) {
                val loadedKanji = KanjiJsonImporter.loadFromAssets(am, KanjiSeed.entries)
                if (loadedKanji.entries.isNotEmpty()) {
                    _kanjiState.value = loadedKanji.entries
                }
            }

            val existingMeta = dao.getCatalogMeta("bundled")
            val existingCount = dao.countCatalog()
            val assetVersion = if (am != null) VocabJsonImporter.readManifestVersion(am) else null

            if (existingCount > 0 && (assetVersion == null || existingMeta?.contentVersion == assetVersion)) {
                val decoded = dao.getAllCatalogEntries().mapNotNull { VocabJsonImporter.decodeEntryJson(it.payloadJson) }
                if (decoded.isNotEmpty()) {
                    _vocabState.value = decoded.sortedByLevel()
                    refreshGraph()
                    _vocabContentVersion.value = existingMeta?.contentVersion ?: VocabJsonImporter.DEFAULT_CONTENT_VERSION
                    _vocabImportStatus.value = "Loaded ${decoded.size} vocab · ${_kanjiState.value.size} kanji"
                    return@withContext
                }
            }

            if (am != null) {
                val loaded = VocabJsonImporter.loadFromAssets(am)
                if (loaded.entries.isNotEmpty()) {
                    val catalogEntities = loaded.entries.map { it.toCatalogEntity(loaded.contentVersion) }
                    val categoryEntities = loaded.entries.flatMap { e ->
                        e.allCategories.map { cat -> VocabCategoryEntity(e.id, cat) }
                    }
                    dao.mergeCatalogTransactional(
                        items = catalogEntities,
                        categories = categoryEntities,
                        meta = VocabCatalogMetaEntity(
                            key = "bundled",
                            contentVersion = loaded.contentVersion,
                            entryCount = loaded.entries.size,
                            importedAtMillis = System.currentTimeMillis()
                        )
                    )
                    val merged = dao.getAllCatalogEntries().mapNotNull { VocabJsonImporter.decodeEntryJson(it.payloadJson) }
                    _vocabState.value = (if (merged.isNotEmpty()) merged else loaded.entries).sortedByLevel()
                    refreshGraph()
                    _vocabContentVersion.value = loaded.contentVersion
                    _vocabImportStatus.value = buildString {
                        append("Imported ${loaded.entries.size} vocab · ${_kanjiState.value.size} kanji (v${loaded.contentVersion})")
                        if (loaded.skippedCount > 0) append(" • ${loaded.skippedCount} skipped")
                    }
                    return@withContext
                }
            }

            refreshGraph()
            _vocabImportStatus.value = "Using bundled fallback (${VocabSeed.entries.size} vocab · ${_kanjiState.value.size} kanji)"
        } catch (e: Exception) {
            refreshGraph()
            _vocabImportStatus.value = "Catalog fallback active: ${e.message ?: "load error"}"
        }
    }

    suspend fun importVocabPackJson(rawJson: String): Result<Int> = withContext(Dispatchers.IO) {
        try {
            val parsed = VocabJsonImporter.parsePackJson(rawJson)
            if (parsed.entries.isEmpty()) {
                return@withContext Result.failure(IllegalArgumentException("No valid vocabulary entries found in JSON."))
            }
            val catalogEntities = parsed.entries.map { it.toCatalogEntity(parsed.contentVersion) }
            val categoryEntities = parsed.entries.flatMap { e ->
                e.allCategories.map { cat -> VocabCategoryEntity(e.id, cat) }
            }
            dao.mergeCatalogTransactional(
                items = catalogEntities,
                categories = categoryEntities,
                meta = VocabCatalogMetaEntity(
                    key = "runtime_import",
                    contentVersion = parsed.contentVersion,
                    entryCount = parsed.entries.size,
                    importedAtMillis = System.currentTimeMillis()
                )
            )
            val merged = dao.getAllCatalogEntries().mapNotNull { VocabJsonImporter.decodeEntryJson(it.payloadJson) }
            if (merged.isNotEmpty()) {
                _vocabState.value = merged.sortedByLevel()
                refreshGraph()
            }
            _vocabImportStatus.value = "Imported ${parsed.entries.size} runtime entries" +
                if (parsed.skippedCount > 0) " (${parsed.skippedCount} skipped)" else ""
            Result.success(parsed.entries.size)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun VocabEntry.toCatalogEntity(version: String) = VocabCatalogEntity(
        id = id,
        word = word,
        reading = reading,
        romaji = romaji,
        jlptLevel = jlptLevel.name,
        topic = topic,
        verificationStatus = verificationStatus.name,
        contentVersion = version,
        payloadJson = VocabJsonImporter.encodeEntryJson(this)
    )

    val profileFlow: Flow<UserProfile> = prefs.profileFlow
    val vocabProgressFlow: Flow<Map<String, VocabProgress>> =
        dao.observeVocabProgress().map { list -> list.associate { it.entryId to it.toDomain() } }
    val kanjiProgressFlow: Flow<Map<String, KanjiProgress>> =
        dao.observeKanjiProgress().map { list -> list.associate { it.entryId to it.toDomain() } }
    val grammarProgressFlow: Flow<Map<String, GrammarProgress>> =
        dao.observeGrammarProgress().map { list -> list.associate { it.entryId to it.toDomain() } }
    val bookmarksFlow: Flow<List<BookmarkItem>> =
        dao.observeBookmarks().map { list -> list.map { it.toDomain() } }
    val customListsFlow: Flow<List<CustomList>> =
        dao.observeCustomLists().map { list -> list.map { it.toDomain() } }
    val quizHistoryFlow: Flow<List<QuizRecord>> =
        dao.observeQuizHistory().map { list -> list.map { it.toDomain() } }
    val studyLogsFlow: Flow<List<StudyLog>> =
        dao.observeStudyLogs().map { list -> list.map { it.toDomain() } }
    val srsCardsFlow: Flow<Map<String, SrsCardRecord>> =
        dao.observeSrsCards().map { list -> list.associate { it.cardKey to it.toDomain() } }
    val reviewLogsFlow: Flow<List<ReviewLogRecord>> =
        dao.observeReviewLogs().map { list -> list.map { it.toDomain() } }
    val readingNotesFlow: Flow<Map<String, ReadingNoteRecord>> =
        dao.observeReadingNotes().map { list -> list.associate { it.passageId to it.toDomain() } }
    val journalEntriesFlow: Flow<List<JournalEntryRecord>> =
        dao.observeJournalEntries().map { list -> list.map { it.toDomain() } }
    val fsrsBackupsFlow: Flow<List<FsrsWeightsBackup>> =
        dao.observeFsrsBackups().map { list -> list.map { it.toDomain() } }

    fun observeRemoteProfile(): Flow<UserProfile?> =
        if (cloudEnabled) remote.observeProfile(userId) else emptyFlow()

    fun todayKey(nowMillis: Long = System.currentTimeMillis()): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date(nowMillis))

    suspend fun saveLocalProfileOnly(profile: UserProfile) {
        prefs.saveProfile(profile)
    }

    suspend fun saveProfile(profile: UserProfile): Result<Unit> {
        prefs.saveProfile(profile)
        return if (cloudEnabled) remote.upsertProfile(userId, profile) else Result.success(Unit)
    }

    suspend fun saveVocabProgress(item: VocabProgress): Result<Unit> {
        val stamped = item.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertVocab(VocabProgressEntity.fromDomain(stamped, synced = false))
        if (!cloudEnabled) return Result.success(Unit)
        val res = remote.upsertVocabProgress(userId, stamped)
        if (res.isSuccess) dao.upsertVocab(VocabProgressEntity.fromDomain(stamped, synced = true))
        return res
    }

    suspend fun saveKanjiProgress(item: KanjiProgress): Result<Unit> {
        val stamped = item.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertKanji(KanjiProgressEntity.fromDomain(stamped, synced = false))
        if (!cloudEnabled) return Result.success(Unit)
        val res = remote.upsertKanjiProgress(userId, stamped)
        if (res.isSuccess) dao.upsertKanji(KanjiProgressEntity.fromDomain(stamped, synced = true))
        return res
    }

    suspend fun saveGrammarProgress(item: GrammarProgress): Result<Unit> {
        val stamped = item.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertGrammar(GrammarProgressEntity.fromDomain(stamped, synced = false))
        if (!cloudEnabled) return Result.success(Unit)
        val res = remote.upsertGrammarProgress(userId, stamped)
        if (res.isSuccess) dao.upsertGrammar(GrammarProgressEntity.fromDomain(stamped, synced = true))
        return res
    }

    suspend fun toggleBookmark(entryId: String, kind: BookmarkKind, existing: BookmarkItem?): Result<Unit> {
        val id = existing?.id ?: "${kind.name.lowercase()}_$entryId"
        return if (existing != null && existing.favorite) {
            dao.deleteBookmark(id)
            if (cloudEnabled) remote.deleteBookmark(userId, id) else Result.success(Unit)
        } else {
            val item = BookmarkItem(id, entryId, kind, favorite = true, note = existing?.note ?: "", updatedAtMillis = System.currentTimeMillis())
            dao.upsertBookmark(BookmarkEntity.fromDomain(item, synced = false))
            if (!cloudEnabled) return Result.success(Unit)
            val res = remote.upsertBookmark(userId, item)
            if (res.isSuccess) dao.upsertBookmark(BookmarkEntity.fromDomain(item, synced = true))
            res
        }
    }

    suspend fun saveCustomList(list: CustomList): Result<Unit> {
        val stamped = list.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertCustomList(CustomListEntity.fromDomain(stamped, synced = false))
        if (!cloudEnabled) return Result.success(Unit)
        val res = remote.upsertCustomList(userId, stamped)
        if (res.isSuccess) dao.upsertCustomList(CustomListEntity.fromDomain(stamped, synced = true))
        return res
    }

    suspend fun deleteCustomList(listId: String): Result<Unit> {
        dao.deleteCustomList(listId)
        return if (cloudEnabled) remote.deleteCustomList(userId, listId) else Result.success(Unit)
    }

    suspend fun saveQuizRecord(record: QuizRecord): Result<Unit> {
        dao.upsertQuiz(QuizRecordEntity.fromDomain(record, synced = false))
        val res = if (cloudEnabled) {
            val r = remote.createQuizRecord(userId, record)
            if (r.isSuccess) dao.upsertQuiz(QuizRecordEntity.fromDomain(record, synced = true))
            r
        } else {
            Result.success(Unit)
        }
        recordActivity(quizzesDelta = 1, minutesDelta = maxOf(1, record.durationSeconds / 60))
        return res
    }

    suspend fun saveSrsCard(record: SrsCardRecord) {
        val stamped = record.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertSrsCard(SrsCardEntity.fromDomain(stamped, synced = false))
        if (cloudEnabled) {
            val res = remote.upsertSrsCard(userId, stamped)
            if (res.isSuccess) dao.upsertSrsCard(SrsCardEntity.fromDomain(stamped, synced = true))
        }
    }

    suspend fun insertReviewLog(log: ReviewLogRecord) {
        dao.insertReviewLog(ReviewLogEntity.fromDomain(log, synced = false))
        if (cloudEnabled) {
            val res = remote.createReviewLog(userId, log)
            if (res.isSuccess) dao.insertReviewLog(ReviewLogEntity.fromDomain(log, synced = true))
        }
    }

    suspend fun getAllReviewLogsAsc(): List<ReviewLogRecord> =
        dao.getAllReviewLogsAsc().map { it.toDomain() }

    suspend fun saveFsrsBackup(backup: FsrsWeightsBackup) {
        dao.insertFsrsBackup(FsrsWeightsBackupEntity.fromDomain(backup))
    }

    suspend fun saveReadingNote(note: ReadingNoteRecord) {
        val stamped = note.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertReadingNote(ReadingNoteEntity.fromDomain(stamped, synced = false))
        if (cloudEnabled) {
            val res = remote.upsertReadingNote(userId, stamped)
            if (res.isSuccess) dao.upsertReadingNote(ReadingNoteEntity.fromDomain(stamped, synced = true))
        }
    }

    suspend fun saveJournalEntry(entry: JournalEntryRecord) {
        val stamped = entry.copy(updatedAtMillis = System.currentTimeMillis())
        dao.upsertJournalEntry(JournalEntryEntity.fromDomain(stamped, synced = false))
        if (cloudEnabled) {
            val res = remote.upsertJournalEntry(userId, stamped)
            if (res.isSuccess) dao.upsertJournalEntry(JournalEntryEntity.fromDomain(stamped, synced = true))
        }
    }

    suspend fun deleteJournalEntry(id: String) {
        dao.deleteJournalEntry(id)
        if (cloudEnabled) remote.deleteJournalEntry(userId, id)
    }

    suspend fun recordActivity(
        reviewsDelta: Int = 0,
        newWordsDelta: Int = 0,
        kanjiDelta: Int = 0,
        grammarDelta: Int = 0,
        minutesDelta: Int = 1,
        quizzesDelta: Int = 0
    ) {
        val key = todayKey()
        val current = dao.getStudyLog(key)?.toDomain() ?: StudyLog(dateKey = key)
        val updated = current.copy(
            reviewsCompleted = current.reviewsCompleted + reviewsDelta,
            newWordsLearned = current.newWordsLearned + newWordsDelta,
            kanjiPracticed = current.kanjiPracticed + kanjiDelta,
            grammarCompleted = current.grammarCompleted + grammarDelta,
            studyMinutes = current.studyMinutes + minutesDelta,
            quizzesTaken = current.quizzesTaken + quizzesDelta,
            updatedAtMillis = System.currentTimeMillis()
        )
        dao.upsertStudyLog(StudyLogEntity.fromDomain(updated, synced = false))
        if (cloudEnabled) {
            val res = remote.upsertStudyLog(userId, updated)
            if (res.isSuccess) dao.upsertStudyLog(StudyLogEntity.fromDomain(updated, synced = true))
        }

        // Update streak cleanly
        val profile = prefs.profileFlow.first()
        if (profile.lastStudyDate != key) {
            val yesterdayKey = todayKey(System.currentTimeMillis() - 86_400_000L)
            val newStreak = if (profile.lastStudyDate == yesterdayKey) profile.streakDays + 1 else 1
            val longest = maxOf(profile.longestStreak, newStreak)
            saveProfile(profile.copy(streakDays = newStreak, longestStreak = longest, lastStudyDate = key))
        }
    }

    /**
     * Full bidirectional offline-first sync:
     * 1. Push any unsynced local Room records.
     * 2. Pull remote Firestore records and merge using updatedAtMillis (last-write-wins).
     */
    suspend fun syncAll(): Result<Unit> {
        if (!cloudEnabled) return Result.success(Unit)
        var firstError: Throwable? = null

        dao.getUnsyncedVocab().forEach { e ->
            remote.upsertVocabProgress(userId, e.toDomain()).onSuccess {
                dao.upsertVocab(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedKanji().forEach { e ->
            remote.upsertKanjiProgress(userId, e.toDomain()).onSuccess {
                dao.upsertKanji(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedGrammar().forEach { e ->
            remote.upsertGrammarProgress(userId, e.toDomain()).onSuccess {
                dao.upsertGrammar(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedBookmarks().forEach { e ->
            remote.upsertBookmark(userId, e.toDomain()).onSuccess {
                dao.upsertBookmark(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedLists().forEach { e ->
            remote.upsertCustomList(userId, e.toDomain()).onSuccess {
                dao.upsertCustomList(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedQuizzes().forEach { e ->
            remote.createQuizRecord(userId, e.toDomain()).onSuccess {
                dao.upsertQuiz(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedStudyLogs().forEach { e ->
            remote.upsertStudyLog(userId, e.toDomain()).onSuccess {
                dao.upsertStudyLog(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedSrsCards().forEach { e ->
            remote.upsertSrsCard(userId, e.toDomain()).onSuccess {
                dao.upsertSrsCard(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedReviewLogs().forEach { e ->
            remote.createReviewLog(userId, e.toDomain()).onSuccess {
                dao.insertReviewLog(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedReadingNotes().forEach { e ->
            remote.upsertReadingNote(userId, e.toDomain()).onSuccess {
                dao.upsertReadingNote(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }
        dao.getUnsyncedJournalEntries().forEach { e ->
            remote.upsertJournalEntry(userId, e.toDomain()).onSuccess {
                dao.upsertJournalEntry(e.copy(synced = true))
            }.onFailure { if (firstError == null) firstError = it }
        }

        // Pull and conflict-resolve via updatedAtMillis
        remote.pullVocabProgress(userId).onSuccess { list ->
            val localMap = dao.observeVocabProgress().first().associateBy { it.entryId }
            list.forEach { r ->
                val loc = localMap[r.entryId]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertVocab(VocabProgressEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullKanjiProgress(userId).onSuccess { list ->
            val localMap = dao.observeKanjiProgress().first().associateBy { it.entryId }
            list.forEach { r ->
                val loc = localMap[r.entryId]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertKanji(KanjiProgressEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullGrammarProgress(userId).onSuccess { list ->
            val localMap = dao.observeGrammarProgress().first().associateBy { it.entryId }
            list.forEach { r ->
                val loc = localMap[r.entryId]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertGrammar(GrammarProgressEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullBookmarks(userId).onSuccess { list ->
            list.forEach { dao.upsertBookmark(BookmarkEntity.fromDomain(it, synced = true)) }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullCustomLists(userId).onSuccess { list ->
            val localMap = dao.observeCustomLists().first().associateBy { it.id }
            list.forEach { r ->
                val loc = localMap[r.id]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertCustomList(CustomListEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullQuizHistory(userId).onSuccess { list ->
            list.forEach { dao.upsertQuiz(QuizRecordEntity.fromDomain(it, synced = true)) }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullStudyLogs(userId).onSuccess { list ->
            val localMap = dao.observeStudyLogs().first().associateBy { it.dateKey }
            list.forEach { r ->
                val loc = localMap[r.dateKey]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertStudyLog(StudyLogEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullSrsCards(userId).onSuccess { list ->
            val localMap = dao.observeSrsCards().first().associateBy { it.cardKey }
            list.forEach { r ->
                val loc = localMap[r.cardKey]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertSrsCard(SrsCardEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        // Append-only immutable review logs merge safely by unique ID (no overwrites, no data loss)
        remote.pullReviewLogs(userId).onSuccess { list ->
            list.forEach { r -> dao.insertReviewLog(ReviewLogEntity.fromDomain(r, synced = true)) }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullReadingNotes(userId).onSuccess { list ->
            val localMap = dao.observeReadingNotes().first().associateBy { it.passageId }
            list.forEach { r ->
                val loc = localMap[r.passageId]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertReadingNote(ReadingNoteEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        remote.pullJournalEntries(userId).onSuccess { list ->
            val localMap = dao.observeJournalEntries().first().associateBy { it.id }
            list.forEach { r ->
                val loc = localMap[r.id]
                if (loc == null || r.updatedAtMillis >= loc.updatedAtMillis) {
                    dao.upsertJournalEntry(JournalEntryEntity.fromDomain(r, synced = true))
                }
            }
        }.onFailure { if (firstError == null) firstError = it }

        return if (firstError == null) Result.success(Unit) else Result.failure(firstError!!)
    }

    suspend fun exportBackupJson(): String {
        val profile = prefs.profileFlow.first()
        val vp = dao.observeVocabProgress().first()
        val kp = dao.observeKanjiProgress().first()
        val gp = dao.observeGrammarProgress().first()
        val lists = dao.observeCustomLists().first()
        val root = JSONObject().apply {
            put("app", "KotoPath")
            put("version", 1)
            put("exportedAt", System.currentTimeMillis())
            put("jlptLevel", profile.jlptLevel.name)
            put("dailyNewVocab", profile.dailyNewVocab)
            put("dailyReviews", profile.dailyReviews)
            put("dailyNewKanji", profile.dailyNewKanji)
            put("vocabProgress", JSONArray().apply {
                vp.forEach { e ->
                    put(JSONObject().apply {
                        put("entryId", e.entryId); put("status", e.status)
                        put("difficulty", e.difficulty); put("stability", e.stability)
                        put("intervalDays", e.intervalDays); put("easeFactor", e.easeFactor)
                        put("reps", e.reps); put("lapses", e.lapses)
                        put("dueAtMillis", e.dueAtMillis); put("lastReviewAtMillis", e.lastReviewAtMillis)
                        put("favorite", e.favorite); put("known", e.known)
                        put("note", e.note); put("updatedAtMillis", e.updatedAtMillis)
                    })
                }
            })
            put("kanjiProgress", JSONArray().apply {
                kp.forEach { e ->
                    put(JSONObject().apply {
                        put("entryId", e.entryId); put("status", e.status)
                        put("practicedCount", e.practicedCount); put("favorite", e.favorite)
                        put("note", e.note); put("updatedAtMillis", e.updatedAtMillis)
                    })
                }
            })
            put("grammarProgress", JSONArray().apply {
                gp.forEach { e ->
                    put(JSONObject().apply {
                        put("entryId", e.entryId); put("completed", e.completed)
                        put("masteryPercent", e.masteryPercent); put("favorite", e.favorite)
                        put("note", e.note); put("updatedAtMillis", e.updatedAtMillis)
                    })
                }
            })
            put("customLists", JSONArray().apply {
                lists.forEach { l ->
                    put(JSONObject().apply {
                        put("id", l.id); put("title", l.title); put("description", l.description)
                        put("category", l.category); put("itemIds", JSONArray(l.itemIdsCsv.split("|").filter { it.isNotBlank() }))
                    })
                }
            })
        }
        return root.toString(2)
    }

    suspend fun importBackupJson(jsonString: String): Result<Int> = try {
        val root = JSONObject(jsonString)
        var count = 0
        root.optJSONArray("vocabProgress")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val vp = VocabProgress(
                    entryId = o.getString("entryId"),
                    status = SrsStatus.fromName(o.optString("status")),
                    difficulty = o.optDouble("difficulty", 5.0),
                    stability = o.optDouble("stability", 0.0),
                    intervalDays = o.optInt("intervalDays", 0),
                    easeFactor = o.optDouble("easeFactor", 2.5),
                    reps = o.optInt("reps", 0),
                    lapses = o.optInt("lapses", 0),
                    dueAtMillis = o.optLong("dueAtMillis", 0L),
                    lastReviewAtMillis = o.optLong("lastReviewAtMillis", 0L),
                    favorite = o.optBoolean("favorite", false),
                    known = o.optBoolean("known", false),
                    note = o.optString("note", ""),
                    updatedAtMillis = System.currentTimeMillis()
                )
                saveVocabProgress(vp)
                count++
            }
        }
        root.optJSONArray("grammarProgress")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                saveGrammarProgress(
                    GrammarProgress(
                        entryId = o.getString("entryId"),
                        completed = o.optBoolean("completed", false),
                        masteryPercent = o.optInt("masteryPercent", 0),
                        favorite = o.optBoolean("favorite", false),
                        note = o.optString("note", ""),
                        updatedAtMillis = System.currentTimeMillis()
                    )
                )
                count++
            }
        }
        Result.success(count)
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun exportVocabCsv(): String {
        val progress = vocabProgressFlow.first()
        val sb = StringBuilder()
        sb.appendLine("id,word,reading,romaji,jlpt,english,arabic,status,known,favorite,note")
        vocab.forEach { v ->
            val p = progress[v.id]
            val note = (p?.note ?: "").replace("\"", "\"\"")
            val en = v.meanings.en.replace("\"", "\"\"")
            val ar = v.meanings.ar.replace("\"", "\"\"")
            sb.appendLine("${v.id},\"${v.word}\",\"${v.reading}\",\"${v.romaji}\",${v.jlptLevel.label},\"$en\",\"$ar\",${p?.status?.name ?: "NEW"},${p?.known ?: false},${p?.favorite ?: false},\"$note\"")
        }
        return sb.toString()
    }

    suspend fun clearLocalAndRemoteAccountData(): Result<Unit> {
        val remoteRes = if (cloudEnabled) remote.deleteAllUserData(userId) else Result.success(Unit)
        dao.clearAllUserData()
        prefs.clear()
        return remoteRes
    }
}
