package com.example.mealplanapp.data

import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.network.MealApiService

//Retrieve data from data source
interface MealRepository{
    suspend fun getMeals(): List<Recipe>
}

//Network retrieves data from source
class DefaultMealRepository(
    private val mealApiService: MealApiService
) : MealRepository{
    override suspend fun getMeals(): List<Recipe> {return mealApiService.getMeals().meals ?: emptyList()}

}