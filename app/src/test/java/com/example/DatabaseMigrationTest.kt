package com.example

import android.content.Context
import androidx.sqlite.db.SupportSQLiteDatabase
import androidx.sqlite.db.SupportSQLiteOpenHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.KotoPathDatabase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DatabaseMigrationTest {

    @Test
    fun migration3To4To5PreservesAllUserRecordsAndCreatesFsrs6BackupTable() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbName = "test_fsrs6_migration_3_5.db"
        context.deleteDatabase(dbName)

        val helper = FrameworkSQLiteOpenHelperFactory().create(
            SupportSQLiteOpenHelper.Configuration.builder(context)
                .name(dbName)
                .callback(object : SupportSQLiteOpenHelper.Callback(4) {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        db.execSQL(
                            """
                            CREATE TABLE IF NOT EXISTS vocab_progress (
                                entryId TEXT NOT NULL PRIMARY KEY, status TEXT NOT NULL,
                                difficulty REAL NOT NULL, stability REAL NOT NULL,
                                intervalDays INTEGER NOT NULL, easeFactor REAL NOT NULL,
                                reps INTEGER NOT NULL, lapses INTEGER NOT NULL,
                                dueAtMillis INTEGER NOT NULL, lastReviewAtMillis INTEGER NOT NULL,
                                favorite INTEGER NOT NULL, known INTEGER NOT NULL,
                                note TEXT NOT NULL, updatedAtMillis INTEGER NOT NULL, synced INTEGER NOT NULL
                            )
                            """.trimIndent()
                        )
                        db.execSQL(
                            """
                            CREATE TABLE IF NOT EXISTS kanji_progress (
                                entryId TEXT NOT NULL PRIMARY KEY, status TEXT NOT NULL,
                                difficulty REAL NOT NULL, stability REAL NOT NULL,
                                intervalDays INTEGER NOT NULL, easeFactor REAL NOT NULL,
                                reps INTEGER NOT NULL, lapses INTEGER NOT NULL,
                                dueAtMillis INTEGER NOT NULL, lastReviewAtMillis INTEGER NOT NULL,
                                practicedCount INTEGER NOT NULL, favorite INTEGER NOT NULL,
                                note TEXT NOT NULL, updatedAtMillis INTEGER NOT NULL, synced INTEGER NOT NULL
                            )
                            """.trimIndent()
                        )
                        db.execSQL(
                            """
                            CREATE TABLE IF NOT EXISTS grammar_progress (
                                entryId TEXT NOT NULL PRIMARY KEY, completed INTEGER NOT NULL,
                                masteryPercent INTEGER NOT NULL, favorite INTEGER NOT NULL,
                                note TEXT NOT NULL, updatedAtMillis INTEGER NOT NULL, synced INTEGER NOT NULL,
                                status TEXT NOT NULL, known INTEGER NOT NULL
                            )
                            """.trimIndent()
                        )
                        // Create v4 srs_cards, review_logs, reading_notes, journal_entries via MIGRATION_3_4
                        KotoPathDatabase.MIGRATION_3_4.migrate(db)

                        db.execSQL("INSERT INTO vocab_progress VALUES ('v_n5_001', 'REVIEW', 4.2, 6.5, 6, 2.5, 4, 1, 1750100000000, 1749900000000, 1, 0, 'keep me', 1749900000000, 0)")
                        db.execSQL("INSERT INTO kanji_progress VALUES ('k_n5_001', 'MASTERED', 3.5, 25.0, 25, 2.5, 7, 0, 1752000000000, 1749900000000, 3, 1, 'sun', 1749900000000, 1)")
                        db.execSQL("INSERT INTO grammar_progress VALUES ('g_n5_001', 1, 100, 0, 'wa particle', 1749900000000, 1, 'MASTERED', 1)")
                        db.execSQL("INSERT INTO srs_cards VALUES ('k_n5_001:KANJI_TO_READING', 'k_n5_001', 'KANJI', 'KANJI_TO_READING', 'REVIEW', 4.8, 12.0, 12, 2.5, 5, 1, 0, 1751000000000, 1749900000000, 1749900000000, 0)")
                        db.execSQL("INSERT INTO review_logs VALUES ('log_legacy_1', 'k_n5_001', 'KANJI', 'KANJI_TO_READING', 3, 'REVIEW', 8.0, 12.0, 5.0, 4.8, 8.0, 12, 1100, 1749900000000, 0)")
                        db.execSQL("INSERT INTO reading_notes VALUES ('r_n5_01', 1, 140, 42, 39, 'Nice reading', '0,1', 1749900000000, 0)")
                        db.execSQL("INSERT INTO journal_entries VALUES ('j_1', 'Day 1', '日本語を勉強しています。', 'Studying Japanese.', 'N5', 1749900000000, 1749900000000, 0)")
                    }

                    override fun onUpgrade(db: SupportSQLiteDatabase, oldVersion: Int, newVersion: Int) = Unit
                })
                .build()
        )

        val db = helper.writableDatabase
        KotoPathDatabase.MIGRATION_4_5.migrate(db)

        // Verify all existing rows survived intact
        db.query("SELECT note, stability FROM vocab_progress WHERE entryId='v_n5_001'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("keep me", c.getString(0))
            assertEquals(6.5, c.getDouble(1), 1e-6)
        }
        db.query("SELECT status FROM kanji_progress WHERE entryId='k_n5_001'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("MASTERED", c.getString(0))
        }
        db.query("SELECT status, known FROM grammar_progress WHERE entryId='g_n5_001'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("MASTERED", c.getString(0))
            assertEquals(1, c.getInt(1))
        }
        db.query("SELECT track, fsrsVersion, buriedUntilMillis FROM srs_cards WHERE cardKey='k_n5_001:KANJI_TO_READING'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("KANJI", c.getString(0))
            assertEquals(6, c.getInt(1))
            assertEquals(0L, c.getLong(2))
        }
        db.query("SELECT weightsVersion, desiredRetention FROM review_logs WHERE id='log_legacy_1'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("fsrs6-default", c.getString(0))
            assertEquals(0.90, c.getDouble(1), 1e-6)
        }
        db.query("SELECT note FROM reading_notes WHERE passageId='r_n5_01'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("Nice reading", c.getString(0))
        }
        db.query("SELECT title FROM journal_entries WHERE id='j_1'").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals("Day 1", c.getString(0))
        }

        // Verify fsrs_settings_backup table exists and accepts inserts
        db.query("SELECT name FROM sqlite_master WHERE type='table' AND name='fsrs_settings_backup'").use { c ->
            assertTrue("Expected fsrs_settings_backup table after MIGRATION_4_5", c.moveToFirst())
        }
        db.execSQL("INSERT INTO fsrs_settings_backup VALUES ('b1', '0.1,0.2', 'fsrs6-opt-1', 1750000000000, 60, 0.55, 0.48, 0.18, 0.16, 'test backup')")
        db.query("SELECT COUNT(*) FROM fsrs_settings_backup").use { c ->
            assertTrue(c.moveToFirst())
            assertEquals(1, c.getInt(0))
        }

        helper.close()
        context.deleteDatabase(dbName)
    }
}
