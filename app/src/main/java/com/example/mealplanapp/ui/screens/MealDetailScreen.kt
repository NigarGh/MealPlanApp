package com.example.mealplanapp.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MealDetailScreenRoute(
    modifier: Modifier = Modifier,
    id: String,
    onNavigateBack: () -> Unit,
    viewModel: MealDetailViewModel = viewModel(factory = MealDetailViewModel.Factory(id)),
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {

    val mealsUiState by viewModel.uiState.collectAsState()


    MealDetailScreen(
        onBackClick = {onNavigateBack()},
        modifier = modifier
            .padding(20.dp
            ),
        contentPadding = contentPadding
    )

}

fun MealDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier,
    contentPadding: PaddingValues
){


}