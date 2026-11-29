package com.example.lunchtray.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.lunchtray.LunchTrayScreen
import com.example.lunchtray.R
import com.example.lunchtray.datasource.DataSource
import com.example.lunchtray.model.OrderUiState


@Composable
fun LunchTrayNavHost(
    navController: NavHostController,
    viewModel: OrderViewModel,
    uiState: OrderUiState,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = LunchTrayScreen.Start.route,
        modifier = modifier
    ) {
        composable(LunchTrayScreen.Start.route) {
            StartOrderScreen(
                onStartOrderButtonClicked = {
                    navController.navigate(LunchTrayScreen.Entree.route)
                },
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_medium))
                    .verticalScroll(rememberScrollState())
            )
        }

        composable(LunchTrayScreen.Entree.route) {
            EntreeMenuScreen(
                options = DataSource.entreeMenuItems,
                selectedItem = uiState.entree,
                onCancelButtonClicked = {
                    viewModel.resetOrder()
                    navController.navigate(LunchTrayScreen.Start.route) {
                        popUpTo(LunchTrayScreen.Start.route) { inclusive = true }
                    }
                },
                onNextButtonClicked = { navController.navigate(LunchTrayScreen.SideDish.route) },
                onSelectionChanged = { viewModel.updateEntree(it) },
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_medium))
                    .verticalScroll(rememberScrollState())
            )
        }

        composable(LunchTrayScreen.SideDish.route) {
            SideDishMenuScreen(
                options = DataSource.sideDishMenuItems,
                selectedItem = uiState.sideDish,
                onBackButtonClicked = { navController.navigateUp() },
                onCancelButtonClicked = {
                    viewModel.resetOrder()
                    navController.navigate(LunchTrayScreen.Start.route) {
                        popUpTo(LunchTrayScreen.Start.route) { inclusive = true }
                    }
                },
                onNextButtonClicked = {
                    navController.navigate(LunchTrayScreen.Accompaniment.route)
                },
                onSelectionChanged = { viewModel.updateSideDish(it) },
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_medium))
                    .verticalScroll(rememberScrollState())
            )
        }

        composable(LunchTrayScreen.Accompaniment.route) {
            AccompanimentMenuScreen(
                options = DataSource.accompanimentMenuItems,
                selectedItem = uiState.accompaniment,
                onBackButtonClicked = { navController.navigateUp() },
                onCancelButtonClicked = {
                    viewModel.resetOrder()
                    navController.navigate(LunchTrayScreen.Start.route) {
                        popUpTo(LunchTrayScreen.Start.route) { inclusive = true }
                    }
                },
                onNextButtonClicked = {
                    navController.navigate(LunchTrayScreen.Checkout.route)
                },
                onSelectionChanged = { viewModel.updateAccompaniment(it) },
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_medium))
                    .verticalScroll(rememberScrollState())
            )
        }

        composable(LunchTrayScreen.Checkout.route) {
            CheckoutScreen(
                orderUiState = uiState,
                onBackButtonClicked = { navController.navigateUp() },
                onSubmitButtonClicked = {
                    viewModel.resetOrder()
                    navController.navigate(LunchTrayScreen.Start.route) {
                        popUpTo(LunchTrayScreen.Start.route) { inclusive = true }
                    }
                },
                onCancelButtonClicked = {
                    viewModel.resetOrder()
                    navController.navigate(LunchTrayScreen.Start.route) {
                        popUpTo(LunchTrayScreen.Start.route) { inclusive = true }
                    }
                },
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.padding_medium))
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}