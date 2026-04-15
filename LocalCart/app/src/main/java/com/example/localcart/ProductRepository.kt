package com.example.localcart

import androidx.compose.runtime.mutableStateListOf


object ProductRepository {
    val categories = listOf(
        "Dairy", "Snacks", "Fresh", "Instant",
        "Meat", "Pet Care", "Pharma", "Beauty"
    )

    val trendingProducts = listOf(
        Product("1", "Amul Gold Milk", 33, "500 ml", "Dairy", "https://drive.google.com/uc?export=download&id=1TPgxKQrjWFJCas4FxZSWUfvi0E6HQc4p"),
        Product("2", "Maggi Noodles", 14, "70 g", "Instant", "https://drive.google.com/uc?export=download&id=1dIM11gTp6WVMgyRi65SUmvTcfjdKoDe7"),
        Product("3", "Lay's Magic Masala", 20, "50 g", "Snacks", "https://drive.google.com/uc?export=download&id=10_a-NER7sAmtcIEZX8D6UZnTYeMHo1dp"),
        Product("4", "Fresh Alphonso", 450, "1 kg", "Fresh", "https://drive.google.com/uc?export=download&id=19P8Qa8L1Epy3jOVgahVpPPoRKHgEa_Xi"),
        Product("5", "Mother Dairy Paneer", 85, "200 g", "Dairy", "https://drive.google.com/uc?export=download&id=1lpVntFguTwrVvYXkn1pmAjWi-S316q0l"),
        Product("6", "Coca Cola", 40, "750 ml", "Snacks", "https://drive.google.com/uc?export=download&id=1jiNFTBqaHsXDlhTdy8NEnVKXi43M8BMg")
    )
}