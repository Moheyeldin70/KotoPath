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
import com.example.domain.CustomList
import com.example.domain.GrammarProgress
import com.example.domain.GrammarStatus
import com.example.domain.JlptLevel
import com.example.domain.KanjiProgress
import com.example.domain.QuizRecord
import com.example.domain.SrsStatus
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

    suspend fun clearAllUserData() {
        clearVocab()
        clearKanji()
        clearGrammar()
        clearBookmarks()
        clearLists()
        clearQuizzes()
        clearStudyLogs()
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
        VocabCatalogMetaEntity::class
    ],
    version = 3,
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

        @Volatile
        private var instance: KotoPathDatabase? = null

        fun getInstance(context: Context): KotoPathDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    KotoPathDatabase::class.java,
                    "kotopath_local.db"
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
