package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "srs_records")
data class SrsRecordEntity(
    @PrimaryKey val itemId: String,
    val itemType: String, // "VOCAB" or "NVV"
    val intervalDays: Int = 1,
    val easeFactor: Float = 2.5f,
    val repetitions: Int = 0,
    val nextReviewTimestamp: Long = System.currentTimeMillis(),
    val status: String = "NEW" // "NEW", "LEARNING", "MASTERED"
)

@Entity(tableName = "user_stats")
data class UserStatsEntity(
    @PrimaryKey val id: Int = 1,
    val xp: Int = 0,
    val streakCount: Int = 0,
    val lastPracticeDate: String = "",
    val streakFreezeAvailable: Boolean = true,
    val dailyGoalXp: Int = 50,
    val dailyXpProgress: Int = 0,
    val heartsEnabled: Boolean = true,
    val currentHearts: Int = 5
)
