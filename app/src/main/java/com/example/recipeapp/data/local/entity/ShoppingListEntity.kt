package com.example.recipeapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_list")
data class ShoppingListEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val ingredientId: Int,
    val name: String,
    val amount: Double,
    val unit: String,
    val originalText: String,
    val image: String?,
    val recipeId: Int,
    val recipeTitle: String,
    val isChecked: Boolean = false,
    val addedAt: Long = System.currentTimeMillis()
)