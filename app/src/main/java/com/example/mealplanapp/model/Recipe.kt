package com.example.mealplanapp.model

import kotlinx.serialization.Serializable

@Serializable
data class Recipe(
    val mealName: String,
    val mealImage: String,
    val mealId: Int
)
