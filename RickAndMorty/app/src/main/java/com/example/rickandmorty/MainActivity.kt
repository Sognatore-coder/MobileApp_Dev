package com.example.rickandmorty

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rickandmorty.ui.screens.detail.CharacterDetailScreen
import com.example.rickandmorty.ui.screens.list.CharacterListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "list") {
                composable("list") {
                    CharacterListScreen(
                        onCharacterClick = { id -> navController.navigate("detail/$id") }
                    )
                }
                composable(
                    route = "detail/{characterId}",
                    arguments = listOf(navArgument("characterId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val id = backStackEntry.arguments?.getInt("characterId") ?: return@composable
                    CharacterDetailScreen(
                        characterId = id,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
