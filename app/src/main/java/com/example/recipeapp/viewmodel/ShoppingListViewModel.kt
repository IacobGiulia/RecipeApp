package com.example.recipeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.data.local.entity.ShoppingListEntity
import com.example.recipeapp.model.ExtendedIngredient
import com.example.recipeapp.repository.ShoppingListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ShoppingListViewModel @Inject constructor(
    private val repository: ShoppingListRepository
) : ViewModel() {

    val allItems: StateFlow<List<ShoppingListEntity>> = repository.getAllItems()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val uncheckedCount: StateFlow<Int> = repository.getUncheckedCount()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    fun addIngredient(
        ingredient: ExtendedIngredient,
        recipeId: Int,
        recipeTitle: String
    ) {
        viewModelScope.launch {
            repository.addIngredient(ingredient, recipeId, recipeTitle)
        }
    }

    fun addRecipeIngredients(
        ingredients: List<ExtendedIngredient>,
        recipeId: Int,
        recipeTitle: String
    ) {
        viewModelScope.launch {
            repository.addRecipeIngredients(ingredients, recipeId, recipeTitle)
        }
    }

    fun toggleItemChecked(itemId: Int, isChecked: Boolean) {
        viewModelScope.launch {
            repository.toggleItemChecked(itemId, isChecked)
        }
    }

    fun deleteItem(itemId: Int) {
        viewModelScope.launch {
            repository.deleteItem(itemId)
        }
    }

    fun deleteCheckedItems() {
        viewModelScope.launch {
            repository.deleteCheckedItems()
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }
}