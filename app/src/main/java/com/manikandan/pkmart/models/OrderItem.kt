package com.manikandan.pkmart.models
data class OrderItem(
    val id: String,
    val orderId: String,
    val productName: String,
    val quantity: Int
)