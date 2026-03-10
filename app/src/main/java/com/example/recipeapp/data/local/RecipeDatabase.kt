package com.example.recipeapp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recipeapp.data.local.dao.RecipeDao
import com.example.recipeapp.data.local.dao.ShoppingListDao
import com.example.recipeapp.data.local.entity.CachedRecipeEntity
import com.example.recipeapp.data.local.entity.FavoriteRecipeEntity
import com.example.recipeapp.data.local.entity.ShoppingListEntity

@Database(
    entities = [
        FavoriteRecipeEntity::class,
        CachedRecipeEntity::class,
        ShoppingListEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class RecipeDatabase : RoomDatabase() {

    abstract fun recipeDao(): RecipeDao
    abstract fun shoppingListDao(): ShoppingListDao

}