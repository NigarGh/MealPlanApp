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

UI/UX Design & The View Layer
Orientation Wireframes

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