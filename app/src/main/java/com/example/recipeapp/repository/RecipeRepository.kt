package com.example.recipeapp.repository

import com.example.recipeapp.data.local.RecipeDatabase
import com.example.recipeapp.data.local.toCachedEntity
import com.example.recipeapp.data.local.toFavoriteEntity
import com.example.recipeapp.data.local.toRecipe
import com.example.recipeapp.model.InstructionsResponse
import com.example.recipeapp.model.Recipe
import com.example.recipeapp.model.RecipeDetailsResponse
import com.example.recipeapp.model.SimilarRecipesResponse
import com.example.recipeapp.network.SpoonacularApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RecipeRepository @Inject constructor(
    private val api: SpoonacularApi,
    private val apiKey: String,
    private val database: RecipeDatabase
) {
    private val recipeDao = database.recipeDao()
    private val CACHE_EXPIRATION_TIME = 60 * 60 * 1000L

    suspend fun getRandomRecipes(tag: String?): List<Recipe> = withContext(Dispatchers.IO) {
        try {
            val response = api.getRandomRecipes(
                apiKey = apiKey,
                tags = tag,
                number = 20
            )

            val cachedRecipes = response.recipes.map { it.toCachedEntity(tag) }
            recipeDao.insertCachedRecipes(cachedRecipes)

            CoroutineScope(Dispatchers.IO).launch {
                val expirationTimestamp = System.currentTimeMillis() - CACHE_EXPIRATION_TIME
                recipeDao.deleteOldCache(expirationTimestamp)
            }
            response.recipes
        } catch (e: Exception) {
            // Fallback la cache dacă network fail
            val cachedRecipes = if (tag != null) {
                recipeDao.getCachedRecipesByTag(tag).first()
            } else {
                recipeDao.getAllCachedRecipes().first()
            }

            if (cachedRecipes.isEmpty()) {
                throw e
            }

            cachedRecipes.map { it.toRecipe() }
        }
    }

    suspend fun searchRecipes(query: String): List<Recipe> = withContext(Dispatchers.IO) {
        api.searchRecipes(
            apiKey = apiKey,
            query = query,
            type = null
        ).recipes ?: emptyList()
    }

    suspend fun getRecipeDetails(id: Int): RecipeDetailsResponse = withContext(Dispatchers.IO) {
        api.getRecipeDetails(
            id = id,
            apiKey = apiKey
        )
    }

    suspend fun getSimilarRecipes(recipeId: Int): List<SimilarRecipesResponse> = withContext(Dispatchers.IO) {
        api.getSimilarRecipes(
            id = recipeId,
            apiKey = apiKey
        )
    }

    suspend fun getInstructions(recipeId: Int): List<InstructionsResponse> = withContext(Dispatchers.IO) {
        api.getInstructions(
            id = recipeId,
            apiKey = apiKey
        )
    }

    fun getAllFavorites(): Flow<List<Recipe>> {
        return recipeDao.getAllFavorites().map { favorites ->
            favorites.map { it.toRecipe() }
        }
    }

    fun isFavorite(recipeId: Int): Flow<Boolean> {
        return recipeDao.isFavorite(recipeId)
    }

    suspend fun addToFavorites(recipe: Recipe) = withContext(Dispatchers.IO) {
        recipeDao.insertFavorite(recipe.toFavoriteEntity())
    }

    suspend fun removeFromFavorites(recipeId: Int) = withContext(Dispatchers.IO) {
        recipeDao.deleteFavorite(recipeId)
    }

    suspend fun toggleFavorite(recipe: Recipe): Boolean = withContext(Dispatchers.IO) {
        val isFav = recipeDao.getFavoriteById(recipe.id ?: 0) != null
        if (isFav) {
            removeFromFavorites(recipe.id ?: 0)
        } else {
            addToFavorites(recipe)
        }
        !isFav
    }

    suspend fun clearCache() = withContext(Dispatchers.IO) {
        recipeDao.clearAllCache()
    }
}