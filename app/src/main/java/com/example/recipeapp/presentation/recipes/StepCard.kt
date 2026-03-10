package com.example.recipeapp.presentation.recipes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipeapp.model.Step

@Composable
fun StepCard(step: Step) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFE3F2FD),
                            Color(0xFFFFFFFF)
                        )
                    )
                )
                .padding(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFF9800),
                                Color(0xFFFF6F00)
                            )
                        ),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${step.number}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                step.step?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF424242),
                        lineHeight = 20.sp
                    )
                }

                step.equipment?.let { equipmentList ->
                    if (equipmentList.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        InstructionItems(
                            title = "🔧 Equipment",
                            items = equipmentList.mapNotNull { equipment ->
                                equipment.name?.let { name ->
                                    name to equipment.image
                                }
                            },
                            isEquipment = true
                        )
                    }
                }

                step.ingredients?.let { ingredientsList ->
                    if (ingredientsList.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        InstructionItems(
                            title = "🥕 Ingredients",
                            items = ingredientsList.mapNotNull { ingredient ->
                                ingredient.name?.let { name ->
                                    name to ingredient.image
                                }
                            },
                            isEquipment = false
                        )
                    }
                }
            }
        }
    }
}