package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.domain.BookmarkItem
import com.example.domain.BookmarkKind
import com.example.domain.CardEntityType
import com.example.domain.CustomList
import com.example.domain.FsrsWeightsBackup
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.JournalEntryRecord
import com.example.domain.KanjiProgress
import com.example.domain.QuizRecord
import com.example.domain.ReadingNoteRecord
import com.example.domain.ReviewDirection
import com.example.domain.ReviewLogRecord
import com.example.domain.ReviewRating
import com.example.domain.SrsCardRecord
import com.example.domain.SrsCardType
import com.example.domain.SrsStatus
import com.example.domain.SrsTrack
import com.example.domain.StudyLog
import com.example.domain.VocabProgress
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "vocab_progress")
data class VocabProgressEntity(
    @PrimaryKey val entryId: String,
    val status: String,
    val difficulty: Double,
    val stability: Double,
    val intervalDays: Int,
    val easeFactor: Double,
    val reps: Int,
    val lapses: Int,
    val dueAtMillis: Long,
    val lastReviewAtMillis: Long,
    val favorite: Boolean,
    val known: Boolean,
    val note: String,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = VocabProgress(
        entryId = entryId,
        status = SrsStatus.fromName(status),
        difficulty = difficulty,
        stability = stability,
        intervalDays = intervalDays,
        easeFactor = easeFactor,
        reps = reps,
        lapses = lapses,
        dueAtMillis = dueAtMillis,
        lastReviewAtMillis = lastReviewAtMillis,
        favorite = favorite,
        known = known,
        note = note,
        updatedAtMillis = updatedAtMillis
    )

    companion object {
        fun fromDomain(d: VocabProgress, synced: Boolean = false) = VocabProgressEntity(
            entryId = d.entryId, status = d.status.name, difficulty = d.difficulty,
            stability = d.stability, intervalDays = d.intervalDays, easeFactor = d.easeFactor,
            reps = d.reps, lapses = d.lapses, dueAtMillis = d.dueAtMillis,
            lastReviewAtMillis = d.lastReviewAtMillis, favorite = d.favorite, known = d.known,
            note = d.note, updatedAtMillis = d.updatedAtMillis, synced = synced
        )
    }
}

@Entity(tableName = "kanji_progress")
data class KanjiProgressEntity(
    @PrimaryKey val entryId: String,
    val status: String,
    val difficulty: Double,
    val stability: Double,
    val intervalDays: Int,
    val easeFactor: Double,
    val reps: Int,
    val lapses: Int,
    val dueAtMillis: Long,
    val lastReviewAtMillis: Long,
    val practicedCount: Int,
    val favorite: Boolean,
    val note: String,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = KanjiProgress(
        entryId = entryId,
        status = SrsStatus.fromName(status),
        difficulty = difficulty,
        stability = stability,
        intervalDays = intervalDays,
        easeFactor = easeFactor,
        reps = reps,
        lapses = lapses,
        dueAtMillis = dueAtMillis,
        lastReviewAtMillis = lastReviewAtMillis,
        practicedCount = practicedCount,
        favorite = favorite,
        note = note,
        updatedAtMillis = updatedAtMillis
    )

    companion object {
        fun fromDomain(d: KanjiProgress, synced: Boolean = false) = KanjiProgressEntity(
            entryId = d.entryId, status = d.status.name, difficulty = d.difficulty,
            stability = d.stability, intervalDays = d.intervalDays, easeFactor = d.easeFactor,
            reps = d.reps, lapses = d.lapses, dueAtMillis = d.dueAtMillis,
            lastReviewAtMillis = d.lastReviewAtMillis, practicedCount = d.practicedCount,
            favorite = d.favorite, note = d.note, updatedAtMillis = d.updatedAtMillis, synced = synced
        )
    }
}

@Entity(tableName = "grammar_progress")
data class GrammarProgressEntity(
    @PrimaryKey val entryId: String,
    val completed: Boolean,
    val masteryPercent: Int,
    val favorite: Boolean,
    val note: String,
    val updatedAtMillis: Long,
    val synced: Boolean = false,
    val status: String = GrammarStatus.NOT_STARTED.name,
    val known: Boolean = false
) {
    fun toDomain(): GrammarProgress {
        val resolvedStatus = GrammarStatus.fromName(status).let { s ->
            if (s == GrammarStatus.NOT_STARTED && completed) GrammarStatus.MASTERED else s
        }
        return GrammarProgress(
            entryId = entryId,
            completed = completed || resolvedStatus == GrammarStatus.MASTERED,
            masteryPercent = masteryPercent,
            favorite = favorite,
            note = note,
            updatedAtMillis = updatedAtMillis,
            status = resolvedStatus,
            known = known || completed || resolvedStatus.isKnown
        )
    }

    companion object {
        fun fromDomain(d: GrammarProgress, synced: Boolean = false) = GrammarProgressEntity(
            entryId = d.entryId,
            completed = d.completed,
            masteryPercent = d.masteryPercent,
            favorite = d.favorite,
            note = d.note,
            updatedAtMillis = d.updatedAtMillis,
            synced = synced,
            status = d.status.name,
            known = d.known
        )
    }
}

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val id: String,
    val entryId: String,
    val kind: String,
    val favorite: Boolean,
    val note: String,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = BookmarkItem(id, entryId, BookmarkKind.fromName(kind), favorite, note, updatedAtMillis)

    companion object {
        fun fromDomain(d: BookmarkItem, synced: Boolean = false) =
            BookmarkEntity(d.id, d.entryId, d.kind.name, d.favorite, d.note, d.updatedAtMillis, synced)
    }
}

