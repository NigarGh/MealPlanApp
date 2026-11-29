package com.example.mealplanapp.network

import com.example.mealplanapp.model.Recipe
import retrofit2.http.GET
import retrofit2.http.Path


interface MealApiService {
    @GET("filter.php?c={category}")
    suspend fun getMeals(
        @Path("category") category: String):
            List<Recipe>
}

