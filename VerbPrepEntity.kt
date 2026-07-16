package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "verben_mit_praepositionen")
data class VerbPrepEntity(
    @PrimaryKey val id: String,
    val verb: String,                // e.g. "denken", "sich freuen", "beruhen"
    val preposition: String,         // e.g. "an", "auf", "für", "mit", "von"
    val case: String,                // e.g. "Akkusativ", "Dativ", "Genitiv"
    val fullPhrase: String,          // e.g. "denken an + Akkusativ"
    val isReflexive: Boolean = false, // true for "sich freuen auf"
    val cefrLevel: String,           // B1, B2, C1
    val topicTag: String? = null,    // "Mind", "Work", "Daily Life"
    val translationEn: String,
    val translationFr: String,
    val clozeSentenceDe: String,     // "Ich muss oft ___ meine Schulzeit denken."
    val clozeTargetWord: String,     // "an"
    val exampleDe: String,
    val exampleEn: String,
    val exampleFr: String
)
