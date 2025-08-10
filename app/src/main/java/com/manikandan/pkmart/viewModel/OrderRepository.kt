package com.manikandan.pkmart.viewModel

import com.google.firebase.firestore.FirebaseFirestore
import com.manikandan.pkmart.models.Order
import com.manikandan.pkmart.models.OrderItem
import com.manikandan.pkmart.models.OrderWithItems

class OrderRepository {
    fun getOrdersByUser(userId: String, callback: (List<OrderWithItems>) -> Unit) {
        val db = FirebaseFirestore.getInstance()
        db.collection("orders")
            .whereEqualTo("user_id", userId)
            .get()
            .addOnSuccessListener { orderDocs ->
                val ordersList = mutableListOf<OrderWithItems>()
                val ordersData = orderDocs.map { doc ->
                    Order(
                        id = doc.id,
                        userId = doc.getString("user_id") ?: "",
                        totalAmount = doc.getDouble("grand_total") ?: 0.0,
                        date = doc.getLong("date") ?: System.currentTimeMillis(),
                        status = (doc.getLong("product_status") ?: 0).toInt()
                    )
                }

                if (ordersData.isEmpty()) {
                    callback(emptyList())
                    return@addOnSuccessListener
                }

                // Fetch items for each order
                val pending = ordersData.size
                var completed = 0
                ordersData.forEach { order ->
                    db.collection("order_items")
                        .whereEqualTo("order_id", order.id)
                        .get()
                        .addOnSuccessListener { itemDocs ->
                            val items = itemDocs.map { itemDoc ->
                                OrderItem(
                                    id = itemDoc.id,
                                    orderId = itemDoc.getString("order_id") ?: "",
                                    productName = itemDoc.getString("product_name") ?: "",
                                    quantity = (itemDoc.getLong("total_quantity") ?: 0).toInt()
                                )
                            }
                            ordersList.add(OrderWithItems(order, items))
                            completed++
                            if (completed == pending) callback(ordersList)
                        }
                }
            }
    }

    fun updateOrderStatus(orderId: String, newStatus: Int, onComplete: () -> Unit) {
        val db = FirebaseFirestore.getInstance()
        db.collection("orders").document(orderId)
            .update("status", newStatus)
            .addOnSuccessListener { onComplete() }
    }
}