@Entity(tableName = "custom_lists")
data class CustomListEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val category: String,
    val itemIdsCsv: String,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = CustomList(
        id = id, title = title, description = description, category = category,
        itemIds = if (itemIdsCsv.isBlank()) emptyList() else itemIdsCsv.split("|").filter { it.isNotBlank() },
        updatedAtMillis = updatedAtMillis
    )

    companion object {
        fun fromDomain(d: CustomList, synced: Boolean = false) = CustomListEntity(
            id = d.id, title = d.title, description = d.description, category = d.category,
            itemIdsCsv = d.itemIds.joinToString("|"), updatedAtMillis = d.updatedAtMillis, synced = synced
        )
    }
}

@Entity(tableName = "quiz_history")
data class QuizRecordEntity(
    @PrimaryKey val id: String,
    val mode: String,
    val jlptLevel: String,
    val score: Int,
    val total: Int,
    val accuracy: Double,
    val weakIdsCsv: String,
    val durationSeconds: Int,
    val completedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = QuizRecord(
        id = id, mode = mode, jlptLevel = JlptLevel.fromName(jlptLevel),
        score = score, total = total, accuracy = accuracy,
        weakIds = if (weakIdsCsv.isBlank()) emptyList() else weakIdsCsv.split("|").filter { it.isNotBlank() },
        durationSeconds = durationSeconds, completedAtMillis = completedAtMillis
    )

    companion object {
        fun fromDomain(d: QuizRecord, synced: Boolean = false) = QuizRecordEntity(
            id = d.id, mode = d.mode, jlptLevel = d.jlptLevel.name, score = d.score,
            total = d.total, accuracy = d.accuracy, weakIdsCsv = d.weakIds.joinToString("|"),
            durationSeconds = d.durationSeconds, completedAtMillis = d.completedAtMillis, synced = synced
        )
    }
}

@Entity(tableName = "study_logs")
data class StudyLogEntity(
    @PrimaryKey val dateKey: String,
    val reviewsCompleted: Int,
    val newWordsLearned: Int,
    val kanjiPracticed: Int,
    val grammarCompleted: Int,
    val studyMinutes: Int,
    val quizzesTaken: Int,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = StudyLog(dateKey, reviewsCompleted, newWordsLearned, kanjiPracticed, grammarCompleted, studyMinutes, quizzesTaken, updatedAtMillis)

    companion object {
        fun fromDomain(d: StudyLog, synced: Boolean = false) = StudyLogEntity(
            d.dateKey, d.reviewsCompleted, d.newWordsLearned, d.kanjiPracticed,
            d.grammarCompleted, d.studyMinutes, d.quizzesTaken, d.updatedAtMillis, synced
        )
    }
}

@Entity(
    tableName = "vocab_catalog",
    indices = [
        Index(value = ["jlptLevel"]),
        Index(value = ["topic"]),
        Index(value = ["word"]),
        Index(value = ["reading"])
    ]
)
data class VocabCatalogEntity(
    @PrimaryKey val id: String,
    val word: String,
    val reading: String,
    val romaji: String,
    val jlptLevel: String,
    val topic: String,
    val verificationStatus: String,
    val contentVersion: String,
    val payloadJson: String
)

@Entity(
    tableName = "vocab_categories",
    primaryKeys = ["entryId", "category"],
    indices = [Index(value = ["category"])]
)
data class VocabCategoryEntity(
    val entryId: String,
    val category: String
)

@Entity(tableName = "vocab_catalog_meta")
data class VocabCatalogMetaEntity(
    @PrimaryKey val key: String,
    val contentVersion: String,
    val entryCount: Int,
    val importedAtMillis: Long
)

