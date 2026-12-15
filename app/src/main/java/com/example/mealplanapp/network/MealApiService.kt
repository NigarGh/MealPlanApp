package com.example.mealplanapp.network

import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.model.RecipeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import android.telecom.Call
import retrofit2.http.Query
import com.example.mealplanapp.model.RecipeDetailResponse

/**
 * Calls on api to get meals and recipe details via an id
 */
interface MealApiService {
    @GET("filter.php?c=Vegetarian")
    suspend fun getMeals(): RecipeResponse

    @GET("lookup.php")
    suspend fun getRecipeDetails(@Query("i") mealId: String): RecipeDetailResponse

}

