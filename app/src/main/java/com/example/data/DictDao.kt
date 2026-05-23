package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface DictDao {
    // ---- Notes ----
    @Query("SELECT * FROM language_notes WHERE languageId = :languageId")
    fun getLanguageNote(languageId: String): Flow<LanguageNote?>

    @Query("SELECT * FROM language_notes")
    fun getAllLanguageNotes(): Flow<List<LanguageNote>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLanguageNote(note: LanguageNote)

    @Query("DELETE FROM language_notes WHERE languageId = :languageId")
    suspend fun deleteLanguageNote(languageId: String)


    // ---- Exercise Progress ----
    @Query("SELECT * FROM exercise_progress WHERE languageId = :languageId")
    fun getExerciseProgress(languageId: String): Flow<List<ExerciseProgress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExerciseProgress(progress: ExerciseProgress)

    @Query("SELECT * FROM exercise_progress")
    fun getAllExerciseProgress(): Flow<List<ExerciseProgress>>


    // ---- Favorites ----
    @Query("SELECT * FROM favorite_languages")
    fun getFavoriteLanguages(): Flow<List<FavoriteLanguage>>

    @Query("SELECT * FROM favorite_languages WHERE languageId = :languageId")
    fun getFavorite(languageId: String): Flow<FavoriteLanguage?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteLanguage)
}
