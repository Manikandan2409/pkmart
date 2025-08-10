
package com.manikandan.pkmart.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.manikandan.pkmart.Product

class ProductViewModel : ViewModel() {
    private val db = Firebase.firestore

    private val _products = mutableStateListOf<Product>()
    val products: List<Product> = _products

    var isLoading by mutableStateOf(true)
        private set

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        isLoading = true
        db.collection("products").get()
            .addOnSuccessListener { result ->
                _products.clear()
                for (doc in result) {
                    val product = doc.toObject(Product::class.java)
                    _products.add(product)
                }
                isLoading = false
            }
            .addOnFailureListener {
                isLoading = false

            }
    }
}