@Entity(
    tableName = "srs_cards",
    indices = [
        Index(value = ["entityId"]),
        Index(value = ["entityType", "direction"]),
        Index(value = ["dueAtMillis"]),
        Index(value = ["status", "dueAtMillis"]),
        Index(value = ["track", "status"])
    ]
)
data class SrsCardEntity(
    @PrimaryKey val cardKey: String,
    val entityId: String,
    val entityType: String,
    val direction: String,
    val status: String,
    val difficulty: Double,
    val stability: Double,
    val intervalDays: Int,
    val easeFactor: Double,
    val reps: Int,
    val lapses: Int,
    val learningStepIndex: Int,
    val dueAtMillis: Long,
    val lastReviewAtMillis: Long,
    val updatedAtMillis: Long,
    val synced: Boolean = false,
    val step: Int? = null,
    val buriedUntilMillis: Long = 0L,
    val track: String = SrsTrack.VOCAB.name,
    val cardType: String = SrsCardType.VOCAB_JP_TO_MEANING.name,
    val createdAtMillis: Long = 0L,
    val fsrsVersion: Int = 6
) {
    fun toDomain() = SrsCardRecord(
        cardKey = cardKey,
        entityId = entityId,
        entityType = runCatching { CardEntityType.valueOf(entityType) }.getOrDefault(CardEntityType.VOCAB),
        direction = runCatching { ReviewDirection.valueOf(direction) }.getOrDefault(ReviewDirection.JP_TO_MEANING),
        status = SrsStatus.fromName(status),
        difficulty = difficulty,
        stability = stability,
        intervalDays = intervalDays,
        easeFactor = easeFactor,
        reps = reps,
        lapses = lapses,
        learningStepIndex = learningStepIndex,
        dueAtMillis = dueAtMillis,
        lastReviewAtMillis = lastReviewAtMillis,
        updatedAtMillis = updatedAtMillis,
        step = step,
        buriedUntilMillis = buriedUntilMillis,
        track = SrsTrack.fromName(track),
        cardType = SrsCardType.fromName(cardType),
        createdAtMillis = createdAtMillis,
        fsrsVersion = fsrsVersion
    )

    companion object {
        fun fromDomain(d: SrsCardRecord, synced: Boolean = false) = SrsCardEntity(
            cardKey = d.cardKey,
            entityId = d.entityId,
            entityType = d.entityType.name,
            direction = d.direction.name,
            status = d.status.name,
            difficulty = d.difficulty,
            stability = d.stability,
            intervalDays = d.intervalDays,
            easeFactor = d.easeFactor,
            reps = d.reps,
            lapses = d.lapses,
            learningStepIndex = d.learningStepIndex,
            dueAtMillis = d.dueAtMillis,
            lastReviewAtMillis = d.lastReviewAtMillis,
            updatedAtMillis = d.updatedAtMillis,
            synced = synced,
            step = d.step,
            buriedUntilMillis = d.buriedUntilMillis,
            track = d.track.name,
            cardType = d.cardType.name,
            createdAtMillis = d.createdAtMillis,
            fsrsVersion = d.fsrsVersion
        )
    }
}

@Entity(
    tableName = "review_logs",
    indices = [
        Index(value = ["entityId"]),
        Index(value = ["reviewedAtMillis"]),
        Index(value = ["entityType", "reviewedAtMillis"])
    ]
)
data class ReviewLogEntity(
    @PrimaryKey val id: String,
    val entityId: String,
    val entityType: String,
    val direction: String,
    val rating: Int,
    val stateBefore: String,
    val stabilityBefore: Double,
    val stabilityAfter: Double,
    val difficultyBefore: Double,
    val difficultyAfter: Double,
    val elapsedDays: Double,
    val scheduledDays: Int,
    val responseTimeMillis: Long,
    val reviewedAtMillis: Long,
    val synced: Boolean = false,
    val scheduledAtMillis: Long = 0L,
    val desiredRetention: Double = 0.90,
    val weightsVersion: String = "fsrs6-default"
) {
    fun toDomain() = ReviewLogRecord(
        id = id,
        entityId = entityId,
        entityType = runCatching { CardEntityType.valueOf(entityType) }.getOrDefault(CardEntityType.VOCAB),
        direction = runCatching { ReviewDirection.valueOf(direction) }.getOrDefault(ReviewDirection.JP_TO_MEANING),
        rating = ReviewRating.entries.firstOrNull { it.value == rating } ?: ReviewRating.GOOD,
        stateBefore = SrsStatus.fromName(stateBefore),
        stabilityBefore = stabilityBefore,
        stabilityAfter = stabilityAfter,
        difficultyBefore = difficultyBefore,
        difficultyAfter = difficultyAfter,
        elapsedDays = elapsedDays,
        scheduledDays = scheduledDays,
        responseTimeMillis = responseTimeMillis,
        reviewedAtMillis = reviewedAtMillis,
        scheduledAtMillis = scheduledAtMillis,
        desiredRetention = desiredRetention,
        weightsVersion = weightsVersion
    )

    companion object {
        fun fromDomain(d: ReviewLogRecord, synced: Boolean = false) = ReviewLogEntity(
            id = d.id,
            entityId = d.entityId,
            entityType = d.entityType.name,
            direction = d.direction.name,
            rating = d.rating.value,
            stateBefore = d.stateBefore.name,
            stabilityBefore = d.stabilityBefore,
            stabilityAfter = d.stabilityAfter,
            difficultyBefore = d.difficultyBefore,
            difficultyAfter = d.difficultyAfter,
            elapsedDays = d.elapsedDays,
            scheduledDays = d.scheduledDays,
            responseTimeMillis = d.responseTimeMillis,
            reviewedAtMillis = d.reviewedAtMillis,
            synced = synced,
            scheduledAtMillis = d.scheduledAtMillis,
            desiredRetention = d.desiredRetention,
            weightsVersion = d.weightsVersion
        )
    }
}

