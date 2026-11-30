package com.example.mealplanapp.ui

import com.example.mealplanapp.model.RecipeResponse

import com.example.mealplanapp.model.Recipe

sealed interface MealsUiState {

    data class Success(val recipes: List<Recipe>) : MealsUiState

    object Error : MealsUiState

    object Loading : MealsUiState
}