package com.example.mealplanapp.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mealplanapp.MealApplication
import com.example.mealplanapp.data.MealRepository
import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.model.RecipeResponse
import com.example.mealplanapp.ui.MealsUiState
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/**
 * UI state for the Home screen
 */

data class MealListUiState(
    val recipes: List<Recipe>
)
/**
 * ViewModel containing the app data and method to retriev
 * e the data
 */
class MealListViewModel(
    private val mealRepository: MealRepository
) : ViewModel() {

    var mealsUiState: MealsUiState by mutableStateOf(MealListUiState.Loading)

    init {
       getMeals()
    }

    fun getMeals() {
        viewModelScope.launch {
            mealsUiState = MealsUiState.Loading
            mealsUiState = try {
                MealsUiState.Success(mealRepository.getMeals())
            } catch (e: IOException) {
                MealsUiState.Error
            } catch (e: HttpException) {
                MealsUiState.Error
            }
        }
    }



    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as MealApplication)
                val mealRepository = application.container.mealRepository
                MealListViewModel(mealRepository = mealRepository)
            }
        }
    }
}
