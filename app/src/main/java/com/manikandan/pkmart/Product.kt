package com.manikandan.pkmart

data class Product(
    val id: String = "",
    val name: String = "",
    val image: String = "",
    val price: Int = 0,
    val quantity: Int = 0,
    val category: String = "",
    val imageBase64: String? = null,
    val isShow: Boolean = true
)
