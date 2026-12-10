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
    val level: Int, // 1 = Başlangıç, 2 = Orta, 3 = İleri
    val category: String,
    val contentArabic: String,
    val contentTransliteration: String,
    val contentTurkish: String,
    val keyVocabulary: String,
    val iconResName: String,
    val isCompleted: Boolean = false
)
