package com.example.recipeapp.presentation.shopping

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.recipeapp.data.local.entity.ShoppingListEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListItemCard(
    item: ShoppingListEntity,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    var showItem by remember { mutableStateOf(true) }

    AnimatedVisibility(
        visible = showItem,
        exit = shrinkVertically() + fadeOut()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp),
            elevation = CardDefaults.cardElevation(4.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (item.isChecked) {
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFE8F5E9),
                                    Color(0xFFF1F8E9)
                                )
                            )
                        } else {
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFFFF3E0),
                                    Color(0xFFFFFFFF)
                                )
                            )
                        }
                    )
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Checkbox
                Checkbox(
                    checked = item.isChecked,
                    onCheckedChange = onCheckedChange,
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFF4CAF50),
                        uncheckedColor = Color(0xFFFF9800)
                    )
                )

                // Image
                item.image?.let { imageName ->
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .padding(horizontal = 8.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color(0xFFFFF8E1))
                    ) {
                        AsyncImage(
                            model = "https://spoonacular.com/cdn/ingredients_100x100/$imageName",
                            contentDescription = item.name,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(6.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }

                // Text info
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                ) {
                    Text(
                        text = item.name.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (item.isChecked) Color(0xFF757575) else Color(0xFFE65100),
                        textDecoration = if (item.isChecked) TextDecoration.LineThrough else null
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    val amountText = if (item.amount > 0) {
                        "${item.amount} ${item.unit}"
                    } else {
                        item.unit.ifEmpty { "As needed" }
                    }

                    Text(
                        text = amountText,
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = 13.sp,
                        color = Color(0xFF616161)
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "🍽️ ${item.recipeTitle}",
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = 11.sp,
                        color = Color(0xFF9E9E9E),
                        fontWeight = FontWeight.Medium
                    )
                }

                // Delete button
                IconButton(
                    onClick = {
                        showItem = false
                        onDelete()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = Color(0xFFF44336)
                    )
                }
            }
        }
    }
}