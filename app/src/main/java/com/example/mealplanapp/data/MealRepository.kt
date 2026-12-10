package com.example.mealplanapp.data

import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.model.RecipeDetail
import com.example.mealplanapp.network.MealApiService

//Retrieve data from data source
interface MealRepository{
    suspend fun getMeals(): List<Recipe>
    suspend fun getRecipeDetails(id:String): List<RecipeDetail>
}

//Network retrieves data from source
class DefaultMealRepository(
    private val mealApiService: MealApiService
) : MealRepository{
    override suspend fun getMeals(): List<Recipe> {return mealApiService.getMeals().meals ?: emptyList()}

    override suspend fun getRecipeDetails(id:String): List<RecipeDetail>{return mealApiService.getRecipeDetails(id).meals ?: emptyList()}
}