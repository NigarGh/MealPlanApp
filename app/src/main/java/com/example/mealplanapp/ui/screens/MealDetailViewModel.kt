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
import com.example.mealplanapp.model.RecipeDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException


/**
 * Meal detail uiState that stores the current meal and the list of ingredients and measurements as a string
 */
sealed interface MealDetailUiState{
    data class Success(
        val meal: RecipeDetail? = null,
        val ingredients: String = "") :MealDetailUiState
    data class Error(
        @StringRes val errorMessage: Int
    ): MealDetailUiState
    object Loading: MealDetailUiState}


/**
 * View Model that calls the getRecipeDetails from the repository and sets up the ui state as a stateflow Parameters(id of clicked meal)
 */
class MealDetailViewModel(
    private val id: String,
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<MealDetailUiState>(MealDetailUiState.Loading)
    val uiState: StateFlow<MealDetailUiState> = _uiState.asStateFlow()

    init{
        getRecipeDetails(id)

    }

    
/**
 * Function that collects the meal data from repository based on the id passed in
 */

    fun getRecipeDetails(id: String){
        viewModelScope.launch {

            try{
                val meal = mealRepository.getRecipeDetails(id).firstOrNull()
                if (meal  != null) {
                    _uiState.value = MealDetailUiState.Success(
                        meal = meal,
                        ingredients = getRecipeMeasurement(meal)
                    )
                }else{
                    _uiState.value = MealDetailUiState.Error(R.string.error_noMeal)
                }
            } catch(e: IOException){
                _uiState.value = MealDetailUiState.Error(R.string.error_connection)
            }catch(e: HttpException){
                _uiState.value = MealDetailUiState.Error(R.string.error_server)
            }catch(e: Exception) {
                _uiState.value = MealDetailUiState.Error(R.string.error)
            }

        }
    }

    /**
 * Takes the list of measurements and ingredients as a string to more easily display it
 */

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
