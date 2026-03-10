package com.example.recipeapp.presentation.recipes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.recipeapp.viewmodel.RecipeDetailsViewModel
import com.example.recipeapp.viewmodel.ShoppingListViewModel

@Composable
fun RecipeDetailsScreen(
    recipeId: Int,
    viewModel: RecipeDetailsViewModel,
    shoppingListViewModel: ShoppingListViewModel,
    onRecipeClick: (Int) -> Unit,
    onBackClick: () -> Unit,
    onShoppingListClick: () -> Unit
) {
    val recipe by viewModel.recipeDetails.collectAsState()
    val similarRecipes by viewModel.similarRecipes.collectAsState()
    val instructions by viewModel.instructions.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    var showSuccessSnackbar by remember { mutableStateOf(false) }

    LaunchedEffect(recipeId) {
        viewModel.loadRecipeDetails(recipeId)
    }

    Scaffold(
        topBar = {
            RecipeDetailsTopBar(
                title = recipe?.title ?: "Recipe Details",
                onBackClick = onBackClick,
                onShoppingListClick = onShoppingListClick
            )
        },
        snackbarHost = {
            if (showSuccessSnackbar) {
                Snackbar(
                    modifier = Modifier.padding(16.dp),
                    containerColor = Color(0xFF4CAF50)
                ) {
                    Text("✓ Ingredients added to shopping list!", color = Color.White)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                error != null -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = error ?: "Unknown error",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.error
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = { viewModel.retry() }) {
                                Text("Retry")
                            }
                        }
                    }
                }

                recipe != null -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        item {
                            AsyncImage(
                                model = recipe!!.image,
                                contentDescription = recipe!!.title,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(250.dp),
                                contentScale = ContentScale.Crop
                            )
                        }

                        item {
                            Spacer(Modifier.height(16.dp))
                            Text(
                                text = recipe!!.summary?.replace(Regex("<.*?>"), "").orEmpty(),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        // Add to shopping list button
                        if (!recipe!!.extendedIngredients.isNullOrEmpty()) {
                            item {
                                Spacer(Modifier.height(16.dp))
                                Button(
                                    onClick = {
                                        recipe!!.extendedIngredients?.let { ingredients ->
                                            shoppingListViewModel.addRecipeIngredients(
                                                ingredients = ingredients,
                                                recipeId = recipe!!.id,
                                                recipeTitle = recipe!!.title ?: "Unknown Recipe"
                                            )
                                            showSuccessSnackbar = true
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(56.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFFFF9800)
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ShoppingCart,
                                        contentDescription = null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Add All Ingredients to Shopping List",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        if (!instructions.isNullOrEmpty()) {
                            item {
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = "Instructions",
                                    style = MaterialTheme.typography.titleLarge
                                )
                            }

                            instructions.forEach { section ->
                                item { InstructionsSection(section) }
                            }
                        }

                        if (!similarRecipes.isNullOrEmpty()) {
                            item {
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = "Similar Recipes",
                                    style = MaterialTheme.typography.titleLarge
                                )
                            }

                            item {
                                SimilarRecipesSection(
                                    recipes = similarRecipes,
                                    onRecipeClick = onRecipeClick
                                )
                            }
                        }

                        if (!recipe!!.extendedIngredients.isNullOrEmpty()) {
                            item {
                                Spacer(Modifier.height(16.dp))
                                Text(
                                    text = "Ingredients",
                                    style = MaterialTheme.typography.titleLarge
                                )
                            }

                            items(recipe!!.extendedIngredients!!) { ingredient ->
                                ingredient?.let { IngredientCard(it) }
                            }
                        }

                        item {
                            Spacer(Modifier.height(16.dp))
                        }
                    }

                    // Hide snackbar after 3 seconds
                    LaunchedEffect(showSuccessSnackbar) {
                        if (showSuccessSnackbar) {
                            kotlinx.coroutines.delay(3000)
                            showSuccessSnackbar = false
                        }
                    }
                }
            }
        }
    }
}