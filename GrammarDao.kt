package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.GrammarEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GrammarDao {
    @Query("SELECT * FROM grammar_topics ORDER BY id ASC")
    fun getAllGrammar(): Flow<List<GrammarEntity>>

    @Query("SELECT * FROM grammar_topics WHERE cefrLevel = :level")
    fun getGrammarByLevel(level: String): Flow<List<GrammarEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(list: List<GrammarEntity>)

    @Query("SELECT COUNT(*) FROM grammar_topics")
    suspend fun getCount(): Int
}
