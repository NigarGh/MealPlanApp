package com.example.mealplanapp.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mealplanapp.MealApplication
import com.example.mealplanapp.data.MealRepository
import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.model.RecipeDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MealDetailUiState(
    val meal: RecipeDetail? = null
)

class MealDetailViewModel(
    private val id: String,
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MealDetailUiState())
    val uiState: StateFlow<MealDetailUiState> = _uiState.asStateFlow()



    init{
        println("MEAL ID: $id")
        viewModelScope.launch {

            _uiState.value = MealDetailUiState(
                meal = mealRepository.getRecipeDetails(id).firstOrNull()

            )


            println("MEAL VALUE: ${_uiState.value.meal?.idMeal}")
        }
    }



    companion object {
        fun Factory(id:String): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as MealApplication)
                val mealRepository = application.container.mealRepository
                MealDetailViewModel(id = id, mealRepository = mealRepository)
            }
        }
    }

}
