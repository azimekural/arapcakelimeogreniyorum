package com.azimut.arapcakelimeogreniyorum.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing an Arabic reading story with level, translations, and vocabulary.
 */
@Entity(tableName = "stories")
data class StoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val titleArabic: String,
    val titleTurkish: String,
    val level: Int, // 1 = Beginner, 2 = Intermediate, 3 = Advanced
    val category: String,
    val contentArabic: String,
    val contentTransliteration: String,
    val contentTurkish: String,
    val keyVocabulary: String,
    val iconResName: String,
    val isCompleted: Boolean = false
)
