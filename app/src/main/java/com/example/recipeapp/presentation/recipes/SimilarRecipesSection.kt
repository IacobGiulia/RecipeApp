package com.example.recipeapp.presentation.recipes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recipeapp.model.SimilarRecipesResponse

@Composable
fun SimilarRecipesSection(
    recipes: List<SimilarRecipesResponse>,
    onRecipeClick: (Int) -> Unit
) {
    Column {
        Text(
            text = "Similar Recipes",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(8.dp)
        )

        LazyRow {
            items(recipes) { recipe ->
                SimilarRecipeCard(
                    recipe = recipe,
                    onClick = { onRecipeClick(recipe.id) }
                )
            }
        }
    }
}
