package com.example.recipeapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_recipes")
data class CachedRecipeEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
    val image: String?,
    val readyInMinutes: Int,
    val servings: Int,
    val aggregateLikes: Int,
    val tag: String?,
    val cachedAt: Long = System.currentTimeMillis()
)