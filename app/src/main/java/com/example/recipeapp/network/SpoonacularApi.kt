package com.example.recipeapp.network

import com.example.recipeapp.model.InstructionsResponse
import com.example.recipeapp.model.RecipeDetailsResponse
import com.example.recipeapp.model.RecipeResponse
import com.example.recipeapp.model.SimilarRecipesResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SpoonacularApi {

    @GET("recipes/random")
    suspend fun getRandomRecipes(
        @Query("apiKey") apiKey: String,
        @Query("number") number: Int = 10,
        @Query("tags") tags: String? = null
    ): RecipeResponse

    @GET("recipes/complexSearch")
    suspend fun searchRecipes(
        @Query("apiKey") apiKey: String,
        @Query("query") query: String,
        @Query("type") type: String? = null
    ): RecipeResponse

    @GET("recipes/{id}/information")
    suspend fun getRecipeDetails(
        @Path("id") id: Int,
        @Query("apiKey") apiKey: String
    ): RecipeDetailsResponse

    @GET("recipes/{id}/similar")
    suspend fun getSimilarRecipes(
        @Path("id") id: Int,
        @Query("number") number: Int = 10,
        @Query("apiKey") apiKey: String
    ): List<SimilarRecipesResponse>

    @GET("recipes/{id}/analyzedInstructions")
    suspend fun getInstructions(
        @Path("id") id: Int,
        @Query("apiKey") apiKey: String
    ): List<InstructionsResponse>

}