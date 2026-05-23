package com.example.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class TechUiItem(
    val tech: TechDetail,
    val isFavorite: Boolean,
    val hasNotes: Boolean,
    val completedExercisesCount: Int,
    val totalExercisesCount: Int
)

class DictViewModel(private val repository: DictRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()

    private val _favoritesOnly = MutableStateFlow(false)
    val favoritesOnly: StateFlow<Boolean> = _favoritesOnly.asStateFlow()

    // Combined stream representing the list of Technologies under search and filters
    val techItems: StateFlow<List<TechUiItem>> = combine(
        combine(_searchQuery, _selectedCategory, _favoritesOnly) { q, cat, favs ->
            Triple(q, cat, favs)
        },
        repository.getFavoriteLanguageIds(),
        repository.getExerciseProgressMap(),
        repository.getAllLanguageNotes()
    ) { filters, favIds, progressMap, notesList ->
        val (query, category, favOnly) = filters
        val activeNotes = notesList.filter { it.noteText.trim().isNotEmpty() }.map { it.languageId }.toSet()

        LanguageData.languages.map { tech ->
            val progressList = progressMap[tech.id] ?: emptyList()
            val completedCount = progressList.filter { it.isCompleted }.size
            TechUiItem(
                tech = tech,
                isFavorite = favIds.contains(tech.id),
                hasNotes = activeNotes.contains(tech.id),
                completedExercisesCount = completedCount,
                totalExercisesCount = tech.exercises.size
            )
        }.filter { item ->
            val matchesQuery = query.isEmpty() ||
                    item.tech.name.contains(query, ignoreCase = true) ||
                    item.tech.concept.contains(query, ignoreCase = true) ||
                    item.tech.category.contains(query, ignoreCase = true) ||
                    item.tech.bestPractices.any { it.contains(query, ignoreCase = true) }

            val matchesCategory = category == null || item.tech.category == category
            val matchesFav = !favOnly || item.isFavorite

            matchesQuery && matchesCategory && matchesFav
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    // Retrieve categories dynamically
    val categories: List<String> = LanguageData.languages.map { it.category }.distinct()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategory(category: String?) {
        _selectedCategory.value = category
    }

    fun toggleFavoritesFilter() {
        _favoritesOnly.value = !_favoritesOnly.value
    }

    // ---- Operations ----
    fun toggleFavorite(languageId: String, isCurrentlyFavorite: Boolean) {
        viewModelScope.launch {
            repository.toggleFavorite(languageId, !isCurrentlyFavorite)
        }
    }

    // Get note flow for visual display
    fun getNoteForLanguage(languageId: String): Flow<LanguageNote?> {
        return repository.getLanguageNote(languageId)
    }

    // Save developer custom notes
    fun saveNote(languageId: String, text: String) {
        viewModelScope.launch {
            repository.saveLanguageNote(languageId, text)
        }
    }

    // Get solved answers/progress for a specific language
    fun getExerciseProgress(languageId: String): Flow<List<ExerciseProgress>> {
        return repository.getExerciseProgress(languageId)
    }

    // Save interactive exercise result
    fun submitAnswer(languageId: String, exerciseIdx: Int, selectedIdx: Int, isCorrect: Boolean) {
        viewModelScope.launch {
            repository.saveExerciseProgress(
                languageId = languageId,
                exerciseIdx = exerciseIdx,
                isCompleted = isCorrect,
                selectedAnswerIdx = selectedIdx
            )
        }
    }

    // Clear progress for a specific language
    fun resetProgress(languageId: String, totalExercises: Int) {
        viewModelScope.launch {
            for (idx in 0 until totalExercises) {
                repository.saveExerciseProgress(
                    languageId = languageId,
                    exerciseIdx = idx,
                    isCompleted = false,
                    selectedAnswerIdx = -1
                )
            }
        }
    }

    // Factory Provider
    companion object {
        fun provideFactory(context: Context): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val database = DictDatabase.getDatabase(context)
                    val repository = DictRepository(database.dictDao())
                    return DictViewModel(repository) as T
                }
            }
        }
    }
}
