package com.example.lunchtray

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.lunchtray.ui.LunchTrayAppBar
import com.example.lunchtray.ui.LunchTrayNavHost
import com.example.lunchtray.ui.OrderViewModel

@Composable
fun LunchTrayApp() {
    val navController = rememberNavController()

    val viewModel: OrderViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val currentScreen = LunchTrayScreen.entries.find { it.route == currentRoute } ?: LunchTrayScreen.Start
    val canNavigateBack = navController.previousBackStackEntry != null && currentScreen != LunchTrayScreen.Start

    Scaffold(
        topBar = {
            LunchTrayAppBar(
                currentScreen = currentScreen,
                canNavigateBack = canNavigateBack,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        LunchTrayNavHost(
            navController = navController,
            viewModel = viewModel,
            uiState = uiState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        )
    }
}