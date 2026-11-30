package com.example.mealplanapp.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mealplanapp.ui.screens.MealListViewModel
import com.example.mealplanapp.ui.screens.HomeScreen

@Composable
fun MealApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val mealsViewModel: MealListViewModel =
                viewModel(factory = MealListViewModel.Factory)
            HomeScreen(
                mealsUiState = mealsViewModel.mealsUiState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = it
            )
        }
    }

}