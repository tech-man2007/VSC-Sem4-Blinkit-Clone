package com.example.localcart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val sharedPrefs = getSharedPreferences("local_cart_prefs", MODE_PRIVATE)
            val cartViewModel: CartViewModel = viewModel()
            val navController = rememberNavController()

            // Determine if we start at login or home
            val startDest = if (sharedPrefs.getString("user_phone", null) == null) "auth" else "home"

            // Track current screen to show/hide and color the bar
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            Scaffold(
                bottomBar = {
                    // ONLY show if not on Auth or Success screens
                    if (currentRoute != null && currentRoute != "auth" && currentRoute != "success") {
                        BottomBarUI(navController, currentRoute!!)
                    }
                }
            ) { padding ->
                NavHost(
                    navController = navController,
                    startDestination = startDest,
                    modifier = Modifier.padding(padding)
                ) {
                    composable("auth") {
                        AuthScreen { phone ->
                            sharedPrefs.edit().putString("user_phone", phone).apply()
                            navController.navigate("home") {
                                popUpTo("auth") { inclusive = true }
                            }
                        }
                    }
                    composable("home") { HomeScreen(navController, cartViewModel) }
                    composable("cart") { CartScreen(navController, cartViewModel) }
                    composable("profile") { ProfileScreen(navController) }
                    composable("payment") { PaymentScreen(navController) }
                    composable("success") { SuccessScreen(navController, cartViewModel) }
                }
            }
        }
    }
}

@Composable
fun BottomBarUI(navController: NavController, currentRoute: String) {
    // Deep Professional Red (won't look orange)
    val blinkYellow = Color(0xFFCE9F0D)
    val white = Color.White

    NavigationBar(
        containerColor = blinkYellow,
        // This removes the weird shadow that sometimes looks orange
        tonalElevation = 0.dp
    ) {
        val items = listOf(
            Triple("home", "Home", Icons.Default.Home),
            Triple("cart", "Cart", Icons.Default.ShoppingCart),
            Triple("profile", "Account", Icons.Default.Person)
        )

        items.forEach { (route, label, icon) ->
            val isSelected = currentRoute == route

            NavigationBarItem(
                selected = isSelected,
                onClick = {
                    if (!isSelected) {
                        navController.navigate(route) {
                            popUpTo("home") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                },
                icon = {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        // Selected = Red icon on white pill, Unselected = White icon on red bar
                        tint = if (isSelected) blinkYellow else white
                    )
                },
                label = {
                    Text(
                        text = label,
                        color = white,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        fontSize = 12.sp
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    // This is the "Pill" color behind the icon when selected
                    indicatorColor = white,
                    // These ensure no "weird" tinting happens
                    unselectedIconColor = white,
                    unselectedTextColor = white,
                    selectedTextColor = white
                )
            )
        }
    }
}