@Entity(tableName = "fsrs_settings_backup")
data class FsrsWeightsBackupEntity(
    @PrimaryKey val id: String,
    val weightsCsv: String,
    val weightsVersion: String,
    val optimizedAtMillis: Long,
    val reviewCountUsed: Int,
    val logLossBefore: Double,
    val logLossAfter: Double,
    val brierBefore: Double,
    val brierAfter: Double,
    val note: String = ""
) {
    fun toDomain() = FsrsWeightsBackup(
        id = id,
        weightsCsv = weightsCsv,
        weightsVersion = weightsVersion,
        optimizedAtMillis = optimizedAtMillis,
        reviewCountUsed = reviewCountUsed,
        logLossBefore = logLossBefore,
        logLossAfter = logLossAfter,
        brierBefore = brierBefore,
        brierAfter = brierAfter,
        note = note
    )

    companion object {
        fun fromDomain(d: FsrsWeightsBackup) = FsrsWeightsBackupEntity(
            id = d.id,
            weightsCsv = d.weightsCsv,
            weightsVersion = d.weightsVersion,
            optimizedAtMillis = d.optimizedAtMillis,
            reviewCountUsed = d.reviewCountUsed,
            logLossBefore = d.logLossBefore,
            logLossAfter = d.logLossAfter,
            brierBefore = d.brierBefore,
            brierAfter = d.brierAfter,
            note = d.note
        )
    }
}

@Entity(tableName = "reading_notes")
data class ReadingNoteEntity(
    @PrimaryKey val passageId: String,
    val completed: Boolean,
    val timeSpentSeconds: Int,
    val wordsEncountered: Int,
    val wordsUnderstood: Int,
    val note: String,
    val highlightedSentencesCsv: String,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = ReadingNoteRecord(
        passageId = passageId,
        completed = completed,
        timeSpentSeconds = timeSpentSeconds,
        wordsEncountered = wordsEncountered,
        wordsUnderstood = wordsUnderstood,
        note = note,
        highlightedSentencesCsv = highlightedSentencesCsv,
        updatedAtMillis = updatedAtMillis
    )

    companion object {
        fun fromDomain(d: ReadingNoteRecord, synced: Boolean = false) = ReadingNoteEntity(
            passageId = d.passageId,
            completed = d.completed,
            timeSpentSeconds = d.timeSpentSeconds,
            wordsEncountered = d.wordsEncountered,
            wordsUnderstood = d.wordsUnderstood,
            note = d.note,
            highlightedSentencesCsv = d.highlightedSentencesCsv,
            updatedAtMillis = d.updatedAtMillis,
            synced = synced
        )
    }
}

@Entity(tableName = "journal_entries")
data class JournalEntryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val bodyJapanese: String,
    val translationNote: String,
    val jlptLevel: String,
    val createdAtMillis: Long,
    val updatedAtMillis: Long,
    val synced: Boolean = false
) {
    fun toDomain() = JournalEntryRecord(
        id = id,
        title = title,
        bodyJapanese = bodyJapanese,
        translationNote = translationNote,
        jlptLevel = JlptLevel.fromName(jlptLevel),
        createdAtMillis = createdAtMillis,
        updatedAtMillis = updatedAtMillis
    )

    companion object {
        fun fromDomain(d: JournalEntryRecord, synced: Boolean = false) = JournalEntryEntity(
            id = d.id,
            title = d.title,
            bodyJapanese = d.bodyJapanese,
            translationNote = d.translationNote,
            jlptLevel = d.jlptLevel.name,
            createdAtMillis = d.createdAtMillis,
            updatedAtMillis = d.updatedAtMillis,
            synced = synced
        )
    }
}

@Dao
interface KotoPathDao {
    @Query("SELECT * FROM vocab_progress")
    fun observeVocabProgress(): Flow<List<VocabProgressEntity>>

