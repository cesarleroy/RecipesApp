package com.example.recipeapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recipeapp.viewmodel.RecipesViewModel
import com.example.recipeapp.ui.home.RecipesListScreen
import com.example.recipeapp.ui.detail.RecipeDetailScreen

sealed class Paths(val path: String) {
    object Home : Paths("home")
    object Detail : Paths("detail/{recipeId}") {
        fun createPath(recipeId: Int) = "detail/$recipeId"
    }
}

@Composable
fun RecipesNavHost() {
    val navController = rememberNavController()
    val viewModel: RecipesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Paths.Home.path
    ) {
        composable(Paths.Home.path) {
            val recipes by viewModel.recipes.collectAsState()
            RecipesListScreen(
                recipes= recipes,
                onRecipeClick = { recipeId ->
                    viewModel.selectRecipe(recipeId)
                    navController.navigate(Paths.Detail.createPath(recipeId))
                }
            )
        }

        composable(
            route = Paths.Detail.path,
            arguments = listOf(
                navArgument("recipeId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: return@composable
            viewModel.selectRecipe(recipeId)
            val recipe by viewModel.selectedRecipe.collectAsState()

            recipe?.let {
                RecipeDetailScreen (
                    recipe = it,
                    onBack = {
                        viewModel.clearSelection()
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
