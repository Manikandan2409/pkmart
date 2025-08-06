//package com.manikandan.pkmart.viewModel
//
//import androidx.compose.runtime.mutableStateListOf
//import androidx.lifecycle.ViewModel
//import com.google.firebase.Firebase
//
//import com.manikandan.pkmart.Product
//
//class ProductViewModel : ViewModel() {
//    private val db = Firebase.firestore
//    private val _products = mutableStateListOf<Product>()
//    val products: List<Product> = _products
//
//    init {
//        fetchProducts()
//    }
//
//    fun fetchProducts() {
//        db.collection("products").get()
//            .addOnSuccessListener { result ->
//                _products.clear()
//                for (doc in result) {
//                    doc.toObject(Product::class.java)?.let {
//                        _products.add(it)
//                    }
//                }
//            }
//    }
//}
package com.manikandan.pkmart.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.manikandan.pkmart.Product

class ProductViewModel : ViewModel() {
    private val db = Firebase.firestore
    private val _products = mutableStateListOf<Product>()
    val products: List<Product> = _products

    init {
        fetchProducts()
    }

    private fun fetchProducts() {
        db.collection("products").get()
            .addOnSuccessListener { result ->
                _products.clear()
                for (doc in result) {
                    val product = doc.toObject(Product::class.java)
                    _products.add(product)
                }
            }
    }
}
