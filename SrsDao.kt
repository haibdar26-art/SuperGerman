package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.SrsRecordEntity
import com.supergerman.fluency.data.entities.UserStatsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SrsDao {
    @Query("SELECT * FROM srs_records WHERE nextReviewTimestamp <= :currentTime ORDER BY nextReviewTimestamp ASC")
    fun getDueItems(currentTime: Long): Flow<List<SrsRecordEntity>>

    @Query("SELECT * FROM srs_records WHERE itemId = :id LIMIT 1")
    suspend fun getSrsRecord(id: String): SrsRecordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSrsRecord(record: SrsRecordEntity)

    @Query("SELECT * FROM user_stats WHERE id = 1 LIMIT 1")
    fun getUserStats(): Flow<UserStatsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUserStats(stats: UserStatsEntity)
}
