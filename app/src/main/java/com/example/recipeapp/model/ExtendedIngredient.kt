package com.example.recipeapp.model


data class ExtendedIngredient(
    val id: Int = 0,
    val aisle: String? = null,
    val image: String? = null,
    val consistency: String? = null,
    val name: String? = null,
    val nameClean: String? = null,
    val original: String? = null,
    val originalName: String? = null,
    val amount: Double = 0.0,
    val unit: String? = null,
    val meta: List<String>? = null,
    val measures: Measures? = null
)

