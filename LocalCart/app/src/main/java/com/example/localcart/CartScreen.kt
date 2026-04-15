package com.example.localcart

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CardDefaults

@Composable
fun CartScreen(navController: NavController, viewModel: CartViewModel) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Your Cart", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(viewModel.cartItems) { item ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(item.product.name, fontWeight = FontWeight.Medium)
                        Text("₹${item.product.price} • ${item.product.weight}", color = Color.Gray)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { viewModel.removeFromCart(item.product) }) { Text("-") }
                        Text("${item.quantity}")
                        IconButton(onClick = { viewModel.addToCart(item.product) }) { Text("+") }
                    }
                }
            }
        }

        if (viewModel.cartItems.isNotEmpty()) {
            Button(
                onClick = { navController.navigate("payment") },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
            ) {
                Text("Pay ₹${viewModel.getTotalPrice()}", color = Color.White)
            }
        }
    }
}