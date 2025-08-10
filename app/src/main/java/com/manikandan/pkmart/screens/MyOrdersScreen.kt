package com.manikandan.pkmart.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.manikandan.pkmart.models.OrderWithItems
import com.manikandan.pkmart.prefernces.UserPreferenceManager
import com.manikandan.pkmart.viewModel.OrderRepository
import  com.manikandan.pkmart.R
@Composable
fun MyOrdersScreen(
    navController: NavHostController,
    userManager: UserPreferenceManager = UserPreferenceManager(LocalContext.current),
    orderRepo: OrderRepository = OrderRepository(), // Your DB/Firestore fetch logic
) {
    val context = LocalContext.current
    val userId = userManager.getUserId()

    var orders by remember { mutableStateOf<List<OrderWithItems>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // Fetch orders & items
    LaunchedEffect(userId) {
        isLoading = true
        orderRepo.getOrdersByUser(userId) { fetchedOrders ->
            orders = fetchedOrders
            isLoading = false
        }
    }

    // Loader while fetching
    if (isLoading) {
        LoadingLottieAnimation(R.raw.sandyloading, "Fetching your orders...")
        return
    }

    // No orders UI
    if (orders.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                LoadingLottieAnimation(R.raw.empty, "No Previous Orders")
            }
        }
        return
    }

    // Orders list
    LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        items(orders) { order ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text("Order ID: ${order.order.id}", fontWeight = FontWeight.Bold)
                    Text("Date: ${order.order.date}")
                    Text("Total: ₹${order.order.totalAmount}")

                    Spacer(Modifier.height(8.dp))
                    Text("Items:", fontWeight = FontWeight.SemiBold)
                    order.items.forEach { item ->
                        Text("- ${item.productName} x${item.quantity}")
                    }

                    Spacer(Modifier.height(8.dp))
                    val statusText = when (order.order.status) {
                        0 -> "Order Cancelled"
                        1 -> "Order Placed"
                        2 -> "Order Set for Delivery"
                        3 -> "Order Delivered"
                        else -> "Unknown"
                    }
                    Text("Status: $statusText")

                    Spacer(Modifier.height(8.dp))
                    when (order.order.status) {
                        1 -> { // Order Placed → allow cancel
                            Button(
                                onClick = {
                                    orderRepo.updateOrderStatus(order.order.id, 0) {
                                        orders = orders.map {
                                            if (it.order.id == order.order.id) it.copy(order = it.order.copy(status = 0))
                                            else it
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                            ) {
                                Text("Cancel Order", color = Color.White)
                            }
                        }
                        2 -> { // Set for Delivery → allow mark delivered
                            Button(
                                onClick = {
                                    orderRepo.updateOrderStatus(order.order.id, 3) {
                                        orders = orders.map {
                                            if (it.order.id == order.order.id) it.copy(order = it.order.copy(status = 3))
                                            else it
                                        }
                                    }
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
                            ) {
                                Text("Mark as Delivered", color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}
