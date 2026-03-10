package com.example.recipeapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipeapp.presentation.recipes.RecipeDetailsScreen
import com.example.recipeapp.presentation.recipes.RecipeListScreen
import com.example.recipeapp.presentation.shopping.ShoppingListScreen
import com.example.recipeapp.viewmodel.RecipeDetailsViewModel
import com.example.recipeapp.viewmodel.RecipesViewModel
import com.example.recipeapp.viewmodel.ShoppingListViewModel

@Composable
fun NavGraph(
    recipesViewModel: RecipesViewModel,
    shoppingListViewModel: ShoppingListViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "recipes"
    ) {

        composable("recipes") {
            LaunchedEffect(Unit) {
                recipesViewModel.loadRandomRecipes(null)
            }

            RecipeListScreen(
                viewModel = recipesViewModel,
                shoppingListViewModel = shoppingListViewModel,
                onRecipeClick = { recipeId ->
                    navController.navigate("details/$recipeId")
                },
                onShoppingListClick = {
                    navController.navigate("shopping_list")
                }
            )
        }

        composable(
            route = "details/{recipeId}",
            arguments = listOf(
                navArgument("recipeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val recipeId =
                backStackEntry.arguments?.getInt("recipeId") ?: return@composable

            val detailsViewModel: RecipeDetailsViewModel = hiltViewModel()

            RecipeDetailsScreen(
                recipeId = recipeId,
                viewModel = detailsViewModel,
                shoppingListViewModel = shoppingListViewModel,
                onRecipeClick = { similarId ->
                    navController.navigate("details/$similarId")
                },
                onBackClick = {
                    navController.popBackStack()
                },
                onShoppingListClick = {
                    navController.navigate("shopping_list")
                }
            )
        }

        composable("shopping_list") {
            ShoppingListScreen(
                viewModel = shoppingListViewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}