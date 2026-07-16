package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "conversational_spoken")
data class ConversationalEntity(
    @PrimaryKey val id: String,
    val phrase: String,            // e.g. "halt / eben", "Bock haben auf", "Mach dir keinen Kopf"
    val category: String,          // "Modalpartikeln", "Conversational Idiom", "Spoken Transition"
    val register: String,          // "Colloquial Spoken", "Daily Conversational", "Standard Spoken"
    val cefrLevel: String,         // B1, B2, C1
    val translationEn: String,
    val translationFr: String,
    val spokenExampleDe: String,   // "Das ist halt so, da kann man nichts machen."
    val spokenExampleEn: String,
    val spokenExampleFr: String
)
