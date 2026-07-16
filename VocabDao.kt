package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.VocabEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabDao {
    @Query("SELECT * FROM vocabulary ORDER BY frequencyRank ASC")
    fun getAllVocab(): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocabulary WHERE id = :id LIMIT 1")
    suspend fun getVocabById(id: String): VocabEntity?

    @Query("SELECT * FROM vocabulary WHERE cefrLevel = :level ORDER BY frequencyRank ASC")
    fun getVocabByCefr(level: String): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocabulary WHERE word LIKE '%' || :query || '%' OR translationEn LIKE '%' || :query || '%' OR translationFr LIKE '%' || :query || '%'")
    fun searchVocab(query: String): Flow<List<VocabEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(list: List<VocabEntity>)

    @Query("SELECT COUNT(*) FROM vocabulary")
    suspend fun getCount(): Int
}
