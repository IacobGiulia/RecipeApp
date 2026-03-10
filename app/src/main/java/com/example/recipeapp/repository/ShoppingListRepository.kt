package com.example.recipeapp.repository

import com.example.recipeapp.data.local.RecipeDatabase
import com.example.recipeapp.data.local.entity.ShoppingListEntity
import com.example.recipeapp.model.ExtendedIngredient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ShoppingListRepository @Inject constructor(
    private val database: RecipeDatabase
) {
    private val shoppingListDao = database.shoppingListDao()

    fun getAllItems(): Flow<List<ShoppingListEntity>> {
        return shoppingListDao.getAllItems()
    }

    fun getItemsByRecipe(recipeId: Int): Flow<List<ShoppingListEntity>> {
        return shoppingListDao.getItemsByRecipe(recipeId)
    }

    fun getUncheckedItems(): Flow<List<ShoppingListEntity>> {
        return shoppingListDao.getUncheckedItems()
    }

    fun getUncheckedCount(): Flow<Int> {
        return shoppingListDao.getUncheckedCount()
    }

    suspend fun addIngredient(
        ingredient: ExtendedIngredient,
        recipeId: Int,
        recipeTitle: String
    ) = withContext(Dispatchers.IO) {
        val item = ShoppingListEntity(
            ingredientId = ingredient.id,
            name = ingredient.name ?: "",
            amount = ingredient.amount,
            unit = ingredient.unit ?: "",
            originalText = ingredient.original ?: "",
            image = ingredient.image,
            recipeId = recipeId,
            recipeTitle = recipeTitle
        )
        shoppingListDao.insertItem(item)
    }

    suspend fun addRecipeIngredients(
        ingredients: List<ExtendedIngredient>,
        recipeId: Int,
        recipeTitle: String
    ) = withContext(Dispatchers.IO) {
        val items = ingredients.map { ingredient ->
            ShoppingListEntity(
                ingredientId = ingredient.id,
                name = ingredient.name ?: "",
                amount = ingredient.amount,
                unit = ingredient.unit ?: "",
                originalText = ingredient.original ?: "",
                image = ingredient.image,
                recipeId = recipeId,
                recipeTitle = recipeTitle
            )
        }
        shoppingListDao.insertItems(items)
    }

    suspend fun toggleItemChecked(itemId: Int, isChecked: Boolean) = withContext(Dispatchers.IO) {
        shoppingListDao.updateCheckedStatus(itemId, isChecked)
    }

    suspend fun deleteItem(itemId: Int) = withContext(Dispatchers.IO) {
        shoppingListDao.deleteItem(itemId)
    }

    suspend fun deleteCheckedItems() = withContext(Dispatchers.IO) {
        shoppingListDao.deleteCheckedItems()
    }

    suspend fun clearAll() = withContext(Dispatchers.IO) {
        shoppingListDao.deleteAllItems()
    }

    suspend fun isIngredientInList(ingredientId: Int, recipeId: Int): Boolean =
        withContext(Dispatchers.IO) {
            shoppingListDao.isIngredientInList(ingredientId, recipeId)
        }
}