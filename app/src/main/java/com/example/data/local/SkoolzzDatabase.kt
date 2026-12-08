package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Database(
    entities = [
        SubjectPeriodEntity::class,
        HomeworkEntity::class,
        LearningMaterialEntity::class,
        GlossaryEntryEntity::class,
        PresentationEntity::class,
        PairedDeviceEntity::class,
        WatchCheatSheetEntity::class,
        NotificationLogEntity::class,
        SyncQueueEntity::class,
        AiTaskHistoryEntity::class,
        SyncConflictEntity::class,
        CeFolderEntity::class,
        FlashcardDeckEntity::class
    ],
    version = 7,
    exportSchema = false
)
abstract class SkoolzzDatabase : RoomDatabase() {
    abstract fun subjectPeriodDao(): SubjectPeriodDao
    abstract fun homeworkDao(): HomeworkDao
    abstract fun learningMaterialDao(): LearningMaterialDao
    abstract fun glossaryDao(): GlossaryDao
    abstract fun presentationDao(): PresentationDao
    abstract fun deviceSyncDao(): DeviceSyncDao
    abstract fun ceFolderDao(): CeFolderDao
    abstract fun flashcardDeckDao(): FlashcardDeckDao

    companion object {
        @Volatile
        private var INSTANCE: SkoolzzDatabase? = null

        private val MIGRATION_2_3 = object : androidx.room.migration.Migration(2, 3) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE presentations ADD COLUMN originalSlidesJson TEXT NOT NULL DEFAULT ''")
            }
        }

        private val MIGRATION_3_4 = object : androidx.room.migration.Migration(3, 4) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                // Schema unverändert gegenüber v3
            }
        }

        private val MIGRATION_4_5 = object : androidx.room.migration.Migration(4, 5) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE sync_queue ADD COLUMN payloadJson TEXT NOT NULL DEFAULT ''")
            }
        }

        private val MIGRATION_5_6 = object : androidx.room.migration.Migration(5, 6) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `ce_folders` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`subjectName` TEXT NOT NULL, " +
                        "`ceCode` TEXT NOT NULL, " +
                        "`chapterTitle` TEXT NOT NULL DEFAULT '', " +
                        "`startPage` INTEGER NOT NULL DEFAULT 1, " +
                        "`endPage` INTEGER NOT NULL DEFAULT 1, " +
                        "`notes` TEXT NOT NULL DEFAULT '', " +
                        "`createdAtMillis` INTEGER NOT NULL DEFAULT 0)"
                )
            }
        }

        private val MIGRATION_6_7 = object : androidx.room.migration.Migration(6, 7) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `flashcard_decks` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                        "`title` TEXT NOT NULL, " +
                        "`ceCode` TEXT NOT NULL, " +
                        "`masteryPercent` INTEGER NOT NULL DEFAULT 0, " +
                        "`cardsJson` TEXT NOT NULL, " +
                        "`createdAtMillis` INTEGER NOT NULL DEFAULT 0)"
                )
            }
        }

        fun getInstance(context: Context): SkoolzzDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SkoolzzDatabase::class.java,
                    "skoolzz_hs_db"
                ).addMigrations(MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6, MIGRATION_6_7)
                    .fallbackToDestructiveMigration(true)
                    .build().also { db ->
                        INSTANCE = db
                        CoroutineScope(Dispatchers.IO).launch {
                            seedFachbuchOnly(db)
                        }
                    }
            }
        }

        suspend fun seedFachbuchOnly(db: SkoolzzDatabase) {
            val now = System.currentTimeMillis()
            if (db.learningMaterialDao().observeAllMaterials().first().isEmpty()) {
                db.learningMaterialDao().insert(
                    LearningMaterialEntity(
                        title = "Fachbuch Pflegefachassistent • Gesamtausgabe",
                        ceCode = "",
                        topicGroup = "Fachbuch",
                        category = MaterialCategory.FACHBUCH.name,
                        chapterTitle = "Cover (Seite 0) bis Seite 688",
                        pageNumber = 0,
                        totalPages = 688,
                        originalContent = "Integriertes digitales Lehrbuch Pflegefachassistent (Klasse PFA 26.27b). Startet am Cover (Seite 0) ohne vorab eingetragene CEs — Kapitel und CEs erscheinen erst, wenn du eigene Fächer bzw. Mappen anlegst.",
                        editableContent = "",
                        isFavorite = false,
                        lessonDateLabel = "Integriertes Lehrbuch",
                        lastOpenedMillis = now
                    )
                )
            }
        }
    }
}
