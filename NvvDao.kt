package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.NvvEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NvvDao {
    @Query("SELECT * FROM nomen_verb_verbindungen")
    fun getAllNvv(): Flow<List<NvvEntity>>

    @Query("SELECT * FROM nomen_verb_verbindungen WHERE id = :id LIMIT 1")
    suspend fun getNvvById(id: String): NvvEntity?

    @Query("SELECT * FROM nomen_verb_verbindungen WHERE noun LIKE '%' || :query || '%' OR fullExpression LIKE '%' || :query || '%' OR translationEn LIKE '%' || :query || '%' OR translationFr LIKE '%' || :query || '%'")
    fun searchNvv(query: String): Flow<List<NvvEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBatch(list: List<NvvEntity>)

    @Query("SELECT COUNT(*) FROM nomen_verb_verbindungen")
    suspend fun getCount(): Int
}
