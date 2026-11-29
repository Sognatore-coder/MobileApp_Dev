package com.example.cityguide.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cityguide.data.CityGuideDataSource
import com.example.cityguide.ui.CategoryScreen
import com.example.cityguide.ui.CityGuideViewModel
import com.example.cityguide.ui.PlaceDetailScreen
import com.example.cityguide.ui.PlaceListScreen

@Composable
fun CityGuideNavHost(
    navController: NavHostController,
    viewModel: CityGuideViewModel,
    windowSizeClass: WindowSizeClass
) {
    val isExpanded = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Expanded

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            CategoryScreen(
                categories = CityGuideDataSource.categories,
                onCategoryClick = { category ->
                    viewModel.selectCategory(category)
                    if (!isExpanded) {
                        navController.navigate(Screen.Category.createRoute(category.id))
                    }
                }
            )
        }

        composable(Screen.Category.route) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getString("categoryId")
            val category = CityGuideDataSource.categories.find { it.id == categoryId }

            if (isExpanded) {
                Row(modifier = Modifier.fillMaxSize()) {
                    Box(modifier = Modifier.weight(0.4f)) {
                        PlaceListScreen(
                            categoryName = category?.name ?: "",
                            places = CityGuideDataSource.places.filter { it.categoryId == categoryId },
                            onPlaceClick = { viewModel.selectPlace(it) },
                            onBackClick = { navController.navigateUp() }
                        )
                    }
                    Box(modifier = Modifier.weight(0.6f)) {
                        viewModel.uiState.value.selectedPlace?.let { place ->
                            PlaceDetailScreen(place = place, onBackClick = { viewModel.clearSelection() })
                        } ?: Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                            Text("Выберите место для просмотра подробностей")
                        }
                    }
                }
            } else {
                // Обычный экран для смартфона
                PlaceListScreen(
                    categoryName = category?.name ?: "",
                    places = CityGuideDataSource.places.filter { it.categoryId == categoryId },
                    onPlaceClick = { place ->
                        viewModel.selectPlace(place)
                        navController.navigate(Screen.Detail.createRoute(place.id))
                    },
                    onBackClick = { navController.navigateUp() }
                )
            }
        }

        composable(Screen.Detail.route) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getString("placeId")
            val place = CityGuideDataSource.places.find { it.id == placeId }
            place?.let {
                PlaceDetailScreen(place = it, onBackClick = { navController.navigateUp() })
            }
        }
    }
}