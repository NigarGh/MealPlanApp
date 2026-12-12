package com.example.mealplanapp.model
import kotlinx.serialization.Serializable
@Serializable
data class RecipeDetailResponse(
    val meals: List<RecipeDetail>?
)