    @Query("SELECT * FROM vocab_progress WHERE entryId = :entryId")
    suspend fun getVocabProgress(entryId: String): VocabProgressEntity?

    @Query("SELECT * FROM vocab_progress WHERE synced = 0")
    suspend fun getUnsyncedVocab(): List<VocabProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVocab(item: VocabProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllVocab(items: List<VocabProgressEntity>)

    @Query("SELECT * FROM kanji_progress")
    fun observeKanjiProgress(): Flow<List<KanjiProgressEntity>>

    @Query("SELECT * FROM kanji_progress WHERE entryId = :entryId")
    suspend fun getKanjiProgress(entryId: String): KanjiProgressEntity?

    @Query("SELECT * FROM kanji_progress WHERE synced = 0")
    suspend fun getUnsyncedKanji(): List<KanjiProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertKanji(item: KanjiProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllKanji(items: List<KanjiProgressEntity>)

    @Query("SELECT * FROM grammar_progress")
    fun observeGrammarProgress(): Flow<List<GrammarProgressEntity>>

    @Query("SELECT * FROM grammar_progress WHERE entryId = :entryId")
    suspend fun getGrammarProgress(entryId: String): GrammarProgressEntity?

    @Query("SELECT * FROM grammar_progress WHERE synced = 0")
    suspend fun getUnsyncedGrammar(): List<GrammarProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGrammar(item: GrammarProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllGrammar(items: List<GrammarProgressEntity>)

    @Query("SELECT * FROM bookmarks")
    fun observeBookmarks(): Flow<List<BookmarkEntity>>

    @Query("SELECT * FROM bookmarks WHERE synced = 0")
    suspend fun getUnsyncedBookmarks(): List<BookmarkEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBookmark(item: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE id = :id")
    suspend fun deleteBookmark(id: String)

    @Query("SELECT * FROM custom_lists ORDER BY updatedAtMillis DESC")
    fun observeCustomLists(): Flow<List<CustomListEntity>>

    @Query("SELECT * FROM custom_lists WHERE synced = 0")
    suspend fun getUnsyncedLists(): List<CustomListEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomList(item: CustomListEntity)

    @Query("DELETE FROM custom_lists WHERE id = :id")
    suspend fun deleteCustomList(id: String)

    @Query("SELECT * FROM quiz_history ORDER BY completedAtMillis DESC")
    fun observeQuizHistory(): Flow<List<QuizRecordEntity>>

    @Query("SELECT * FROM quiz_history WHERE synced = 0")
    suspend fun getUnsyncedQuizzes(): List<QuizRecordEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuiz(item: QuizRecordEntity)

    @Query("SELECT * FROM study_logs ORDER BY dateKey DESC")
    fun observeStudyLogs(): Flow<List<StudyLogEntity>>

    @Query("SELECT * FROM study_logs WHERE dateKey = :dateKey")
    suspend fun getStudyLog(dateKey: String): StudyLogEntity?

    @Query("SELECT * FROM study_logs WHERE synced = 0")
    suspend fun getUnsyncedStudyLogs(): List<StudyLogEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyLog(item: StudyLogEntity)

    @Query("DELETE FROM vocab_progress")
    suspend fun clearVocab()

    @Query("DELETE FROM kanji_progress")
    suspend fun clearKanji()

    @Query("DELETE FROM grammar_progress")
    suspend fun clearGrammar()

    @Query("DELETE FROM bookmarks")
    suspend fun clearBookmarks()

    @Query("DELETE FROM custom_lists")
    suspend fun clearLists()

    @Query("DELETE FROM quiz_history")
    suspend fun clearQuizzes()

    @Query("DELETE FROM study_logs")
    suspend fun clearStudyLogs()

    @Query(
        "SELECT * FROM vocab_catalog ORDER BY " +
            "CASE jlptLevel WHEN 'N5' THEN 0 WHEN 'N4' THEN 1 WHEN 'N3' THEN 2 WHEN 'N2' THEN 3 WHEN 'N1' THEN 4 WHEN 'BEYOND_N1' THEN 5 ELSE 6 END, id"
    )
    suspend fun getAllCatalogEntries(): List<VocabCatalogEntity>

    @Query("SELECT COUNT(*) FROM vocab_catalog")
    suspend fun countCatalog(): Int

    @Query("SELECT * FROM vocab_catalog_meta WHERE key = :key")
    suspend fun getCatalogMeta(key: String = "bundled"): VocabCatalogMetaEntity?

    @Query(
        "SELECT * FROM vocab_catalog WHERE (:level IS NULL OR jlptLevel = :level) ORDER BY " +
            "CASE jlptLevel WHEN 'N5' THEN 0 WHEN 'N4' THEN 1 WHEN 'N3' THEN 2 WHEN 'N2' THEN 3 WHEN 'N1' THEN 4 WHEN 'BEYOND_N1' THEN 5 ELSE 6 END, id " +
            "LIMIT :limit OFFSET :offset"
    )
    suspend fun getVocabPage(level: String?, limit: Int, offset: Int): List<VocabCatalogEntity>

    @Query(
        "SELECT * FROM vocab_catalog WHERE (:level IS NULL OR jlptLevel = :level) " +
            "AND (word LIKE '%' || :query || '%' OR reading LIKE '%' || :query || '%' " +
            "OR romaji LIKE '%' || :query || '%' OR payloadJson LIKE '%' || :query || '%') " +
            "ORDER BY CASE jlptLevel WHEN 'N5' THEN 0 WHEN 'N4' THEN 1 WHEN 'N3' THEN 2 WHEN 'N2' THEN 3 WHEN 'N1' THEN 4 WHEN 'BEYOND_N1' THEN 5 ELSE 6 END, id " +
            "LIMIT :limit OFFSET :offset"
    )
    suspend fun searchVocabPage(level: String?, query: String, limit: Int, offset: Int): List<VocabCatalogEntity>

    @Query(
        "SELECT c.* FROM vocab_catalog c INNER JOIN vocab_categories cat ON c.id = cat.entryId " +
            "WHERE cat.category = :category AND (:level IS NULL OR c.jlptLevel = :level) " +
            "ORDER BY CASE c.jlptLevel WHEN 'N5' THEN 0 WHEN 'N4' THEN 1 WHEN 'N3' THEN 2 WHEN 'N2' THEN 3 WHEN 'N1' THEN 4 WHEN 'BEYOND_N1' THEN 5 ELSE 6 END, c.id " +
            "LIMIT :limit OFFSET :offset"
    )
    suspend fun getVocabByCategoryPage(category: String, level: String?, limit: Int, offset: Int): List<VocabCatalogEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCatalogItems(items: List<VocabCatalogEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCatalogCategories(items: List<VocabCategoryEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCatalogMeta(meta: VocabCatalogMetaEntity)

    @Query("DELETE FROM vocab_catalog")
    suspend fun clearCatalog()

    @Query("DELETE FROM vocab_categories")
    suspend fun clearCatalogCategories()

    @Query("DELETE FROM vocab_categories WHERE entryId IN (:entryIds)")
    suspend fun deleteCategoriesForEntries(entryIds: List<String>)

    @Transaction
    suspend fun replaceCatalogTransactional(
        items: List<VocabCatalogEntity>,
        categories: List<VocabCategoryEntity>,
        meta: VocabCatalogMetaEntity
    ) {
        clearCatalogCategories()
        clearCatalog()
        upsertCatalogItems(items)
        upsertCatalogCategories(categories)
        upsertCatalogMeta(meta)
    }

    @Transaction
    suspend fun mergeCatalogTransactional(
        items: List<VocabCatalogEntity>,
        categories: List<VocabCategoryEntity>,
        meta: VocabCatalogMetaEntity
    ) {
        if (items.isNotEmpty()) {
            deleteCategoriesForEntries(items.map { it.id })
            upsertCatalogItems(items)
            upsertCatalogCategories(categories)
        }
        upsertCatalogMeta(meta)
    }

    @Query("SELECT * FROM srs_cards")
    fun observeSrsCards(): Flow<List<SrsCardEntity>>

    @Query("SELECT * FROM srs_cards WHERE cardKey = :cardKey")
    suspend fun getSrsCard(cardKey: String): SrsCardEntity?

    @Query("SELECT * FROM srs_cards WHERE synced = 0")
    suspend fun getUnsyncedSrsCards(): List<SrsCardEntity>

    @Query("SELECT * FROM srs_cards WHERE status != 'SUSPENDED' AND dueAtMillis <= :nowMillis ORDER BY dueAtMillis ASC LIMIT :limit")
    suspend fun getDueSrsCards(nowMillis: Long, limit: Int): List<SrsCardEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSrsCard(item: SrsCardEntity)

    @Query("DELETE FROM srs_cards")
    suspend fun clearSrsCards()

    @Query("SELECT * FROM review_logs ORDER BY reviewedAtMillis DESC LIMIT 2000")
    fun observeReviewLogs(): Flow<List<ReviewLogEntity>>

    @Query("SELECT * FROM review_logs ORDER BY reviewedAtMillis ASC")
    suspend fun getAllReviewLogsAsc(): List<ReviewLogEntity>

    @Query("SELECT * FROM review_logs WHERE synced = 0")
    suspend fun getUnsyncedReviewLogs(): List<ReviewLogEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReviewLog(item: ReviewLogEntity)

    @Query("DELETE FROM review_logs")
    suspend fun clearReviewLogs()

    @Query("SELECT * FROM fsrs_settings_backup ORDER BY optimizedAtMillis DESC LIMIT 20")
    fun observeFsrsBackups(): Flow<List<FsrsWeightsBackupEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFsrsBackup(item: FsrsWeightsBackupEntity)

    @Query("DELETE FROM fsrs_settings_backup")
    suspend fun clearFsrsBackups()

    @Query("SELECT * FROM reading_notes")
    fun observeReadingNotes(): Flow<List<ReadingNoteEntity>>

    @Query("SELECT * FROM reading_notes WHERE passageId = :passageId")
    suspend fun getReadingNote(passageId: String): ReadingNoteEntity?

    @Query("SELECT * FROM reading_notes WHERE synced = 0")
    suspend fun getUnsyncedReadingNotes(): List<ReadingNoteEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReadingNote(item: ReadingNoteEntity)

    @Query("DELETE FROM reading_notes")
    suspend fun clearReadingNotes()

    @Query("SELECT * FROM journal_entries ORDER BY updatedAtMillis DESC")
    fun observeJournalEntries(): Flow<List<JournalEntryEntity>>

    @Query("SELECT * FROM journal_entries WHERE synced = 0")
    suspend fun getUnsyncedJournalEntries(): List<JournalEntryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertJournalEntry(item: JournalEntryEntity)

    @Query("DELETE FROM journal_entries WHERE id = :id")
    suspend fun deleteJournalEntry(id: String)

    @Query("DELETE FROM journal_entries")
    suspend fun clearJournalEntries()

    suspend fun clearAllUserData() {
        clearVocab()
        clearKanji()
        clearGrammar()
        clearBookmarks()
        clearLists()
        clearQuizzes()
        clearStudyLogs()
        clearSrsCards()
        clearReviewLogs()
        clearFsrsBackups()
        clearReadingNotes()
        clearJournalEntries()
    }
}

@Database(
    entities = [
        VocabProgressEntity::class,
        KanjiProgressEntity::class,
        GrammarProgressEntity::class,
        BookmarkEntity::class,
        CustomListEntity::class,
        QuizRecordEntity::class,
        StudyLogEntity::class,
        VocabCatalogEntity::class,
        VocabCategoryEntity::class,
        VocabCatalogMetaEntity::class,
        SrsCardEntity::class,
        ReviewLogEntity::class,
        FsrsWeightsBackupEntity::class,
        ReadingNoteEntity::class,
        JournalEntryEntity::class
    ],
    version = 5,
    exportSchema = false
)
abstract class KotoPathDatabase : RoomDatabase() {
    abstract fun dao(): KotoPathDao

    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE grammar_progress ADD COLUMN status TEXT NOT NULL DEFAULT 'NOT_STARTED'")
                db.execSQL("ALTER TABLE grammar_progress ADD COLUMN known INTEGER NOT NULL DEFAULT 0")
                db.execSQL("UPDATE grammar_progress SET status = 'MASTERED', known = 1 WHERE completed = 1")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS vocab_catalog (
                        id TEXT NOT NULL PRIMARY KEY,
                        word TEXT NOT NULL,
                        reading TEXT NOT NULL,
                        romaji TEXT NOT NULL,
                        jlptLevel TEXT NOT NULL,
                        topic TEXT NOT NULL,
                        verificationStatus TEXT NOT NULL,
                        contentVersion TEXT NOT NULL,
                        payloadJson TEXT NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS index_vocab_catalog_jlptLevel ON vocab_catalog (jlptLevel)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_vocab_catalog_topic ON vocab_catalog (topic)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_vocab_catalog_word ON vocab_catalog (word)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_vocab_catalog_reading ON vocab_catalog (reading)")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS vocab_categories (
                        entryId TEXT NOT NULL,
                        category TEXT NOT NULL,
                        PRIMARY KEY(entryId, category)
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS index_vocab_categories_category ON vocab_categories (category)")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS vocab_catalog_meta (
                        key TEXT NOT NULL PRIMARY KEY,
                        contentVersion TEXT NOT NULL,
                        entryCount INTEGER NOT NULL,
                        importedAtMillis INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS srs_cards (
                        cardKey TEXT NOT NULL PRIMARY KEY,
                        entityId TEXT NOT NULL,
                        entityType TEXT NOT NULL,
                        direction TEXT NOT NULL,
                        status TEXT NOT NULL,
                        difficulty REAL NOT NULL,
                        stability REAL NOT NULL,
                        intervalDays INTEGER NOT NULL,
                        easeFactor REAL NOT NULL,
                        reps INTEGER NOT NULL,
                        lapses INTEGER NOT NULL,
                        learningStepIndex INTEGER NOT NULL,
                        dueAtMillis INTEGER NOT NULL,
                        lastReviewAtMillis INTEGER NOT NULL,
                        updatedAtMillis INTEGER NOT NULL,
                        synced INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS index_srs_cards_entityId ON srs_cards (entityId)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_srs_cards_entityType_direction ON srs_cards (entityType, direction)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_srs_cards_dueAtMillis ON srs_cards (dueAtMillis)")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS review_logs (
                        id TEXT NOT NULL PRIMARY KEY,
                        entityId TEXT NOT NULL,
                        entityType TEXT NOT NULL,
                        direction TEXT NOT NULL,
                        rating INTEGER NOT NULL,
                        stateBefore TEXT NOT NULL,
                        stabilityBefore REAL NOT NULL,
                        stabilityAfter REAL NOT NULL,
                        difficultyBefore REAL NOT NULL,
                        difficultyAfter REAL NOT NULL,
                        elapsedDays REAL NOT NULL,
                        scheduledDays INTEGER NOT NULL,
                        responseTimeMillis INTEGER NOT NULL,
                        reviewedAtMillis INTEGER NOT NULL,
                        synced INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS index_review_logs_entityId ON review_logs (entityId)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_review_logs_reviewedAtMillis ON review_logs (reviewedAtMillis)")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS reading_notes (
                        passageId TEXT NOT NULL PRIMARY KEY,
                        completed INTEGER NOT NULL,
                        timeSpentSeconds INTEGER NOT NULL,
                        wordsEncountered INTEGER NOT NULL,
                        wordsUnderstood INTEGER NOT NULL,
                        note TEXT NOT NULL,
                        highlightedSentencesCsv TEXT NOT NULL,
                        updatedAtMillis INTEGER NOT NULL,
                        synced INTEGER NOT NULL
                    )
                    """.trimIndent()
                )

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS journal_entries (
                        id TEXT NOT NULL PRIMARY KEY,
                        title TEXT NOT NULL,
                        bodyJapanese TEXT NOT NULL,
                        translationNote TEXT NOT NULL,
                        jlptLevel TEXT NOT NULL,
                        createdAtMillis INTEGER NOT NULL,
                        updatedAtMillis INTEGER NOT NULL,
                        synced INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Strictly additive FSRS-6 columns on srs_cards (preserves all existing cards)
                db.execSQL("ALTER TABLE srs_cards ADD COLUMN step INTEGER")
                db.execSQL("ALTER TABLE srs_cards ADD COLUMN buriedUntilMillis INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE srs_cards ADD COLUMN track TEXT NOT NULL DEFAULT 'VOCAB'")
                db.execSQL("ALTER TABLE srs_cards ADD COLUMN cardType TEXT NOT NULL DEFAULT 'VOCAB_JP_TO_MEANING'")
                db.execSQL("ALTER TABLE srs_cards ADD COLUMN createdAtMillis INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE srs_cards ADD COLUMN fsrsVersion INTEGER NOT NULL DEFAULT 6")
                db.execSQL("UPDATE srs_cards SET track = CASE entityType WHEN 'KANJI' THEN 'KANJI' WHEN 'GRAMMAR' THEN 'GRAMMAR' WHEN 'LISTENING' THEN 'LISTENING' WHEN 'SENTENCE' THEN 'READING' ELSE 'VOCAB' END")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_srs_cards_status_dueAtMillis ON srs_cards (status, dueAtMillis)")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_srs_cards_track_status ON srs_cards (track, status)")

                // Strictly additive FSRS-6 columns on review_logs (preserves all historical review logs)
                db.execSQL("ALTER TABLE review_logs ADD COLUMN scheduledAtMillis INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE review_logs ADD COLUMN desiredRetention REAL NOT NULL DEFAULT 0.90")
                db.execSQL("ALTER TABLE review_logs ADD COLUMN weightsVersion TEXT NOT NULL DEFAULT 'fsrs6-default'")
                db.execSQL("CREATE INDEX IF NOT EXISTS index_review_logs_entityType_reviewedAtMillis ON review_logs (entityType, reviewedAtMillis)")

                // FSRS-6 weight optimization backup history
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS fsrs_settings_backup (
                        id TEXT NOT NULL PRIMARY KEY,
                        weightsCsv TEXT NOT NULL,
                        weightsVersion TEXT NOT NULL,
                        optimizedAtMillis INTEGER NOT NULL,
                        reviewCountUsed INTEGER NOT NULL,
                        logLossBefore REAL NOT NULL,
                        logLossAfter REAL NOT NULL,
                        brierBefore REAL NOT NULL,
                        brierAfter REAL NOT NULL,
                        note TEXT NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        @Volatile
        private var instance: KotoPathDatabase? = null

        fun getInstance(context: Context): KotoPathDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    KotoPathDatabase::class.java,
                    "kotopath_local.db"
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
