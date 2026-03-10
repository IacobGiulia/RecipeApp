package com.example.recipeapp.presentation.recipes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.unit.dp
import com.example.recipeapp.R
import com.example.recipeapp.viewmodel.RecipesViewModel
import com.example.recipeapp.viewmodel.ShoppingListViewModel

@Composable
fun RecipeListScreen(
    viewModel: RecipesViewModel,
    shoppingListViewModel: ShoppingListViewModel,
    onRecipeClick: (Int) -> Unit,
    onShoppingListClick: () -> Unit
) {
    val recipes by viewModel.recipes.collectAsState()
    val favorites by viewModel.favorites.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val shoppingListCount by shoppingListViewModel.uncheckedCount.collectAsState()

    val tags = stringArrayResource(id = R.array.tags).toList()
    var selectedTag by remember { mutableStateOf(tags.firstOrNull() ?: "All") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }

    val filteredRecipes = if (searchQuery.isBlank()) {
        recipes
    } else {
        recipes.filter {
            it.title?.contains(searchQuery, ignoreCase = true) == true
        }
    }

    val favoriteIds = favorites.mapNotNull { it.id }.toSet()

    Column(modifier = Modifier.fillMaxSize()) {
        RecipesTopBar(
            tags = tags,
            selectedTag = selectedTag,
            onTagSelected = { tag ->
                selectedTag = tag
                searchQuery = ""
                selectedTab = 0
                viewModel.loadRandomRecipes(tag)
            },
            onShoppingListClick = onShoppingListClick,
            shoppingListCount = shoppingListCount
        )

        TabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("All recipes") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Favorites (${favorites.size})") }
            )
        }

        if (selectedTab == 0) {
            RecipeSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onSearch = { }
            )
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when {
                selectedTab == 1 -> {
                    if (favorites.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .align(Alignment.Center)
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "There are no favorite recipes",
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "Press ❤️ to save a recipe",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(8.dp)
                        ) {
                            items(
                                items = favorites,
                                key = { it.id ?: 0 }
                            ) { recipe ->
                                RecipeCard(
                                    recipe = recipe,
                                    isFavorite = true,
                                    onFavoriteClick = { viewModel.toggleFavorite(recipe) },
                                    onClick = onRecipeClick
                                )
                            }
                        }
                    }
                }

                isLoading && recipes.isEmpty() -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                error != null && recipes.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = error ?: "Unknown Error",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.error
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.retry() }) {
                            Text("Retry")
                        }
                    }
                }

                filteredRecipes.isEmpty() && searchQuery.isNotBlank() -> {
                    Text(
                        text = "No results found for \"$searchQuery\"",
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp)
                    ) {
                        items(
                            items = filteredRecipes,
                            key = { it.id ?: 0 }
                        ) { recipe ->
                            val isFav = recipe.id?.let { favoriteIds.contains(it) } ?: false

                            RecipeCard(
                                recipe = recipe,
                                isFavorite = isFav,
                                onFavoriteClick = { viewModel.toggleFavorite(recipe) },
                                onClick = onRecipeClick
                            )
                        }
                    }
                }
            }
        }
    }
}