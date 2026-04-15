package com.example.localcart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: CartViewModel) {
    // This state controls what is typed in the search bar
    var searchQuery by remember { mutableStateOf("") }

    // Logic to filter products based on search or category clicks
    val filteredProducts = remember(searchQuery) {
        if (searchQuery.isEmpty()) {
            ProductRepository.trendingProducts
        } else {
            ProductRepository.trendingProducts.filter {
                it.name.contains(searchQuery, ignoreCase = true) ||
                        it.category.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // 1. TOP SEARCH BAR
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFFF8CB46), // Blinkit Yellow
            shadowElevation = 4.dp
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search 'milk' or 'bread'", color = Color.DarkGray) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color.Black) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent
                ),
                singleLine = true
            )
        }

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            // 2. CATEGORY GRID
            item {
                Text(
                    text = "Shop by Category",
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Box(modifier = Modifier.height(240.dp)) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 8.dp),
                        userScrollEnabled = false
                    ) {
                        items(ProductRepository.categories) { category ->
                            // Now passing the name and a click action
                            CategoryIcon(
                                name = category,
                                onClick = { searchQuery = category } // Clicking a category filters the list
                            )
                        }
                    }
                }
            }

            // 3. TRENDING ROW (Now Dynamic!)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val title = if (searchQuery.isEmpty()) "Trending in Mumbai" else "Results for '$searchQuery'"
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp)

                    if (searchQuery.isNotEmpty()) {
                        TextButton(onClick = { searchQuery = "" }) {
                            Text("Clear", color = Color.Red)
                        }
                    }
                }

                if (filteredProducts.isEmpty()) {
                    Text(
                        "No items found",
                        modifier = Modifier.padding(16.dp),
                        color = Color.Gray
                    )
                } else {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(filteredProducts) { product ->
                            ProductCard(
                                product = product,
                                onAddClick = { viewModel.addToCart(product) }
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(32.dp)) }
        }
    }
}