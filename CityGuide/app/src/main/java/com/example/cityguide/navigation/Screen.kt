package com.example.cityguide.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Category : Screen("category/{categoryId}") {
        fun createRoute(categoryId: String) = "category/$categoryId"
    }
    object Detail : Screen("detail/{placeId}") {
        fun createRoute(placeId: String) = "detail/$placeId"
    }
}