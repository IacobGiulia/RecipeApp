package com.example.recipeapp.data.local

import com.example.recipeapp.data.local.entity.CachedRecipeEntity
import com.example.recipeapp.data.local.entity.FavoriteRecipeEntity
import com.example.recipeapp.model.Recipe

fun Recipe.toFavoriteEntity(): FavoriteRecipeEntity {
    return FavoriteRecipeEntity(
        id = this.id,
        title = this.title ?: "",
        image = this.image,
        readyInMinutes = this.readyInMinutes,
        servings = this.servings,
        aggregateLikes = this.aggregateLikes
    )
}

fun FavoriteRecipeEntity.toRecipe(): Recipe {
    return Recipe(
        id = this.id,
        title = this.title,
        image = this.image,
        readyInMinutes = this.readyInMinutes,
        servings = this.servings,
        aggregateLikes = this.aggregateLikes
    )
}

fun Recipe.toCachedEntity(tag: String?): CachedRecipeEntity {
    return CachedRecipeEntity(
        id = this.id,
        title = this.title ?: "",
        image = this.image,
        readyInMinutes = this.readyInMinutes,
        servings = this.servings,
        aggregateLikes = this.aggregateLikes,
        tag = tag
    )
}

fun CachedRecipeEntity.toRecipe(): Recipe {
    return Recipe(
        id = this.id,
        title = this.title,
        image = this.image,
        readyInMinutes = this.readyInMinutes,
        servings = this.servings,
        aggregateLikes = this.aggregateLikes
    )
}