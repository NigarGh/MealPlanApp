App Overview
Developer: Nigar Ghaffarzadeh 2404028
App Title: VeggieRecipie
Core Functionalities

Main screen displaying a scrollable list of recipe cards (Must 1, Should 1)
Recipe cards display a recipe title and image (Must 1)
Recipes are loaded from the MealDB API (Should 1, Should 4)
Clicking a recipe navigates to a detail screen (Must 1, Must 2)
Detail screen displays recipe title, image, ingredients, measurements and instructions (Should 3)
Back button returns the user to the recipe list (Should 3)
Error screens inform users of failures and provide navigation or retry options (Should 5)

Could Requirements (Not Implemented)
Users select a day when adding a recipe to a meal plan.
Offline meal plan screen displaying saved recipes (Could 1).
Daily meal plan reminder notification (Could 2).

UI/UX Design & The View Layer
**Orientation Wireframes**
Within submission Dropbox

**Compose UI Structure**
**MealDetailScreen File**
MealDetailScreen: Displays recipe image, title, ingredients and instructions.
ErrorDetailScreen: Displays an error message and return button.
MealDetailScreenRoute: Retrieves ViewModel state and displays loading, error or detail content.
**MealListScreen File**
MealListScreenRoute: Retrieves ViewModel state and displays loading, error or list content.
RecipeCard: Displays recipe image and title; navigates to detail screen when clicked.
ErrorScreen: Displays an error with a retry button.
LoadingScreen: Displays a loading message.
MealListScreen: Displays a list of recipe cards.
**MealApp File**
MealApp: Hosts navigation between list and detail screens.

**State Hoisting**
Stateless composables include MealDetailScreen, ErrorDetailScreen, RecipeCard, ErrorScreen, LoadingScreen and MealListScreen.
State is managed by MealDetailViewModel and MealListViewModel, passed to the screen routes and then to child composables. 
MealApp manages navigation state.

**Responsive Design**
Android Material components and typography ensure readability and consistent navigation. 
Components use flexible sizing rather than fixed dimensions, allowing layouts to adapt to different screen sizes and orientations. 
Text is stored in string resources to support translation and easy editing

MVVM Architecture and State Management
**The View Model**
MealDetailViewModel: Contains mealid and mealrepository and exposes the current meal's detail and ingredients to the UI using stateflow.
Will maintain its state by storing the current meal's detail and ingredients in the MealDetailUiState.
MealListViewModel: Contains the mealRepository and sends the list of meals to the ui to display using stateflow. Stores the list of recipes in the MealListUiState

**UDF**
User clicks on a recipe - user is taken to the detail screen where the id is passed in through the navigation route
id received by viewModel- ViewModel calls on mealRepository to create an api call to get the meal's details by the id
viewModel receives the meal detail - it changes the ingredients and measurements into a string -
updates the uistate with the newly formatted ingredients and meal - Sends it to View - View then collect this information from uiState and displays it

**Data Layer**
repository stores the functions to get the data from the APi (stored in RecipeDetailResponse and Recipe Response) and store it in 2 models - the Recipe and RecipeDetail. 
Only current meal detail information is stored in the app as a new call to api is made each time a recipe is clicked and the meal list is stored after they are received.
Recipe stores the meal name (strMeal), image(strMealThumb) and id(idMeal)
Recipe detail stores the meal id(idMeal), image(strMealThumb), title(strMeal), instructions(strInstructions), 20 ingredients(strIngredient1..20) and 20 measurements(strMeasure1..20)

**Schemas**
I send "@GET("filter.php?c=Seafood")" and @GET("lookup.php") with query i (the id) to the MealDB to get my list of meals and recipe details
I receive the information as an array with various fields i only store the ones I needed like the ones i mentioned above.

Navigation and Resilience
**Navigation**
User should be able to navigate between the meal list screen and the detail screen
Composables: MealListScreenRoute and MealDetailScreenRoute

**State and Argument Passing**
Used route string to send data between the compposables, when a meal is clicked the id is appended to
the end of the route to the detail composable. popBackStack used to navigate back to meal list screen when back button pressed.

**Error Handling**
Error can occur when api calls are made without internet, viewModel catch these exceptions and display an error screen
with a retry button.
Error can occur when user presses on a meal that has no meal detail, view model catches when meal
is empty and allows user to go back to the list.
