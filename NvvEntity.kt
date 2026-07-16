package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "nomen_verb_verbindungen")
data class NvvEntity(
    @PrimaryKey val id: String,
    val noun: String,
    val verb: String,
    val fullExpression: String, // e.g. "eine Entscheidung treffen"
    val literalMeaning: String? = null,
    val cefrLevel: String, // B1, B2
    val translationEn: String,
    val translationFr: String,
    val clozeSentenceDe: String, // "Er muss heute eine wichtige ___ treffen."
    val clozeTargetWord: String, // "Entscheidung"
    val exampleDe: String,
    val exampleEn: String,
    val exampleFr: String
)
