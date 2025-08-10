package com.manikandan.pkmart.models

data class OrderWithItems(
    val order: Order,
    val items: List<OrderItem>
)