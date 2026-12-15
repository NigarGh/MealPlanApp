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

/**
 * UI state for the meal list screen, stores the list of recipes
 */
sealed interface  MealListUiState{
    data class Success(
        val recipes: List<Recipe>) : MealListUiState

    data class Error(
        @StringRes val errorMessage: Int
    ): MealListUiState

    object Loading: MealListUiState}


/**
 * ViewModel containing the uistate stateflow and call the get meals function from the repository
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
