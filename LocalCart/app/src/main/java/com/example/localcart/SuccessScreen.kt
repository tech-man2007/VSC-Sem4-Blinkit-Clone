package com.example.localcart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SuccessScreen(navController: NavController, viewModel: CartViewModel) {
    var timeLeft by remember { mutableLongStateOf(600L) } // 10 minutes

    // THIS IS THE KEY: Clear the cart as soon as the screen opens
    LaunchedEffect(Unit) {
        viewModel.clearCart()
    }

    // Timer Logic
    LaunchedEffect(key1 = timeLeft) {
        if (timeLeft > 0) {
            delay(1000L)
            timeLeft--
        }
    }

    val minutes = timeLeft / 60
    val seconds = timeLeft % 60

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Order Placed Successfully!", color = Color(0xFF008000), fontWeight = FontWeight.Bold, fontSize = 22.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text("Arriving in", color = Color.Gray)
        Text(
            text = String.format("%02d:%02d", minutes, seconds),
            fontSize = 64.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF8CB46))
        ) {
            Text("Back to Shopping", color = Color.Black)
        }
    }
}