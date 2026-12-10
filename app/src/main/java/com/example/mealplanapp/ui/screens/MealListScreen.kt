package com.example.mealplanapp.ui.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.mealplanapp.R
import com.example.mealplanapp.model.Recipe
import com.example.mealplanapp.ui.MealsUiState
import com.example.mealplanapp.ui.theme.MealPlanAppTheme
import androidx.compose.runtime.getValue


@Composable
fun MealListScreenRoute(
    modifier: Modifier = Modifier,
    onMealClick: (String) -> Unit,
    viewModel: MealListViewModel = viewModel(factory = MealListViewModel.Factory),
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {

    val mealsUiState by viewModel.mealsUiState.collectAsState()

    when (mealsUiState) {
        is MealsUiState.Success ->
            MealListScreen(
                meals = mealsUiState.recipes,
                onMealClick = onMealClick,
                modifier = modifier
                    .padding(20.dp
                    ),
                contentPadding = contentPadding
            )

        is MealsUiState.Loading -> {
            LoadingScreen(modifier = modifier)
        }

        is MealsUiState.Error -> {
            ErrorScreen(modifier = modifier)
        }

    }


}

/**
 * The home screen displaying the loading message.
 */
@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Text("loading")

}

/**
 * The home screen displaying error message with re-attempt button.
 */
@Composable
fun ErrorScreen( modifier: Modifier = Modifier) {

        Text("Error")
}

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




@Preview(showBackground = true)
@Composable
fun MealListScreenPreview() {
    MealPlanAppTheme {
        val mockData = List(10) {
            Recipe(
                "Lorem Ipsum - $it",
                "$it",
                "0000000"

            )
        }
        //MealListScreen(mockData, onModifier.fillMaxSize())
    }
}
