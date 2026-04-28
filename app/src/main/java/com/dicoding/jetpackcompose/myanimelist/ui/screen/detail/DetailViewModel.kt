package com.dicoding.jetpackcompose.myanimelist.ui.screen.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.jetpackcompose.myanimelist.data.Repository
import com.dicoding.jetpackcompose.myanimelist.model.Anime
import com.dicoding.jetpackcompose.myanimelist.ui.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailViewModel(private val repository: Repository) : ViewModel() {
    private val _uiState: MutableStateFlow<UiState<Anime>> = MutableStateFlow(UiState.Loading)
    val uiState: StateFlow<UiState<Anime>> get() = _uiState

    fun getAnimeById(id: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _uiState.value = UiState.Success(repository.getAnimeById(id))
        }
    }

    fun addToFavorite(id: String, isFavorite: Boolean) =
        viewModelScope.launch {
            repository.updateFavoriteAnime(id, isFavorite)
                .collect {
                    if (it) getAnimeById(id)
                }
        }
}