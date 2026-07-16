package com.supergerman.fluency.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vocabulary")
data class VocabEntity(
    @PrimaryKey val id: String,
    val word: String,
    val article: String? = null, // der, die, das
    val plural: String? = null,
    val partOfSpeech: String,
    val cefrLevel: String,
    val frequencyRank: Int,
    val topicTag: String? = null,
    val minimalPairWarning: String? = null, // e.g. "Don't confuse with Einspruch"
    val morphemeBreakdown: String? = null,
    val translationEn: String,
    val translationFr: String,
    val exampleDe: String,
    val exampleEn: String,
    val exampleFr: String
)
