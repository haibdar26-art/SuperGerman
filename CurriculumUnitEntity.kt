package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "curriculum_units")
data class CurriculumUnitEntity(
    @PrimaryKey val unitId: String,
    val sectionId: String,          // e.g. "sec_a1_a2", "sec_b1", "sec_b2", "sec_c1"
    val cefrLevel: String,          // "A1-A2", "B1", "B2", "C1"
    val unitTitle: String,          // e.g. "Unit 1: Gender Colors & 4 Cases"
    val unitDescription: String,
    val isUnlocked: Boolean = true
)

@Entity(tableName = "lesson_nodes")
data class LessonNodeEntity(
    @PrimaryKey val nodeId: String,
    val unitId: String,
    val title: String,
    val type: String,               // "VOCAB", "NVV", "VERB_PREP", "GRAMMAR", "CLOZE", "SYNTAX", "CHEST"
    val status: String = "LOCKED",  // "COMPLETED", "UNLOCKED", "LOCKED"
    val xpReward: Int = 20
)
