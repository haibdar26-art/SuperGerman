package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.VerbPrepEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VerbPrepDao {
    @Query("SELECT * FROM verben_mit_praepositionen ORDER BY cefrLevel ASC")
    fun getAllVerbPreps(): Flow<List<VerbPrepEntity>>

    @Query("SELECT * FROM verben_mit_praepositionen WHERE cefrLevel = :level")
    fun getVerbPrepsByLevel(level: String): Flow<List<VerbPrepEntity>>

    @Query("SELECT * FROM verben_mit_praepositionen WHERE verb LIKE '%' || :query || '%' OR fullPhrase LIKE '%' || :query || '%' OR translationEn LIKE '%' || :query || '%'")
    fun searchVerbPreps(query: String): Flow<List<VerbPrepEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(list: List<VerbPrepEntity>)

    @Query("SELECT COUNT(*) FROM verben_mit_praepositionen")
    suspend fun getCount(): Int
}
