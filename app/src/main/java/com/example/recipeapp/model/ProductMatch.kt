package com.example.recipeapp.model

data class ProductMatch(
    val id: Int,
    val title: String?,
    val description: String?,
    val price: String?,
    val imageUrl: String?,
    val averageRating: Double?,
    val ratingCount: Int?,
    val score: Double?,
    val link: String?
)
