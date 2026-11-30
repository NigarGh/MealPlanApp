package com.example.mealplanapp

import android.app.Application
import com.example.mealplanapp.data.AppContainer
import com.example.mealplanapp.data.DefaultAppContainer

class MealApplication: Application(){
    lateinit var container: AppContainer

    //might need override here
    override fun onCreate(){
        super.onCreate()
        container = DefaultAppContainer()
    }
}
