package com.example.recipeapp.presentation.recipes

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

@Composable
fun InstructionImageItem(
    name: String,
    image: String?,
    isEquipment: Boolean = false
) {
    val gradientColors = if (isEquipment) {
        listOf(Color(0xFFE1F5FE), Color(0xFFB3E5FC))
    } else {
        listOf(Color(0xFFFFF3E0), Color(0xFFFFE0B2))
    }

    val borderColor = if (isEquipment) {
        Color(0xFF0288D1)
    } else {
        Color(0xFFFF9800)
    }

    Card(
        modifier = Modifier
            .padding(4.dp)
            .width(120.dp)
            .border(
                width = 2.dp,
                color = borderColor.copy(alpha = 0.3f),
                shape = RoundedCornerShape(12.dp)
            ),
        elevation = CardDefaults.cardElevation(4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.background(
                Brush.verticalGradient(gradientColors)
            )
        ) {
            if (!image.isNullOrBlank()) {
                val imageUrl = if (image.startsWith("http")) {
                    image
                } else {
                    if (isEquipment) {
                        "https://spoonacular.com/cdn/equipment_100x100/$image"
                    } else {
                        "https://spoonacular.com/cdn/ingredients_100x100/$image"
                    }
                }

                AsyncImage(
                    model = imageUrl,
                    contentDescription = name,
                    modifier = Modifier
                        .height(80.dp)
                        .fillMaxWidth()
                        .padding(8.dp),
                    contentScale = ContentScale.Fit,
                    onError = {
                        println("Failed to load image: $imageUrl for $name (isEquipment: $isEquipment)")
                    }
                )
            } else {
                androidx.compose.foundation.layout.Spacer(
                    modifier = Modifier
                        .height(80.dp)
                        .fillMaxWidth()
                )
            }

            Text(
                text = name,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = Color(0xFF424242)
            )
        }
    }
}