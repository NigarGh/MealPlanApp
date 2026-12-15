App Overview
Developer: Nigar Ghaffarzadeh 2404028
App Title: Recipe Plan
Core Functionalities:
-	A main screen that has a list of recipe cards the user can scroll through (Must 1, Should 1)
     o	The recipe cards can be clicked to get its instructions and measurements (Must 1 and 2)
     o	The Recipe card display the recipe title and photo (Must 1)
     o	The List is populated with information loaded from the public API MealDB (Should 1 and 4)
-	When the Recipe cards are clicked, you are taken to a separate page that includes more detail about that recipe, once on that page you can press a back button to return to the list of recipes (Should 3)
     o	The detail Page has the recipe title, image, ingredients, measurements and instructions (Should 3)
- The Program handles error by showing the user an error screen and when necessary prompting them to go back
     to a previous page. (Should 5)

Could Requirements - not implemented
- When user presses on add button it prompts them to choose which day they want to add it to their meal plan
- User can navigate to meal plan screen to view a list of planned recipes offline (Could 1) though viewing details would require connection
- User will receive notification daily to remind them of the meal they have planned. (Could 2)


UI/UX Design & The View Layer
Orientation Wireframes
//TODO
**Compose Ui Structure**
_MealDetailScreen File_
MealDetailScreen
Displays recipe information like its image, title, instructions and ingredients. Also has a back button to take you back to the list screen

ErrorDetailScreen
Displays an error message and a button that goes back to the list screen

MealDetailScreenRoute
Receives data from navigation host and instantiates the uiState from the viewmodel
it calls the MealDetailScreen composable as well as the error or loading screens when needed

_MealListScreenFile_
MealListScreenRoute
Receives data from navigation host and instantiates the uiState from the viewmodel
it calls the MealListScreen composable as well as the error or loading screen composables when needed

RecipeCard
Creates a card that displays the recipe image and title and when clicked take you to the detail screen of the clicked meal

ErrorScreen
Displays an error message and a button that retries the page

Loading Screen
Displays a loading message and a loading circle

MealListScreen
Displays list of recipe cards which have and image, title and are clickable

_MealAppFile_
Meal App
Hosts the navigation - set route to id of clicked meal to detail screen and create route back to list screen for the detail screen

**State Hoisting**
Stateless Composables
MealDetailScreen, ErrorDetailScreen, RecipeCard, ErrorScreen, LoadingScreen, MealListScreen

State Hoisted from MealDetailViewModel and MealListViewModel (which they get from the repository) to their respective Screen routes where its then passed down to the relevant screens
MealApp keeps state of navigation

**Responsive Design**
I used Android's built-in typography and components to make sure everything is easy to read and navigate. All buttons respond to the user when pressed 
and layout is clean. 
My layout adapts dynamically when screen orientation is fixed as I don't have set sizes on my components, they adjust to fill the screen.
I also made sure to store my text in the string res to allow it to be easily translated and changed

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

