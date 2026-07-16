package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "grammar_topics")
data class GrammarEntity(
    @PrimaryKey val id: String,
    val cefrLevel: String,         // "A1-A2", "B1", "B2", "C1"
    val title: String,             // e.g. "Kasus & Artikeldeklination"
    val category: String,          // "Nouns", "Verbs", "Syntax", "Moods"
    val formula: String,           // e.g. "Nom = Subject | Akk = Direct Object"
    val explanationEn: String,
    val explanationFr: String,
    val declensionTable: String,   // Declension grid formatted text
    val exampleDe: String,
    val exampleEn: String,
    val exampleFr: String
)
