package com.example.localcart

data class Product(
    val id: String,
    val name: String,
    val price: Int,
    val weight: String,
    val category: String,
    val imageUrl: String
)

data class CartItem(
    val product: Product,
    var quantity: Int
)