package com.example.cityguide.ui

import androidx.lifecycle.ViewModel
import com.example.cityguide.data.CityGuideDataSource
import com.example.cityguide.model.Category
import com.example.cityguide.model.Place
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CityGuideUiState(
    val categories: List<Category> = emptyList(),
    val currentCategory: Category? = null,
    val places: List<Place> = emptyList(),
    val selectedPlace: Place? = null
)

class CityGuideViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        CityGuideUiState(categories = CityGuideDataSource.categories)
    )
    val uiState: StateFlow<CityGuideUiState> = _uiState.asStateFlow()

    fun selectCategory(category: Category) {
        _uiState.update {
            it.copy(
                currentCategory = category,
                places = CityGuideDataSource.places.filter { place -> place.categoryId == category.id },
                selectedPlace = null // Сбрасываем выбранное место при смене категории
            )
        }
    }

    fun selectPlace(place: Place) {
        _uiState.update { it.copy(selectedPlace = place) }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedPlace = null) }
    }
}