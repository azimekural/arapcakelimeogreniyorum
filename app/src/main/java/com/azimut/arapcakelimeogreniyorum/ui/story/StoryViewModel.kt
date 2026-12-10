package com.azimut.arapcakelimeogreniyorum.ui.story

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.azimut.arapcakelimeogreniyorum.data.local.entity.StoryEntity
import com.azimut.arapcakelimeogreniyorum.data.repository.ArabicLearningRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private data class FilterState(
    val levelFilter: Int,
    val query: String,
    val selectedId: Int?,
    val translitVisible: Boolean,
    val translationVisible: Boolean
)

data class StoryUiState(
    val stories: List<StoryEntity> = emptyList(),
    val filteredStories: List<StoryEntity> = emptyList(),
    val selectedLevelFilter: Int = 0, // 0 = Tüm Hikayeler, 1 = Başlangıç, 2 = Orta, 3 = İleri
    val searchQuery: String = "",
    val selectedStoryId: Int? = null,
    val selectedStory: StoryEntity? = null,
    val showTransliteration: Boolean = true,
    val showTranslation: Boolean = true,
    val isLoading: Boolean = false
)

class StoryViewModel(
    private val repository: ArabicLearningRepository
) : ViewModel() {

    private val _selectedLevelFilter = MutableStateFlow(0)
    private val _searchQuery = MutableStateFlow("")
    private val _selectedStoryId = MutableStateFlow<Int?>(null)
    private val _showTransliteration = MutableStateFlow(true)
    private val _showTranslation = MutableStateFlow(true)

    private val _filterState = combine(
        _selectedLevelFilter,
        _searchQuery,
        _selectedStoryId,
        _showTransliteration,
        _showTranslation
    ) { levelFilter, query, selectedId, translitVisible, translationVisible ->
        FilterState(levelFilter, query, selectedId, translitVisible, translationVisible)
    }

    val uiState: StateFlow<StoryUiState> = combine(
        repository.getAllStories(),
        _filterState
    ) { stories, filter ->
        val filtered = stories.filter { story ->
            val matchesLevel = (filter.levelFilter == 0 || story.level == filter.levelFilter)
            val matchesQuery = filter.query.isBlank() ||
                    story.titleArabic.contains(filter.query, ignoreCase = true) ||
                    story.titleTurkish.contains(filter.query, ignoreCase = true) ||
                    story.category.contains(filter.query, ignoreCase = true)
            matchesLevel && matchesQuery
        }

        val currentStory = filter.selectedId?.let { id ->
            stories.find { it.id == id }
        }

        StoryUiState(
            stories = stories,
            filteredStories = filtered,
            selectedLevelFilter = filter.levelFilter,
            searchQuery = filter.query,
            selectedStoryId = filter.selectedId,
            selectedStory = currentStory,
            showTransliteration = filter.translitVisible,
            showTranslation = filter.translationVisible,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = StoryUiState(isLoading = true)
    )

    fun setLevelFilter(level: Int) {
        _selectedLevelFilter.update { level }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.update { query }
    }

    fun selectStory(storyId: Int?) {
        _selectedStoryId.update { storyId }
    }

    fun toggleTransliteration() {
        _showTransliteration.update { !it }
    }

    fun toggleTranslation() {
        _showTranslation.update { !it }
    }

    fun updateStoryProgress(storyId: Int, isCompleted: Boolean) {
        viewModelScope.launch {
            repository.updateStoryProgress(storyId, isCompleted)
        }
    }

    class Factory(private val repository: ArabicLearningRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(StoryViewModel::class.java)) {
                return StoryViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
