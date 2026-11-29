package com.example.rickandmorty.ui.screens.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.RickAndMortyRepository
import com.example.rickandmorty.model.CharacterDto
import com.example.rickandmorty.model.EpisodeDto
import kotlinx.coroutines.launch

sealed interface CharacterDetailUiState {
    object Loading : CharacterDetailUiState
    data class Success(
        val character: CharacterDto,
        val episodes: List<EpisodeDto>
    ) : CharacterDetailUiState
    data class Error(val message: String) : CharacterDetailUiState
}

class CharacterDetailViewModel(
    private val characterId: Int,
    private val repository: RickAndMortyRepository
) : ViewModel() {

    var uiState: CharacterDetailUiState by mutableStateOf(CharacterDetailUiState.Loading)
        private set

    init {
        loadCharacter()
    }

    fun loadCharacter() {
        viewModelScope.launch {
            uiState = CharacterDetailUiState.Loading
            uiState = try {
                val (character, episodes) = repository.getCharacterWithEpisodes(characterId)
                CharacterDetailUiState.Success(character, episodes)
            } catch (e: Exception) {
                CharacterDetailUiState.Error(e.localizedMessage ?: "Не удалось загрузить профиль")
            }
        }
    }
}
