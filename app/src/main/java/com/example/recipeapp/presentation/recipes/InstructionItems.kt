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

@Composable
fun InstructionItems(
    title: String,
    items: List<Pair<String, String?>>,
    isEquipment: Boolean = false
) {
    if (items.isEmpty()) return

    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
        )

        LazyRow {
            items(items) { (name, image) ->
                InstructionImageItem(
                    name = name,
                    image = image,
                    isEquipment = isEquipment
                )
            }
        }
    }
}