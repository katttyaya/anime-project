package com.example.animeproject.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeproject.core.domain.model.Anime
import com.example.animeproject.core.domain.repository.AnimeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AnimeDetailsViewModel(
    private val repository: AnimeRepository,
    private val animeId: String
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Anime>>(UiState.Loading)
    val uiState: StateFlow<UiState<Anime>> = _uiState.asStateFlow()

    init {
        loadAnime()
    }

    private fun loadAnime() {
        viewModelScope.launch {
            try {
                val anime = repository.getAnimeById(animeId)
                if (anime != null) {
                    _uiState.value = UiState.Success(anime)
                } else {
                    _uiState.value = UiState.Error("Аниме не найдено")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Ошибка загрузки")
            }
        }
    }
}