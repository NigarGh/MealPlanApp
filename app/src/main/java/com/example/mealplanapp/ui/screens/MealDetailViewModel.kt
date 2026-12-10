package com.example.mealplanapp.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
        getRecipeDetail()
    }

    fun getRecipeDetail(){
        viewModelScope.launch{
            val recipe = mealRepository.getRecipeDetails(id)
        }
                


    }

}
