package com.example.rickandmorty.ui.screens.list

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.data.RickAndMortyRepository
import com.example.rickandmorty.model.CharacterDto
import kotlinx.coroutines.launch

data class CharacterListUiState(
    val characters: List<CharacterDto> = emptyList(),
    val isLoading: Boolean = false,
    val isPaginating: Boolean = false,
    val error: String? = null,
    val endReached: Boolean = false
)

class CharacterListViewModel(
    private val repository: RickAndMortyRepository
) : ViewModel() {

    var uiState by mutableStateOf(CharacterListUiState())
        private set

    private var currentPage = 1

    init {
        loadNextPage()
    }

    fun loadNextPage() {
        // Защита от дублирующих запросов и выхода за пределы страниц
        if (uiState.isLoading || uiState.isPaginating || uiState.endReached) return

        viewModelScope.launch {
            uiState = if (currentPage == 1) {
                uiState.copy(isLoading = true, error = null)
            } else {
                uiState.copy(isPaginating = true, error = null)
            }

            try {
                val response = repository.getCharacters(currentPage)
                currentPage++
                uiState = uiState.copy(
                    characters = uiState.characters + response.results,
                    isLoading = false,
                    isPaginating = false,
                    endReached = response.info.next == null
                )
            } catch (e: Exception) {
                uiState = uiState.copy(
                    isLoading = false,
                    isPaginating = false,
                    error = e.localizedMessage ?: "Ошибка загрузки данных"
                )
            }
        }
    }
}
