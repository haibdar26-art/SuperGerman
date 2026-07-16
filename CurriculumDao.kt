package com.supergerman.fluency.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.supergerman.fluency.data.entities.CurriculumUnitEntity
import com.supergerman.fluency.data.entities.LessonNodeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CurriculumDao {
    @Query("SELECT * FROM curriculum_units WHERE sectionId = :sectionId")
    fun getUnitsBySection(sectionId: String): Flow<List<CurriculumUnitEntity>>

    @Query("SELECT * FROM lesson_nodes WHERE unitId = :unitId")
    fun getNodesByUnit(unitId: String): Flow<List<LessonNodeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUnits(units: List<CurriculumUnitEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNodes(nodes: List<LessonNodeEntity>)

    @Query("UPDATE lesson_nodes SET status = :status WHERE nodeId = :nodeId")
    suspend fun updateNodeStatus(nodeId: String, status: String)
}
