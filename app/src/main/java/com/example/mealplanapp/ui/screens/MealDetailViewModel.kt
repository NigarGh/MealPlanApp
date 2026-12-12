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
    val meal: RecipeDetail? = null,
    val ingredients: String = ""
)

class MealDetailViewModel(
    private val id: String,
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MealDetailUiState())
    val uiState: StateFlow<MealDetailUiState> = _uiState.asStateFlow()



    init{

        viewModelScope.launch {

            val meal = mealRepository.getRecipeDetails(id).firstOrNull()

            _uiState.value = MealDetailUiState(
                meal = meal,
                ingredients = getRecipeMeasurement(meal)

            )

        }
    }

    fun getRecipeMeasurement(meal: RecipeDetail?): String{

        val ingredients = mutableListOf<String>()

        val ingredientList = mutableMapOf(
            meal?.strIngredient1 to meal?.strMeasure1,
            meal?.strIngredient2 to meal?.strMeasure2,
            meal?.strIngredient3 to meal?.strMeasure3,
            meal?.strIngredient4 to meal?.strMeasure4,
            meal?.strIngredient5 to meal?.strMeasure5,
            meal?.strIngredient6 to meal?.strMeasure6,
            meal?.strIngredient7 to meal?.strMeasure7,
            meal?.strIngredient8 to meal?.strMeasure8,
            meal?.strIngredient9 to meal?.strMeasure9,
            meal?.strIngredient10 to meal?.strMeasure10,
            meal?.strIngredient11 to meal?.strMeasure11,
            meal?.strIngredient12 to meal?.strMeasure12,
            meal?.strIngredient13 to meal?.strMeasure13,
            meal?.strIngredient14 to meal?.strMeasure14,
            meal?.strIngredient15 to meal?.strMeasure15,
            meal?.strIngredient16 to meal?.strMeasure16,
            meal?.strIngredient17 to meal?.strMeasure17,
            meal?.strIngredient18 to meal?.strMeasure18,
            meal?.strIngredient19 to meal?.strMeasure19,
            meal?.strIngredient20 to meal?.strMeasure20
        )

        for(item in ingredientList){
            if (!item.key.isNullOrEmpty()) {
                ingredients.add("${item.key} - ${item.value}")
            }
        }
        return ingredients.joinToString ("\n")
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
