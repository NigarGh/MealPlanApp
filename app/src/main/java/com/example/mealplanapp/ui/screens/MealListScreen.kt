package com.example.mealplanapp.ui.screens


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.mealplanapp.model.Recipe
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview

/**
 * Meal list screen route which receives the uistate from the view model and displays the meallist screen
 */
@Composable
fun MealListScreenRoute(
    modifier: Modifier = Modifier,
    onMealClick: (String) -> Unit,
    viewModel: MealListViewModel = viewModel(factory = MealListViewModel.Factory),
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {

    val mealsUiState by viewModel.uiState.collectAsState()

    when(val state =mealsUiState){
        is MealListUiState.Loading -> {
            LoadingScreen()
        }
        is MealListUiState.Success -> {
            MealListScreen(
                meals = state.recipes,
                onMealClick = onMealClick,
                modifier = modifier
                    .padding(20.dp
                    ),
                contentPadding = contentPadding
            )
        }
        is MealListUiState.Error -> {
            ErrorScreen(onRetryClick = {viewModel.getMeals()},message= stringResource(state.errorMessage))
        }
    }



}

/**
 * Stateless composable that display a loading message
 */
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Text("Loading...")
    
}

/**
 * Stateless composable that display a error message and a retry button
 */
@Composable
fun ErrorScreen( onRetryClick: () -> Unit,message:String, modifier: Modifier = Modifier) {
    Text(text=(message))
    Button(
        onClick =  {onRetryClick()},
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = "Retry",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )
    }

}
/**
 * Stateless composable that displays a recipe card that displays the image and title of the recipe 
 * Clickable: sends the id of the meal to the navigation host to send to detail screen
 */
@Composable
fun RecipeCard(
    meal: Recipe,
    onMealClick: () -> Unit,
    modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.clickable{onMealClick()},
        shape = RoundedCornerShape(8.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = meal.strMeal,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start
            )
            AsyncImage(
                modifier = Modifier.fillMaxWidth(),
                model = ImageRequest.Builder(context = LocalContext.current)
                    .data(meal.strMealThumb)
                    .crossfade(true)
                    .build(),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
            )

        }
    }
}

/**
 * Stateless Composable that display a lazy column of recipe cards and calls the recipe card
 */
@Composable
private fun MealListScreen(
    meals: List<Recipe>,
    onMealClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = contentPadding,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        items(
            items = meals,
            key = { meal ->
                meal.strMeal
            }
        ) { meal ->
            RecipeCard(meal = meal, onMealClick = {onMealClick(meal.idMeal)}, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Preview
@Composable
fun LoadingScreenPreview(modifier: Modifier = Modifier) {
    Text("loading")
    
}
