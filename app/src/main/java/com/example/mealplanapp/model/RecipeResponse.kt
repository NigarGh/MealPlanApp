package com.example.mealplanapp.model

import kotlinx.serialization.Serializable

@Serializable
data class RecipeResponse(
    val meals: List<Recipe>?
)
