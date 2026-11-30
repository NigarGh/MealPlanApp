package com.example.mealplanapp.network

import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.model.RecipeResponse
import retrofit2.http.GET
import retrofit2.http.Path
import android.telecom.Call


interface MealApiService {
    @GET("filter.php?c=Seafood")
    suspend fun getMeals(): RecipeResponse

}

