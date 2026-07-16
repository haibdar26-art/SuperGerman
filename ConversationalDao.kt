package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.ConversationalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ConversationalDao {
    @Query("SELECT * FROM conversational_spoken ORDER BY cefrLevel ASC")
    fun getAllConversational(): Flow<List<ConversationalEntity>>

    @Query("SELECT * FROM conversational_spoken WHERE category = :category")
    fun getByCategory(category: String): Flow<List<ConversationalEntity>>

    @Query("SELECT * FROM conversational_spoken WHERE phrase LIKE '%' || :query || '%' OR translationEn LIKE '%' || :query || '%'")
    fun searchConversational(query: String): Flow<List<ConversationalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(list: List<ConversationalEntity>)

    @Query("SELECT COUNT(*) FROM conversational_spoken")
    suspend fun getCount(): Int
}
