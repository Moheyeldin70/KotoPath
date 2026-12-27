package com.example.data.remote

import android.content.Context
import com.example.R
import com.example.domain.AppLanguage
import com.example.domain.AppRoute
import com.example.domain.BookmarkItem
import com.example.domain.BookmarkKind
import com.example.domain.CardEntityType
import com.example.domain.CustomList
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.JournalEntryRecord
import com.example.domain.KanjiProgress
import com.example.domain.NavPosition
import com.example.domain.QuizRecord
import com.example.domain.ReadingDisplayMode
import com.example.domain.ReadingNoteRecord
import com.example.domain.ReviewDirection
import com.example.domain.ReviewLogRecord
import com.example.domain.ReviewRating
import com.example.domain.SrsCardRecord
import com.example.domain.SrsCardType
import com.example.domain.SrsStatus
import com.example.domain.SrsTrack
import com.example.domain.StudyLog
import com.example.domain.ThemeMode
import com.example.domain.UserProfile
import com.example.domain.VocabProgress
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class FirestoreSyncService(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String =
        auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")

    private fun userDoc(uid: String) = db.collection("users").document(uid)

    fun observeProfile(userId: String): Flow<UserProfile?> =
        userDoc(userId).snapshots()
            .map { snap -> if (snap.exists()) snap.toUserProfile() else null }
            .catch { error ->
                val fsErr = generateSequence(error) { it.cause }.filterIsInstance<FirebaseFirestoreException>().firstOrNull()
                if (fsErr == null && error is CancellationException) throw error
                if (auth.currentUser?.uid == userId) {
                    handleFirestoreError(fsErr ?: error, OperationType.GET, "users/$userId")
                }
                throw error
            }

    suspend fun upsertProfile(userId: String, profile: UserProfile): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user profile write." }
            val ref = userDoc(userId)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any?>(
                "displayName" to profile.displayName.take(80).ifBlank { "Learner" },
                "email" to profile.email?.take(160),
                "photoUrl" to profile.photoUrl?.take(500),
                "jlptLevel" to profile.jlptLevel.name,
                "uiLanguage" to profile.uiLanguage.code,
                "explanationLanguage" to profile.explanationLanguage.code,
                "themeMode" to profile.themeMode.name,
                "accentHex" to profile.accentHex.take(7).ifBlank { "#FF6500" },
                "navPosition" to profile.navPosition.name,
                "startDestination" to profile.startDestination.route,
                "continueLastPage" to profile.continueLastPage,
                "lastRoute" to profile.lastRoute.route,
                "dailyNewVocab" to profile.dailyNewVocab.coerceIn(1, 200),
                "dailyReviews" to profile.dailyReviews.coerceIn(5, 1000),
                "dailyNewKanji" to profile.dailyNewKanji.coerceIn(1, 100),
                "sessionMinutes" to profile.sessionMinutes.coerceIn(5, 240),
                "readingDisplayMode" to profile.readingDisplayMode.name,
                "showRomaji" to profile.readingDisplayMode.showsRomaji,
                "showFurigana" to profile.readingDisplayMode.showsFurigana,
                "fontScale" to profile.fontScale.toDouble().coerceIn(0.8, 1.5),
                "reducedMotion" to profile.reducedMotion,
                "streakDays" to profile.streakDays.coerceIn(0, 10000),
                "longestStreak" to profile.longestStreak.coerceIn(0, 10000),
                "lastStudyDate" to profile.lastStudyDate.take(12),
                "onboardingDone" to profile.onboardingDone,
                "reminderEnabled" to profile.reminderEnabled,
                "reminderHour" to profile.reminderHour.coerceIn(0, 23),
                "reminderMinute" to profile.reminderMinute.coerceIn(0, 59),
                "dailyNewGrammar" to profile.dailyNewGrammar.coerceIn(0, 50),
                "dailyNewExpressions" to profile.dailyNewExpressions.coerceIn(0, 100),
                "maxReviewsPerDay" to profile.maxReviewsPerDay.coerceIn(10, 2000),
                "desiredRetention" to profile.desiredRetention.coerceIn(0.70, 0.97),
                "maxIntervalDays" to profile.maxIntervalDays.coerceIn(7, 36500),
                "learningStepsCsv" to profile.learningStepsCsv.take(80),
                "relearningStepsCsv" to profile.relearningStepsCsv.take(80),
                "enableFsrs" to profile.enableFsrs,
                "enableFuzzing" to profile.enableFuzzing,
                "fsrsWeightsCsv" to profile.fsrsWeightsCsv.take(400),
                "previousFsrsWeightsCsv" to profile.previousFsrsWeightsCsv.take(400),
                "fsrsWeightsVersion" to profile.fsrsWeightsVersion.take(64).ifBlank { "fsrs6-default" },
                "lastFsrsOptimizedAtMillis" to profile.lastFsrsOptimizedAtMillis.coerceAtLeast(0L),
                "enabledTracksCsv" to profile.enabledTracksCsv.take(200),
                "enabledCardTypesCsv" to profile.enabledCardTypesCsv.take(1000),
                "recoveryModeEnabled" to profile.recoveryModeEnabled,
                "studyDaysMask" to profile.studyDaysMask.coerceIn(0, 127),
                "audioOfflineOnly" to profile.audioOfflineOnly,
                "newCardOrder" to profile.newCardOrder,
                "reviewOrder" to profile.reviewOrder,
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }.toMutableMap()

            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertVocabProgress(userId: String, item: VocabProgress): Result<Unit> {
        val path = "users/$userId/vocabProgress/${item.entryId}"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user write." }
            val ref = userDoc(userId).collection("vocabProgress").document(item.entryId)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "status" to item.status.name,
                "difficulty" to item.difficulty.coerceIn(0.0, 10.0),
                "stability" to item.stability.coerceIn(0.0, 36500.0),
                "intervalDays" to item.intervalDays.coerceIn(0, 36500),
                "easeFactor" to item.easeFactor.coerceIn(1.0, 5.0),
                "reps" to item.reps.coerceAtLeast(0),
                "lapses" to item.lapses.coerceAtLeast(0),
                "dueAtMillis" to item.dueAtMillis.coerceAtLeast(0L),
                "lastReviewAtMillis" to item.lastReviewAtMillis.coerceAtLeast(0L),
                "favorite" to item.favorite,
                "known" to item.known,
                "note" to item.note.take(1000),
                "updatedAtMillis" to item.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["entryId"] = item.entryId
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertKanjiProgress(userId: String, item: KanjiProgress): Result<Unit> {
        val path = "users/$userId/kanjiProgress/${item.entryId}"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user write." }
            val ref = userDoc(userId).collection("kanjiProgress").document(item.entryId)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "status" to item.status.name,
                "difficulty" to item.difficulty.coerceIn(0.0, 10.0),
                "stability" to item.stability.coerceIn(0.0, 36500.0),
                "intervalDays" to item.intervalDays.coerceIn(0, 36500),
                "easeFactor" to item.easeFactor.coerceIn(1.0, 5.0),
                "reps" to item.reps.coerceAtLeast(0),
                "lapses" to item.lapses.coerceAtLeast(0),
                "dueAtMillis" to item.dueAtMillis.coerceAtLeast(0L),
                "lastReviewAtMillis" to item.lastReviewAtMillis.coerceAtLeast(0L),
                "practicedCount" to item.practicedCount.coerceAtLeast(0),
                "favorite" to item.favorite,
                "note" to item.note.take(1000),
                "updatedAtMillis" to item.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["entryId"] = item.entryId
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertGrammarProgress(userId: String, item: GrammarProgress): Result<Unit> {
        val path = "users/$userId/grammarProgress/${item.entryId}"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user write." }
            val ref = userDoc(userId).collection("grammarProgress").document(item.entryId)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "completed" to item.completed,
                "masteryPercent" to item.masteryPercent.coerceIn(0, 100),
                "favorite" to item.favorite,
                "note" to item.note.take(1000),
                "status" to item.status.name,
                "known" to item.known,
                "updatedAtMillis" to item.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["entryId"] = item.entryId
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertBookmark(userId: String, item: BookmarkItem): Result<Unit> {
        val path = "users/$userId/bookmarks/${item.id}"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Refusing cross-user write." }
            val ref = userDoc(userId).collection("bookmarks").document(item.id)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "favorite" to item.favorite,
                "note" to item.note.take(1000),
                "updatedAtMillis" to item.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["entryId"] = item.entryId
                payload["kind"] = item.kind.name
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteBookmark(userId: String, id: String): Result<Unit> {
        val path = "users/$userId/bookmarks/$id"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            userDoc(userId).collection("bookmarks").document(id).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertCustomList(userId: String, list: CustomList): Result<Unit> {
        val path = "users/$userId/customLists/${list.id}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("customLists").document(list.id)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "title" to list.title.take(80).ifBlank { "Untitled" },
                "description" to list.description.take(300),
                "category" to list.category.take(32).ifBlank { "VOCAB" },
                "itemIds" to list.itemIds.take(200),
                "updatedAtMillis" to list.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomList(userId: String, listId: String): Result<Unit> {
        val path = "users/$userId/customLists/$listId"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            userDoc(userId).collection("customLists").document(listId).delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, path)
            Result.failure(e)
        }
    }

    suspend fun createQuizRecord(userId: String, record: QuizRecord): Result<Unit> {
        val path = "users/$userId/quizHistory/${record.id}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("quizHistory").document(record.id)
            val existing = ref.get().await()
            if (existing.exists()) return Result.success(Unit)
            val payload = mapOf(
                "mode" to record.mode.take(40).ifBlank { "MIXED" },
                "jlptLevel" to record.jlptLevel.name,
                "score" to record.score.coerceIn(0, record.total.coerceAtLeast(1)),
                "total" to record.total.coerceIn(1, 200),
                "accuracy" to record.accuracy.coerceIn(0.0, 100.0),
                "weakIds" to record.weakIds.take(50),
                "durationSeconds" to record.durationSeconds.coerceIn(0, 86400),
                "completedAtMillis" to record.completedAtMillis.coerceAtLeast(0L),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            ref.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertStudyLog(userId: String, log: StudyLog): Result<Unit> {
        val path = "users/$userId/studyLogs/${log.dateKey}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("studyLogs").document(log.dateKey)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "reviewsCompleted" to log.reviewsCompleted.coerceIn(0, 5000),
                "newWordsLearned" to log.newWordsLearned.coerceIn(0, 1000),
                "kanjiPracticed" to log.kanjiPracticed.coerceIn(0, 1000),
                "grammarCompleted" to log.grammarCompleted.coerceIn(0, 500),
                "studyMinutes" to log.studyMinutes.coerceIn(0, 1440),
                "quizzesTaken" to log.quizzesTaken.coerceIn(0, 500),
                "updatedAtMillis" to log.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["dateKey"] = log.dateKey
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun pullVocabProgress(userId: String): Result<List<VocabProgress>> = try {
        val snaps = userDoc(userId).collection("vocabProgress").get().await()
        Result.success(snaps.documents.mapNotNull { it.toVocabProgress() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/vocabProgress")
        Result.failure(e)
    }

    suspend fun pullKanjiProgress(userId: String): Result<List<KanjiProgress>> = try {
        val snaps = userDoc(userId).collection("kanjiProgress").get().await()
        Result.success(snaps.documents.mapNotNull { it.toKanjiProgress() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/kanjiProgress")
        Result.failure(e)
    }

    suspend fun pullGrammarProgress(userId: String): Result<List<GrammarProgress>> = try {
        val snaps = userDoc(userId).collection("grammarProgress").get().await()
        Result.success(snaps.documents.mapNotNull { it.toGrammarProgress() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/grammarProgress")
        Result.failure(e)
    }

    suspend fun pullBookmarks(userId: String): Result<List<BookmarkItem>> = try {
        val snaps = userDoc(userId).collection("bookmarks").get().await()
        Result.success(snaps.documents.mapNotNull { it.toBookmark() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/bookmarks")
        Result.failure(e)
    }

    suspend fun pullCustomLists(userId: String): Result<List<CustomList>> = try {
        val snaps = userDoc(userId).collection("customLists").get().await()
        Result.success(snaps.documents.mapNotNull { it.toCustomList() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/customLists")
        Result.failure(e)
    }

    suspend fun pullQuizHistory(userId: String): Result<List<QuizRecord>> = try {
        val snaps = userDoc(userId).collection("quizHistory").get().await()
        Result.success(snaps.documents.mapNotNull { it.toQuizRecord() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/quizHistory")
        Result.failure(e)
    }

    suspend fun pullStudyLogs(userId: String): Result<List<StudyLog>> = try {
        val snaps = userDoc(userId).collection("studyLogs").get().await()
        Result.success(snaps.documents.mapNotNull { it.toStudyLog() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/studyLogs")
        Result.failure(e)
    }

    suspend fun upsertSrsCard(userId: String, card: SrsCardRecord): Result<Unit> {
        val path = "users/$userId/srsCards/${card.cardKey}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("srsCards").document(card.cardKey)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any?>(
                "cardKey" to card.cardKey,
                "entityId" to card.entityId,
                "entityType" to card.entityType.name,
                "direction" to card.direction.name,
                "status" to card.status.name,
                "difficulty" to card.difficulty.coerceIn(0.0, 10.0),
                "stability" to card.stability.coerceIn(0.0, 36500.0),
                "intervalDays" to card.intervalDays.coerceIn(0, 36500),
                "easeFactor" to card.easeFactor.coerceIn(1.0, 5.0),
                "reps" to card.reps.coerceAtLeast(0),
                "lapses" to card.lapses.coerceAtLeast(0),
                "learningStepIndex" to card.learningStepIndex.coerceAtLeast(0),
                "step" to card.step,
                "buriedUntilMillis" to card.buriedUntilMillis.coerceAtLeast(0L),
                "track" to card.track.name,
                "cardType" to card.cardType.name,
                "dueAtMillis" to card.dueAtMillis.coerceAtLeast(0L),
                "lastReviewAtMillis" to card.lastReviewAtMillis.coerceAtLeast(0L),
                "createdAtMillis" to card.createdAtMillis.coerceAtLeast(0L),
                "fsrsVersion" to card.fsrsVersion,
                "updatedAtMillis" to card.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }.toMutableMap()
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) { throw e } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun createReviewLog(userId: String, log: ReviewLogRecord): Result<Unit> {
        val path = "users/$userId/reviewLogs/${log.id}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("reviewLogs").document(log.id)
            if (ref.get().await().exists()) return Result.success(Unit)
            val payload = mapOf(
                "entityId" to log.entityId,
                "entityType" to log.entityType.name,
                "direction" to log.direction.name,
                "rating" to log.rating.value.coerceIn(1, 4),
                "stateBefore" to log.stateBefore.name,
                "stabilityBefore" to log.stabilityBefore.coerceAtLeast(0.0),
                "stabilityAfter" to log.stabilityAfter.coerceAtLeast(0.0),
                "difficultyBefore" to log.difficultyBefore.coerceIn(0.0, 10.0),
                "difficultyAfter" to log.difficultyAfter.coerceIn(0.0, 10.0),
                "elapsedDays" to log.elapsedDays.coerceAtLeast(0.0),
                "scheduledDays" to log.scheduledDays.coerceAtLeast(0),
                "scheduledAtMillis" to log.scheduledAtMillis.coerceAtLeast(0L),
                "desiredRetention" to log.desiredRetention.coerceIn(0.70, 0.97),
                "weightsVersion" to log.weightsVersion.take(64),
                "responseTimeMillis" to log.responseTimeMillis.coerceAtLeast(0L),
                "reviewedAtMillis" to log.reviewedAtMillis.coerceAtLeast(0L),
                "createdAt" to FieldValue.serverTimestamp()
            )
            ref.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) { throw e } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertReadingNote(userId: String, note: ReadingNoteRecord): Result<Unit> {
        val path = "users/$userId/readingNotes/${note.passageId}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("readingNotes").document(note.passageId)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "passageId" to note.passageId,
                "completed" to note.completed,
                "timeSpentSeconds" to note.timeSpentSeconds.coerceAtLeast(0),
                "wordsEncountered" to note.wordsEncountered.coerceAtLeast(0),
                "wordsUnderstood" to note.wordsUnderstood.coerceAtLeast(0),
                "note" to note.note.take(2000),
                "highlightedSentencesCsv" to note.highlightedSentencesCsv.take(2000),
                "updatedAtMillis" to note.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) { throw e } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertJournalEntry(userId: String, entry: JournalEntryRecord): Result<Unit> {
        val path = "users/$userId/journalEntries/${entry.id}"
        return try {
            val uid = requireUserId()
            check(uid == userId)
            val ref = userDoc(userId).collection("journalEntries").document(entry.id)
            val existing = ref.get().await()
            val payload = mutableMapOf<String, Any>(
                "title" to entry.title.take(120),
                "bodyJapanese" to entry.bodyJapanese.take(4000),
                "translationNote" to entry.translationNote.take(2000),
                "jlptLevel" to entry.jlptLevel.name,
                "createdAtMillis" to entry.createdAtMillis.coerceAtLeast(0L),
                "updatedAtMillis" to entry.updatedAtMillis.coerceAtLeast(0L),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (existing.exists()) {
                ref.update(payload).await()
            } else {
                payload["createdAt"] = FieldValue.serverTimestamp()
                ref.set(payload).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) { throw e } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun deleteJournalEntry(userId: String, id: String): Result<Unit> = try {
        val uid = requireUserId()
        check(uid == userId)
        userDoc(userId).collection("journalEntries").document(id).delete().await()
        Result.success(Unit)
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.DELETE, "users/$userId/journalEntries/$id")
        Result.failure(e)
    }

    suspend fun pullSrsCards(userId: String): Result<List<SrsCardRecord>> = try {
        val snaps = userDoc(userId).collection("srsCards").get().await()
        Result.success(snaps.documents.mapNotNull { it.toSrsCard() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/srsCards")
        Result.failure(e)
    }

    suspend fun pullReviewLogs(userId: String): Result<List<ReviewLogRecord>> = try {
        val snaps = userDoc(userId).collection("reviewLogs").get().await()
        Result.success(snaps.documents.mapNotNull { it.toReviewLog() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/reviewLogs")
        Result.failure(e)
    }

    suspend fun pullReadingNotes(userId: String): Result<List<ReadingNoteRecord>> = try {
        val snaps = userDoc(userId).collection("readingNotes").get().await()
        Result.success(snaps.documents.mapNotNull { it.toReadingNote() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/readingNotes")
        Result.failure(e)
    }

    suspend fun pullJournalEntries(userId: String): Result<List<JournalEntryRecord>> = try {
        val snaps = userDoc(userId).collection("journalEntries").get().await()
        Result.success(snaps.documents.mapNotNull { it.toJournalEntry() })
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.LIST, "users/$userId/journalEntries")
        Result.failure(e)
    }

    suspend fun deleteAllUserData(userId: String): Result<Unit> = try {
        val uid = requireUserId()
        check(uid == userId)
        val collections = listOf(
            "vocabProgress", "kanjiProgress", "grammarProgress",
            "bookmarks", "customLists", "quizHistory", "studyLogs",
            "srsCards", "reviewLogs", "readingNotes", "journalEntries"
        )
        collections.forEach { col ->
            val docs = userDoc(userId).collection(col).get().await()
            docs.documents.forEach { it.reference.delete().await() }
        }
        userDoc(userId).delete().await()
        Result.success(Unit)
    } catch (e: CancellationException) { throw e } catch (e: Exception) {
        handleFirestoreError(e, OperationType.DELETE, "users/$userId")
        Result.failure(e)
    }

    private fun DocumentSnapshot.toUserProfile(): UserProfile {
        val d = data ?: return UserProfile()
        return UserProfile(
            displayName = (d["displayName"] as? String) ?: "Learner",
            email = d["email"] as? String,
            photoUrl = d["photoUrl"] as? String,
            jlptLevel = JlptLevel.fromName(d["jlptLevel"] as? String),
            uiLanguage = AppLanguage.fromCode(d["uiLanguage"] as? String),
            explanationLanguage = AppLanguage.fromCode(d["explanationLanguage"] as? String),
            themeMode = ThemeMode.fromName(d["themeMode"] as? String),
            accentHex = (d["accentHex"] as? String) ?: "#FF6500",
            navPosition = NavPosition.fromName(d["navPosition"] as? String),
            startDestination = AppRoute.fromRoute(d["startDestination"] as? String),
            continueLastPage = (d["continueLastPage"] as? Boolean) ?: true,
            lastRoute = AppRoute.fromRoute(d["lastRoute"] as? String),
            dailyNewVocab = ((d["dailyNewVocab"] as? Number)?.toInt() ?: 15).coerceIn(1, 200),
            dailyReviews = ((d["dailyReviews"] as? Number)?.toInt() ?: 60).coerceIn(5, 1000),
            dailyNewKanji = ((d["dailyNewKanji"] as? Number)?.toInt() ?: 5).coerceIn(1, 100),
            sessionMinutes = ((d["sessionMinutes"] as? Number)?.toInt() ?: 20).coerceIn(5, 240),
            readingDisplayMode = ReadingDisplayMode.fromName(d["readingDisplayMode"] as? String)
                ?: ReadingDisplayMode.fromLegacyFlags(
                    showFurigana = (d["showFurigana"] as? Boolean) ?: true,
                    showRomaji = (d["showRomaji"] as? Boolean) ?: false
                ),
            showRomaji = (ReadingDisplayMode.fromName(d["readingDisplayMode"] as? String)
                ?: ReadingDisplayMode.fromLegacyFlags(
                    showFurigana = (d["showFurigana"] as? Boolean) ?: true,
                    showRomaji = (d["showRomaji"] as? Boolean) ?: false
                )).showsRomaji,
            showFurigana = (ReadingDisplayMode.fromName(d["readingDisplayMode"] as? String)
                ?: ReadingDisplayMode.fromLegacyFlags(
                    showFurigana = (d["showFurigana"] as? Boolean) ?: true,
                    showRomaji = (d["showRomaji"] as? Boolean) ?: false
                )).showsFurigana,
            fontScale = ((d["fontScale"] as? Number)?.toFloat() ?: 1.0f).coerceIn(0.8f, 1.5f),
            reducedMotion = (d["reducedMotion"] as? Boolean) ?: false,
            streakDays = (d["streakDays"] as? Number)?.toInt() ?: 0,
            longestStreak = (d["longestStreak"] as? Number)?.toInt() ?: 0,
            lastStudyDate = (d["lastStudyDate"] as? String) ?: "",
            onboardingDone = (d["onboardingDone"] as? Boolean) ?: false,
            reminderEnabled = (d["reminderEnabled"] as? Boolean) ?: false,
            reminderHour = ((d["reminderHour"] as? Number)?.toInt() ?: 20).coerceIn(0, 23),
            reminderMinute = ((d["reminderMinute"] as? Number)?.toInt() ?: 0).coerceIn(0, 59),
            dailyNewGrammar = ((d["dailyNewGrammar"] as? Number)?.toInt() ?: 3).coerceIn(0, 50),
            dailyNewExpressions = ((d["dailyNewExpressions"] as? Number)?.toInt() ?: 5).coerceIn(0, 100),
            maxReviewsPerDay = ((d["maxReviewsPerDay"] as? Number)?.toInt() ?: 200).coerceIn(10, 2000),
            desiredRetention = ((d["desiredRetention"] as? Number)?.toDouble() ?: 0.90).coerceIn(0.70, 0.97),
            maxIntervalDays = ((d["maxIntervalDays"] as? Number)?.toInt() ?: 36500).coerceIn(7, 36500),
            learningStepsCsv = (d["learningStepsCsv"] as? String) ?: "1,10",
            relearningStepsCsv = (d["relearningStepsCsv"] as? String) ?: "10",
            enableFsrs = (d["enableFsrs"] as? Boolean) ?: true,
            enableFuzzing = (d["enableFuzzing"] as? Boolean) ?: true,
            fsrsWeightsCsv = (d["fsrsWeightsCsv"] as? String) ?: "",
            previousFsrsWeightsCsv = (d["previousFsrsWeightsCsv"] as? String) ?: "",
            fsrsWeightsVersion = (d["fsrsWeightsVersion"] as? String) ?: "fsrs6-default",
            lastFsrsOptimizedAtMillis = (d["lastFsrsOptimizedAtMillis"] as? Number)?.toLong() ?: 0L,
            enabledTracksCsv = (d["enabledTracksCsv"] as? String) ?: "VOCAB,KANJI,GRAMMAR,EXPRESSIONS,LISTENING,READING",
            enabledCardTypesCsv = (d["enabledCardTypesCsv"] as? String) ?: "",
            recoveryModeEnabled = (d["recoveryModeEnabled"] as? Boolean) ?: false,
            studyDaysMask = ((d["studyDaysMask"] as? Number)?.toInt() ?: 0b1111111).coerceIn(0, 127),
            audioOfflineOnly = (d["audioOfflineOnly"] as? Boolean) ?: false,
            newCardOrder = (d["newCardOrder"] as? String) ?: "SEQUENTIAL",
            reviewOrder = (d["reviewOrder"] as? String) ?: "DUE_DATE"
        )
    }

    private fun DocumentSnapshot.toVocabProgress(): VocabProgress? {
        val d = data ?: return null
        val entryId = (d["entryId"] as? String) ?: id
        return VocabProgress(
            entryId = entryId,
            status = SrsStatus.fromName(d["status"] as? String),
            difficulty = (d["difficulty"] as? Number)?.toDouble() ?: 5.0,
            stability = (d["stability"] as? Number)?.toDouble() ?: 0.0,
            intervalDays = (d["intervalDays"] as? Number)?.toInt() ?: 0,
            easeFactor = (d["easeFactor"] as? Number)?.toDouble() ?: 2.5,
            reps = (d["reps"] as? Number)?.toInt() ?: 0,
            lapses = (d["lapses"] as? Number)?.toInt() ?: 0,
            dueAtMillis = (d["dueAtMillis"] as? Number)?.toLong() ?: 0L,
            lastReviewAtMillis = (d["lastReviewAtMillis"] as? Number)?.toLong() ?: 0L,
            favorite = (d["favorite"] as? Boolean) ?: false,
            known = (d["known"] as? Boolean) ?: false,
            note = (d["note"] as? String) ?: "",
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toKanjiProgress(): KanjiProgress? {
        val d = data ?: return null
        val entryId = (d["entryId"] as? String) ?: id
        return KanjiProgress(
            entryId = entryId,
            status = SrsStatus.fromName(d["status"] as? String),
            difficulty = (d["difficulty"] as? Number)?.toDouble() ?: 5.0,
            stability = (d["stability"] as? Number)?.toDouble() ?: 0.0,
            intervalDays = (d["intervalDays"] as? Number)?.toInt() ?: 0,
            easeFactor = (d["easeFactor"] as? Number)?.toDouble() ?: 2.5,
            reps = (d["reps"] as? Number)?.toInt() ?: 0,
            lapses = (d["lapses"] as? Number)?.toInt() ?: 0,
            dueAtMillis = (d["dueAtMillis"] as? Number)?.toLong() ?: 0L,
            lastReviewAtMillis = (d["lastReviewAtMillis"] as? Number)?.toLong() ?: 0L,
            practicedCount = (d["practicedCount"] as? Number)?.toInt() ?: 0,
            favorite = (d["favorite"] as? Boolean) ?: false,
            note = (d["note"] as? String) ?: "",
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toGrammarProgress(): GrammarProgress? {
        val d = data ?: return null
        val entryId = (d["entryId"] as? String) ?: id
        val completed = (d["completed"] as? Boolean) ?: false
        val status = GrammarStatus.fromName(d["status"] as? String).let { s ->
            if (s == GrammarStatus.NOT_STARTED && completed) GrammarStatus.MASTERED else s
        }
        val known = (d["known"] as? Boolean) ?: (completed || status.isKnown)
        return GrammarProgress(
            entryId = entryId,
            completed = completed || status == GrammarStatus.MASTERED,
            masteryPercent = (d["masteryPercent"] as? Number)?.toInt() ?: 0,
            favorite = (d["favorite"] as? Boolean) ?: false,
            note = (d["note"] as? String) ?: "",
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L,
            status = status,
            known = known
        )
    }

    private fun DocumentSnapshot.toBookmark(): BookmarkItem? {
        val d = data ?: return null
        val entryId = (d["entryId"] as? String) ?: return null
        return BookmarkItem(
            id = id,
            entryId = entryId,
            kind = BookmarkKind.fromName(d["kind"] as? String),
            favorite = (d["favorite"] as? Boolean) ?: true,
            note = (d["note"] as? String) ?: "",
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toCustomList(): CustomList? {
        val d = data ?: return null
        val rawIds = (d["itemIds"] as? List<*>)?.mapNotNull { it as? String } ?: emptyList()
        return CustomList(
            id = id,
            title = (d["title"] as? String) ?: "Untitled",
            description = (d["description"] as? String) ?: "",
            category = (d["category"] as? String) ?: "VOCAB",
            itemIds = rawIds,
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toQuizRecord(): QuizRecord? {
        val d = data ?: return null
        val rawWeak = (d["weakIds"] as? List<*>)?.mapNotNull { it as? String } ?: emptyList()
        return QuizRecord(
            id = id,
            mode = (d["mode"] as? String) ?: "MIXED",
            jlptLevel = JlptLevel.fromName(d["jlptLevel"] as? String),
            score = (d["score"] as? Number)?.toInt() ?: 0,
            total = (d["total"] as? Number)?.toInt() ?: 1,
            accuracy = (d["accuracy"] as? Number)?.toDouble() ?: 0.0,
            weakIds = rawWeak,
            durationSeconds = (d["durationSeconds"] as? Number)?.toInt() ?: 0,
            completedAtMillis = (d["completedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toStudyLog(): StudyLog? {
        val d = data ?: return null
        return StudyLog(
            dateKey = (d["dateKey"] as? String) ?: id,
            reviewsCompleted = (d["reviewsCompleted"] as? Number)?.toInt() ?: 0,
            newWordsLearned = (d["newWordsLearned"] as? Number)?.toInt() ?: 0,
            kanjiPracticed = (d["kanjiPracticed"] as? Number)?.toInt() ?: 0,
            grammarCompleted = (d["grammarCompleted"] as? Number)?.toInt() ?: 0,
            studyMinutes = (d["studyMinutes"] as? Number)?.toInt() ?: 0,
            quizzesTaken = (d["quizzesTaken"] as? Number)?.toInt() ?: 0,
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toSrsCard(): SrsCardRecord? {
        val d = data ?: return null
        val entityId = (d["entityId"] as? String) ?: return null
        val entityType = CardEntityType.fromName(d["entityType"] as? String)
        return SrsCardRecord(
            cardKey = (d["cardKey"] as? String) ?: id,
            entityId = entityId,
            entityType = entityType,
            direction = ReviewDirection.fromName(d["direction"] as? String),
            status = SrsStatus.fromName(d["status"] as? String),
            difficulty = (d["difficulty"] as? Number)?.toDouble() ?: 5.0,
            stability = (d["stability"] as? Number)?.toDouble() ?: 0.0,
            intervalDays = (d["intervalDays"] as? Number)?.toInt() ?: 0,
            easeFactor = (d["easeFactor"] as? Number)?.toDouble() ?: 2.5,
            reps = (d["reps"] as? Number)?.toInt() ?: 0,
            lapses = (d["lapses"] as? Number)?.toInt() ?: 0,
            learningStepIndex = (d["learningStepIndex"] as? Number)?.toInt() ?: 0,
            dueAtMillis = (d["dueAtMillis"] as? Number)?.toLong() ?: 0L,
            lastReviewAtMillis = (d["lastReviewAtMillis"] as? Number)?.toLong() ?: 0L,
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L,
            step = (d["step"] as? Number)?.toInt(),
            buriedUntilMillis = (d["buriedUntilMillis"] as? Number)?.toLong() ?: 0L,
            track = SrsTrack.fromName(d["track"] as? String),
            cardType = SrsCardType.fromName(d["cardType"] as? String),
            createdAtMillis = (d["createdAtMillis"] as? Number)?.toLong() ?: 0L,
            fsrsVersion = (d["fsrsVersion"] as? Number)?.toInt() ?: 6
        )
    }

    private fun DocumentSnapshot.toReviewLog(): ReviewLogRecord? {
        val d = data ?: return null
        val entityId = (d["entityId"] as? String) ?: return null
        val rVal = (d["rating"] as? Number)?.toInt() ?: 3
        return ReviewLogRecord(
            id = id,
            entityId = entityId,
            entityType = CardEntityType.fromName(d["entityType"] as? String),
            direction = ReviewDirection.fromName(d["direction"] as? String),
            rating = ReviewRating.entries.firstOrNull { it.value == rVal } ?: ReviewRating.GOOD,
            stateBefore = SrsStatus.fromName(d["stateBefore"] as? String),
            stabilityBefore = (d["stabilityBefore"] as? Number)?.toDouble() ?: 0.0,
            stabilityAfter = (d["stabilityAfter"] as? Number)?.toDouble() ?: 0.0,
            difficultyBefore = (d["difficultyBefore"] as? Number)?.toDouble() ?: 5.0,
            difficultyAfter = (d["difficultyAfter"] as? Number)?.toDouble() ?: 5.0,
            elapsedDays = (d["elapsedDays"] as? Number)?.toDouble() ?: 0.0,
            scheduledDays = (d["scheduledDays"] as? Number)?.toInt() ?: 0,
            responseTimeMillis = (d["responseTimeMillis"] as? Number)?.toLong() ?: 0L,
            reviewedAtMillis = (d["reviewedAtMillis"] as? Number)?.toLong() ?: 0L,
            scheduledAtMillis = (d["scheduledAtMillis"] as? Number)?.toLong() ?: 0L,
            desiredRetention = (d["desiredRetention"] as? Number)?.toDouble() ?: 0.90,
            weightsVersion = (d["weightsVersion"] as? String) ?: "fsrs6-default"
        )
    }

    private fun DocumentSnapshot.toReadingNote(): ReadingNoteRecord? {
        val d = data ?: return null
        return ReadingNoteRecord(
            passageId = (d["passageId"] as? String) ?: id,
            completed = (d["completed"] as? Boolean) ?: false,
            timeSpentSeconds = (d["timeSpentSeconds"] as? Number)?.toInt() ?: 0,
            wordsEncountered = (d["wordsEncountered"] as? Number)?.toInt() ?: 0,
            wordsUnderstood = (d["wordsUnderstood"] as? Number)?.toInt() ?: 0,
            note = (d["note"] as? String) ?: "",
            highlightedSentencesCsv = (d["highlightedSentencesCsv"] as? String) ?: "",
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }

    private fun DocumentSnapshot.toJournalEntry(): JournalEntryRecord? {
        val d = data ?: return null
        return JournalEntryRecord(
            id = id,
            title = (d["title"] as? String) ?: "",
            bodyJapanese = (d["bodyJapanese"] as? String) ?: "",
            translationNote = (d["translationNote"] as? String) ?: "",
            jlptLevel = JlptLevel.fromName(d["jlptLevel"] as? String),
            createdAtMillis = (d["createdAtMillis"] as? Number)?.toLong() ?: 0L,
            updatedAtMillis = (d["updatedAtMillis"] as? Number)?.toLong() ?: 0L
        )
    }
}
