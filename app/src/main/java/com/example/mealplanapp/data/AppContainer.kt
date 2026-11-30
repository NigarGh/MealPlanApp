package com.example.mealplanapp.data

import com.example.mealplanapp.network.MealApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory


interface AppContainer {
    val mealRepository: MealRepository
}


class DefaultAppContainer : AppContainer{
    private val BASE_URL = "https://www.themealdb.com/api/json/v1/1/"

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }
    private val retrofit: Retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(BASE_URL)
        .build()

    val retrofitService: MealApiService by lazy {
        retrofit.create(MealApiService::class.java)
}

    override val mealRepository: MealRepository by lazy {
        DefaultMealRepository(retrofitService)


    }
}




