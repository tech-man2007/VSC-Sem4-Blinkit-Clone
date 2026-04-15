package com.example.localcart

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ProfileScreen(navController: NavController) {
    val context = LocalContext.current
    val sharedPrefs = context.getSharedPreferences("local_cart_prefs", Context.MODE_PRIVATE)
    val savedPhone = sharedPrefs.getString("user_phone", "Unknown")

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Display with +91 prefix
        Text(text = "Logged in as: +91 $savedPhone", fontSize = 18.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            sharedPrefs.edit().clear().apply()
            navController.navigate("auth") {
                popUpTo(0)
            }
        }) {
            Text("Logout")
        }
    }
}