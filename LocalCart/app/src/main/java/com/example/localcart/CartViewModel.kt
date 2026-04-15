package com.example.localcart

import android.app.Application
import android.content.Context
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val sharedPrefs = application.getSharedPreferences("local_cart_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    val cartItems = mutableStateListOf<CartItem>()

    init { loadCart() }

    fun addToCart(product: Product) {
        val existing = cartItems.find { it.product.id == product.id }
        if (existing != null) {
            val index = cartItems.indexOf(existing)
            cartItems[index] = existing.copy(quantity = existing.quantity + 1)
        } else {
            cartItems.add(CartItem(product, 1))
        }
        saveCart()
    }

    fun removeFromCart(product: Product) {
        val existing = cartItems.find { it.product.id == product.id }
        if (existing != null) {
            val index = cartItems.indexOf(existing)
            if (existing.quantity > 1) {
                cartItems[index] = existing.copy(quantity = existing.quantity - 1)
            } else {
                cartItems.removeAt(index)
            }
        }
        saveCart()
    }

    private fun saveCart() {
        val json = gson.toJson(cartItems)
        sharedPrefs.edit().putString("saved_cart", json).apply()
    }

    private fun loadCart() {
        val json = sharedPrefs.getString("saved_cart", null)
        if (json != null) {
            val type = object : TypeToken<List<CartItem>>() {}.type
            val savedItems: List<CartItem> = gson.fromJson(json, type)
            cartItems.addAll(savedItems)
        }
    }

    fun getTotalPrice(): Int = cartItems.sumOf { it.product.price * it.quantity }
    fun clearCart() {
        cartItems.clear()
        saveCart() // This saves the now-empty list to SharedPreferences
    }
}