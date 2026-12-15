package com.example.mealplanapp.ui.screens

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mealplanapp.MealApplication
import com.example.mealplanapp.R
import com.example.mealplanapp.data.MealRepository
import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.model.RecipeDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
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
sealed interface  MealListUiState{
    data class Success(
        val recipes: List<Recipe>) : MealListUiState

    data class Error(
        @StringRes val errorMessage: Int
    ): MealListUiState

    object Loading: MealListUiState}


/**
 * ViewModel containing the app data and method to retriev
 * e the data
 */
class MealListViewModel(
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MealListUiState>(MealListUiState.Loading)
    val uiState: StateFlow<MealListUiState> = _uiState.asStateFlow()


    init {
       getMeals()
    }

    fun getMeals() {
        viewModelScope.launch {
            _uiState.value = MealListUiState.Loading
            try{
                _uiState.value = MealListUiState.Success(recipes = mealRepository.getMeals() )
            }catch(e: IOException){
                _uiState.value = MealListUiState.Error(R.string.error_connection)
            }catch(e: HttpException){
                _uiState.value = MealListUiState.Error(R.string.error_server)
            }catch (e: Exception) {
                _uiState.value =
                    MealListUiState.Error(R.string.error)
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
