package com.example.recipeapp.data.local.dao

import androidx.room.*
import com.example.recipeapp.data.local.entity.CachedRecipeEntity
import com.example.recipeapp.data.local.entity.FavoriteRecipeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {


    @Query("SELECT * FROM favorite_recipes ORDER BY addedAt DESC")
    fun getAllFavorites(): Flow<List<FavoriteRecipeEntity>>

    @Query("SELECT * FROM favorite_recipes WHERE id = :recipeId")
    suspend fun getFavoriteById(recipeId: Int): FavoriteRecipeEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_recipes WHERE id = :recipeId)")
    fun isFavorite(recipeId: Int): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(recipe: FavoriteRecipeEntity)

    @Query("DELETE FROM favorite_recipes WHERE id = :recipeId")
    suspend fun deleteFavorite(recipeId: Int)

    @Query("DELETE FROM favorite_recipes")
    suspend fun deleteAllFavorites()


    @Query("SELECT * FROM cached_recipes WHERE tag = :tag ORDER BY cachedAt DESC")
    fun getCachedRecipesByTag(tag: String): Flow<List<CachedRecipeEntity>>

    @Query("SELECT * FROM cached_recipes ORDER BY cachedAt DESC")
    fun getAllCachedRecipes(): Flow<List<CachedRecipeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedRecipes(recipes: List<CachedRecipeEntity>)

    @Query("DELETE FROM cached_recipes WHERE cachedAt < :timestamp")
    suspend fun deleteOldCache(timestamp: Long)

    @Query("DELETE FROM cached_recipes")
    suspend fun clearAllCache()
}