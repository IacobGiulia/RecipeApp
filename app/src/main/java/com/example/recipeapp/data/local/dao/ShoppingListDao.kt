package com.example.recipeapp.data.local.dao

import androidx.room.*
import com.example.recipeapp.data.local.entity.ShoppingListEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ShoppingListDao {

    @Query("SELECT * FROM shopping_list ORDER BY isChecked ASC, addedAt DESC")
    fun getAllItems(): Flow<List<ShoppingListEntity>>

    @Query("SELECT * FROM shopping_list WHERE recipeId = :recipeId")
    fun getItemsByRecipe(recipeId: Int): Flow<List<ShoppingListEntity>>

    @Query("SELECT * FROM shopping_list WHERE isChecked = 0 ORDER BY addedAt DESC")
    fun getUncheckedItems(): Flow<List<ShoppingListEntity>>

    @Query("SELECT COUNT(*) FROM shopping_list WHERE isChecked = 0")
    fun getUncheckedCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ShoppingListEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<ShoppingListEntity>)

    @Update
    suspend fun updateItem(item: ShoppingListEntity)

    @Query("UPDATE shopping_list SET isChecked = :isChecked WHERE id = :itemId")
    suspend fun updateCheckedStatus(itemId: Int, isChecked: Boolean)

    @Query("DELETE FROM shopping_list WHERE id = :itemId")
    suspend fun deleteItem(itemId: Int)

    @Query("DELETE FROM shopping_list WHERE isChecked = 1")
    suspend fun deleteCheckedItems()

    @Query("DELETE FROM shopping_list")
    suspend fun deleteAllItems()

    @Query("SELECT EXISTS(SELECT 1 FROM shopping_list WHERE ingredientId = :ingredientId AND recipeId = :recipeId)")
    suspend fun isIngredientInList(ingredientId: Int, recipeId: Int): Boolean
}