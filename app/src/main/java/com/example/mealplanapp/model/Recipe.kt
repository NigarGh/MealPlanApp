package com.example.mealplanapp.model

import kotlinx.serialization.Serializable

@Serializable
data class Recipe(
    val strMeal: String,
    val strMealThumb: String,
    val idMeal: String
)
