package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "language_notes")
data class LanguageNote(
    @PrimaryKey val languageId: String,
    val noteText: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "exercise_progress")
data class ExerciseProgress(
    @PrimaryKey val id: String, // Formato: "languageId_exerciseIndex"
    val languageId: String,
    val exerciseIndex: Int,
    val isCompleted: Boolean,
    val selectedAnswerIndex: Int
)

@Entity(tableName = "favorite_languages")
data class FavoriteLanguage(
    @PrimaryKey val languageId: String,
    val isFavorite: Boolean = false
)
