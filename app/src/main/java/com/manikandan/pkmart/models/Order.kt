package com.manikandan.pkmart.models
data class Order(
    val id: String,
    val userId: String,
    val totalAmount: Double,
    val date: Long,
    val status: Int
)