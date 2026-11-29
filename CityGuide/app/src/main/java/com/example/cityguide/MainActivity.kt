package com.example.cityguide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.cityguide.navigation.CityGuideNavHost
import com.example.cityguide.ui.CityGuideViewModel
import com.example.cityguide.ui.theme.CityGuideTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CityGuideTheme {
                val navController = rememberNavController()
                val viewModel: CityGuideViewModel = viewModel()

                // ПРАВИЛЬНЫЙ ВЫЗОВ (без currentWindowAdaptiveInfo)
                val windowSizeClass = calculateWindowSizeClass(this)

                CityGuideNavHost(
                    navController = navController,
                    viewModel = viewModel,
                    windowSizeClass = windowSizeClass
                )
            }
        }
    }
}