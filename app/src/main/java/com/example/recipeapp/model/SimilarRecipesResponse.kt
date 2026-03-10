package com.example.recipeapp.model

data class SimilarRecipesResponse(
    val id: Int,
    val title: String?,
    val imageType: String?,
    val readyInMinutes: Int,
    val servings: Int,
    val sourceUrl: String?
)
