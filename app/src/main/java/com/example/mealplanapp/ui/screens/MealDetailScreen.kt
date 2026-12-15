package com.example.mealplanapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.mealplanapp.R
import com.example.mealplanapp.model.RecipeDetail

/**
 * Composable that displays the mealdetail screens and collects the uistate from the view model
 */
@Composable
fun MealDetailScreenRoute(
    modifier: Modifier = Modifier,
    id: String,
    onNavigateBack: () -> Unit,
    viewModel: MealDetailViewModel = viewModel(factory = MealDetailViewModel.Factory(id)),
    contentPadding: PaddingValues = PaddingValues(0.dp)
) {

    val mealsUiState by viewModel.uiState.collectAsState()

    when(val state =mealsUiState){
        is MealDetailUiState.Loading -> {
            LoadingScreen()
        }
        is MealDetailUiState.Success -> {
            MealDetailScreen(
                meal = state.meal,
                ingredients = state.ingredients,
                onBackClick = {onNavigateBack()},
                modifier = modifier
                    .padding(20.dp
                    ),
                contentPadding = contentPadding
            )
        }
        is MealDetailUiState.Error -> {
            ErrorDetailScreen(onBackClick = {onNavigateBack()},message= stringResource(state.errorMessage))
        }

    }


}

/**
 * Stateless Composable that display the recipe title, image, instructions and ingredients as well as a back button 
 */
@Composable
fun MealDetailScreen(
    meal: RecipeDetail?,
    ingredients: String,
    onBackClick: () -> Unit,
    modifier: Modifier,
    contentPadding: PaddingValues
){

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier
        .padding(vertical = 50.dp, horizontal = 10.dp)
        .verticalScroll(rememberScrollState())) {

        Button(
            onClick =  {onBackClick()},
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Back",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start
            )
        }


        Text(
            text = meal?.strMeal ?: "noTitle",
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )

        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(meal?.strMealThumb)
                .crossfade(true)
                .build(),
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
        )

        Text(
            text = stringResource(R.string.title_ingredient) ,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )

        Text(
                text = ingredients,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Start
        )

        Text(
            text = stringResource(R.string.title_instructions) ,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )

        Text(
            text = meal?.strInstructions ?: "No instructions",
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Start
        )


}


}

@Composable
fun ErrorDetailScreen( onBackClick: () -> Unit,message:String, modifier: Modifier = Modifier) {
    Button(
        onClick =  {onBackClick()},
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = "Back",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start
        )
    }
    Text(text=(message))
}
