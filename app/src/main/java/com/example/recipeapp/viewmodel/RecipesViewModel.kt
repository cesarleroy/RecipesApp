package com.example.recipeapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.recipeapp.data.Recipe
import com.example.recipeapp.data.recipesSample
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipesViewModel : ViewModel() {

    private val _recipes = MutableStateFlow<List<Recipe>>(recipesSample)
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private val _selectedRecipe = MutableStateFlow<Recipe?>(null)
    val selectedRecipe: StateFlow<Recipe?> = _selectedRecipe.asStateFlow()

    fun selectRecipe(id: Int) {
        _selectedRecipe.value = _recipes.value.find { it.id == id }
    }

    fun clearSelection() {
        _selectedRecipe.value = null
    }
}