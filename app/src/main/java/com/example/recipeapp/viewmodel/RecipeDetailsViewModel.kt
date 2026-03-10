package com.example.recipeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.model.InstructionsResponse
import com.example.recipeapp.model.RecipeDetailsResponse
import com.example.recipeapp.model.SimilarRecipesResponse
import com.example.recipeapp.repository.RecipeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipeDetailsViewModel @Inject constructor(
    private val repository: RecipeRepository
) : ViewModel() {

    private val _recipeDetails =
        MutableStateFlow<RecipeDetailsResponse?>(null)
    val recipeDetails: StateFlow<RecipeDetailsResponse?> = _recipeDetails

    private val _similarRecipes =
        MutableStateFlow<List<SimilarRecipesResponse>>(emptyList())
    val similarRecipes: StateFlow<List<SimilarRecipesResponse>> =
        _similarRecipes

    private val _instructions =
        MutableStateFlow<List<InstructionsResponse>>(emptyList())
    val instructions: StateFlow<List<InstructionsResponse>> = _instructions

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private var currentRecipeId: Int? = null

    fun loadRecipeDetails(recipeId: Int) {
        currentRecipeId = recipeId
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val detailsDeferred = async { repository.getRecipeDetails(recipeId) }
                val similarDeferred = async { repository.getSimilarRecipes(recipeId) }
                val instructionsDeferred = async { repository.getInstructions(recipeId) }

                _recipeDetails.value = detailsDeferred.await()
                _similarRecipes.value = similarDeferred.await()
                _instructions.value = instructionsDeferred.await()

            } catch (e: Exception) {
                _error.value = e.message ?: "An error occurred. Check internet connection"
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadSimilarRecipes(recipeId: Int) {
        viewModelScope.launch {
            try {
                _similarRecipes.value =
                    repository.getSimilarRecipes(recipeId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadInstructions(recipeId: Int) {
        viewModelScope.launch {
            try {
                _instructions.value =
                    repository.getInstructions(recipeId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun retry() {
        currentRecipeId?.let { loadRecipeDetails(it) }
    }

    fun clearError() {
        _error.value = null
    }
}