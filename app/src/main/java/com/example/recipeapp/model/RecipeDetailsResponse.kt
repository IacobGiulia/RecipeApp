package com.example.recipeapp.model

data class RecipeDetailsResponse(

    val id: Int,
    val title: String?,
    val image: String?,
    val imageType: String?,

    val servings: Int,
    val readyInMinutes: Int,
    val cookingMinutes: Int?,
    val preparationMinutes: Int?,

    val license: String?,
    val sourceName: String?,
    val sourceUrl: String?,
    val spoonacularSourceUrl: String?,

    val healthScore: Double,
    val spoonacularScore: Double,
    val pricePerServing: Double,

    val cheap: Boolean,
    val creditsText: String?,

    val dairyFree: Boolean,
    val glutenFree: Boolean,
    val ketogenic: Boolean,
    val lowFodmap: Boolean,
    val sustainable: Boolean,
    val vegan: Boolean,
    val vegetarian: Boolean,
    val veryHealthy: Boolean,
    val veryPopular: Boolean,
    val whole30: Boolean,

    val weightWatcherSmartPoints: Int,

    val instructions: String?,
    val summary: String?,

    val cuisines: List<String>?,
    val diets: List<String>?,
    val dishTypes: List<String>?,
    val occasions: List<String>?,

    val extendedIngredients: List<ExtendedIngredient>?,

    val winePairing: WinePairing?
)
