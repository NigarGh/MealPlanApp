package com.example.mealplanapp.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.R
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.mealplanapp.ui.screens.MealListViewModel
import com.example.mealplanapp.ui.screens.MealListScreenRoute
import com.example.mealplanapp.ui.screens.MealListScreenRoute



enum class MealScreen(@StringRes val title:Int) {
    MealList(title = R.string.screen_list),
    MealDetail(title = R.string.screen_detail)
}

@Composable
fun MealApp(
    navController: NavHostController = rememberNavController(),
) {

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {

            NavHost(
                navController = navController,
                startDestination = MealScreen.MealList.name,
            ){
                composable(route = MealScreen.MealList.name){
                    MealListScreenRoute(onMealClick = {id -> navController.navigate(MealScreen.MealDetail.name)})
                }

                composable(route = MealScreen.MealDetail.name){
                    //TODO
                }
            }

        }
}