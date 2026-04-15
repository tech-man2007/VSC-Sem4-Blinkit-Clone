package com.example.localcart

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun CategoriesScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // 1. Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF8CB46)) // Blinkit Yellow
                .padding(16.dp)
        ) {
            Text(
                text = "All Categories",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        // 2. Full Screen Grid of Categories
        LazyVerticalGrid(
            columns = GridCells.Fixed(3), // 3 items per row for a cleaner look
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(ProductRepository.categories) { category ->
                // Reuse the CategoryIcon from UIComponents.kt
                CategoryIcon(
                    name = category,
                    onClick = {
                        // When clicked, we'll go back to home and "search" for this category
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                        // Note: To make the search actually update, we'd ideally pass
                        // the category string back, but for now, this gets the navigation working!
                    }
                )
            }
        }
    }
}