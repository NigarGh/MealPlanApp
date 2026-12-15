package com.example.mealplanapp.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mealplanapp.R
import com.example.mealplanapp.ui.screens.MealDetailScreenRoute
import com.example.mealplanapp.ui.screens.MealListScreenRoute


enum class MealScreen(@StringRes val title:Int) {
    MealList(title = R.string.screen_list),
    MealDetail(title = R.string.screen_detail)
}

/**
 * Composable that has the navhost, sends the id as a route to the detail screen to be handled by view model
 */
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
                    MealListScreenRoute(onMealClick = {id -> navController.navigate("${MealScreen.MealDetail.name}/$id")})
                }

                composable(route = MealScreen.MealDetail.name + "/{id}"){
                    backStackEntry ->

                        val id = backStackEntry.arguments?.getString("id")

                        MealDetailScreenRoute(
                            id = id!!,
                            onNavigateBack ={
                        navController.popBackStack(route = MealScreen.MealList.name, inclusive = false)
                    }
                    )
                }
            }

        }
}
