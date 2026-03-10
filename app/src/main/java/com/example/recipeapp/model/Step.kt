package com.example.recipeapp.model


data class Step(
    val number: Int = 0,
    val step: String? = null,
    val ingredients: List<Ingredient>? = null,
    val equipment: List<Equipment>? = null,
    val length: Length? = null
)
