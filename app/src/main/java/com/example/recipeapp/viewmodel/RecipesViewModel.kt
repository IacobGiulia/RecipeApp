package com.example.recipeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.model.Recipe
import com.example.recipeapp.model.RecipeDetailsResponse
import com.example.recipeapp.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipesViewModel @Inject constructor(
    private val repository: RecipeRepository
) : ViewModel() {

    private val _recipes = MutableStateFlow<List<Recipe>>(emptyList())
    val recipes: StateFlow<List<Recipe>> = _recipes

    private val _recipeDetails = MutableStateFlow<RecipeDetailsResponse?>(null)
    val recipeDetails: StateFlow<RecipeDetailsResponse?> = _recipeDetails

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    val favorites: StateFlow<List<Recipe>> = repository.getAllFavorites()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private var searchJob: Job? = null
    private var currentTag: String? = null

    fun loadRandomRecipes(tag: String?) {
        currentTag = tag
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                _recipes.value = repository.getRandomRecipes(tag)
            } catch (e: Exception) {
                _error.value = e.message ?: "An error occurred. Please check internet connection"
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun searchRecipes(query: String) {
        searchJob?.cancel()

        searchJob = viewModelScope.launch {
            delay(500)

            _isLoading.value = true
            _error.value = null

            try {
                _recipes.value = repository.searchRecipes(query)
            } catch (e: Exception) {
                _error.value = e.message ?: "An error occurred"
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadRecipeDetails(recipeId: Int) {
        viewModelScope.launch {
            try {
                _recipeDetails.value = repository.getRecipeDetails(recipeId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun toggleFavorite(recipe: Recipe) {
        viewModelScope.launch {
            try {
                repository.toggleFavorite(recipe)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun isFavorite(recipeId: Int): StateFlow<Boolean> {
        return repository.isFavorite(recipeId)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = false
            )
    }

    fun retry() {
        currentTag?.let { loadRandomRecipes(it) }
    }

    fun clearError() {
        _error.value = null
    }

    override fun onCleared() {
        super.onCleared()
        searchJob?.cancel()
    }
}