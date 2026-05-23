package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DictRepository(private val dictDao: DictDao) {

    fun getLanguageNote(id: String): Flow<LanguageNote?> = dictDao.getLanguageNote(id)

    fun getAllLanguageNotes(): Flow<List<LanguageNote>> = dictDao.getAllLanguageNotes()

    suspend fun saveLanguageNote(id: String, noteText: String) {
        if (noteText.trim().isEmpty()) {
            dictDao.deleteLanguageNote(id)
        } else {
            dictDao.insertLanguageNote(
                LanguageNote(
                    languageId = id,
                    noteText = noteText,
                    updatedAt = System.currentTimeMillis()
                )
            )
        }
    }

    fun getFavoriteLanguageIds(): Flow<Set<String>> = dictDao.getFavoriteLanguages().map { list ->
        list.filter { it.isFavorite }.map { it.languageId }.toSet()
    }

    fun getExerciseProgress(languageId: String): Flow<List<ExerciseProgress>> = dictDao.getExerciseProgress(languageId)

    suspend fun toggleFavorite(id: String, isNowFavorite: Boolean) {
        dictDao.insertFavorite(FavoriteLanguage(languageId = id, isFavorite = isNowFavorite))
    }

    fun getExerciseProgressMap(): Flow<Map<String, List<ExerciseProgress>>> = dictDao.getAllExerciseProgress().map { progressList ->
        progressList.groupBy { it.languageId }
    }

    suspend fun saveExerciseProgress(languageId: String, exerciseIdx: Int, isCompleted: Boolean, selectedAnswerIdx: Int) {
        val uniqueId = "${languageId}_$exerciseIdx"
        dictDao.insertExerciseProgress(
            ExerciseProgress(
                id = uniqueId,
                languageId = languageId,
                exerciseIndex = exerciseIdx,
                isCompleted = isCompleted,
                selectedAnswerIndex = selectedAnswerIdx
            )
        )
    }
}
