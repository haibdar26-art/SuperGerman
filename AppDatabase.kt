package com.supergerman.fluency.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.supergerman.fluency.data.dao.*
import com.supergerman.fluency.data.entities.*

@Database(
    entities = [
        VocabEntity::class,
        NvvEntity::class,
        VerbPrepEntity::class,
        ConversationalEntity::class,
        GrammarEntity::class,
        CurriculumUnitEntity::class,
        LessonNodeEntity::class,
        SrsRecordEntity::class,
        UserStatsEntity::class
    ],
    version = 5,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vocabDao(): VocabDao
    abstract fun nvvDao(): NvvDao
    abstract fun verbPrepDao(): VerbPrepDao
    abstract fun conversationalDao(): ConversationalDao
    abstract fun grammarDao(): GrammarDao
    abstract fun curriculumDao(): CurriculumDao
    abstract fun srsDao(): SrsDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "supergerman_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
