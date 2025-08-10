package com.manikandan.pkmart.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.google.common.reflect.TypeToken
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.manikandan.pkmart.Product
import com.manikandan.pkmart.Screen
import com.manikandan.pkmart.prefernces.CartPreferenceManager
import com.manikandan.pkmart.prefernces.UserPreferenceManager
import com.manikandan.pkmart.R
import com.manikandan.pkmart.saveLastScreen

//@Composable
//fun OrderScreen(
//    navController: NavHostController,
//    productsJson: String,
//    userManager: UserPreferenceManager = UserPreferenceManager(LocalContext.current),
//    cartManager: CartPreferenceManager = CartPreferenceManager(LocalContext.current)
//) {
//
//    val productIds = remember {
//        productsJson.split(",").map { it }
//    }
//
//    val quantities = remember { cartManager.getAllQuantities() }
//
//    val products = remember { mutableStateListOf<Product>() }
//    var isLoading by remember { mutableStateOf(true) }
//
//
//    LaunchedEffect(productIds) {
//        fetchOrderProducts(productIds) { fetchedProducts ->
//            products.clear()
//            products.addAll(fetchedProducts)
//            isLoading = false
//        }
//    }
//    saveLastScreen(LocalContext.current, Screen.Checkout.route)
//
//
//    LaunchedEffect(Unit) {
//        if (!userManager.isLoggedIn()) {
//            navController.navigate("login")
//        }
//    }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//    ) {
//        if (products.isEmpty()) {
//            Box(
//                modifier = Modifier.fillMaxSize(),
//                contentAlignment = Alignment.Center
//            ) {
//                Text("No products to order")
//            }
//        } else {
//            LazyColumn(
//                modifier = Modifier
//                    .weight(1f)
//                    .padding(8.dp)
//            ) {
//                items(products) { product ->
//                    quantities.get(product.id)  .let { quantity ->
//                        if (quantity != null && quantity>0)
//                        CartItemRow(product, quantity)
//                    }
//                }
//            }
//
//            Button(
//                onClick = {
//                    // Place order logic here
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(16.dp)
//            ) {
//                Text("Confirm Order")
//            }
//        }
//    }
//}
//

import android.app.AlertDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.window.Dialog
import com.airbnb.lottie.compose.*
import com.google.firebase.firestore.ktx.firestore

import kotlinx.coroutines.delay
import java.math.BigDecimal
import java.util.UUID

//@Composable
//fun OrderScreen(
//    navController: NavHostController,
//    productsJson: String,
//    userManager: UserPreferenceManager = UserPreferenceManager(LocalContext.current),
//    cartManager: CartPreferenceManager = CartPreferenceManager(LocalContext.current)
//) {
//    val context = LocalContext.current
//    val productIds = remember { productsJson.split(",").map { it } }
//    val quantities = remember { cartManager.getAllQuantities() }
//    val products = remember { mutableStateListOf<Product>() }
//    var isLoading by remember { mutableStateOf(true) }
//    var isPlacingOrder by remember { mutableStateOf(false) }
//    var showSuccessDialog by remember { mutableStateOf(false) }
//
//    // User data
//    val userId = userManager.getUserId()
//    val userName = userManager.getUserName()
//    val userEmail = userManager.getUserEmail()
//    val userPhone = userManager.getUserPhone()
//
//    // Fetch products
//    LaunchedEffect(productIds) {
//        fetchOrderProducts(productIds) { fetchedProducts ->
//            products.clear()
//            products.addAll(fetchedProducts)
//            isLoading = false
//        }
//    }
//
//
//    val grandTotal = products
//        .map { product ->
//            val qty = quantities[product.id] ?: 0
//            (product.price?.toBigDecimal() ?: BigDecimal.ZERO) * qty.toBigDecimal()
//        }
//        .reduce(BigDecimal::add)
//
//    val grandTotalFormatted = String.format("%.2f", grandTotal)
//
//    val totalProductsCount = quantities.values.sum()
//
//    if (isLoading) {
//        LoadingLottieAnimation(R.raw.sandyloading, "Loading your cart...")
//    } else {
//        Column(Modifier.fillMaxSize().padding(8.dp)) {
//            Text("Name: $userName")
//            Text("Email: $userEmail")
//            Text("Phone: $userPhone")
//            Spacer(Modifier.height(8.dp))
//
//            LazyColumn(Modifier.weight(1f)) {
//                items(products) { product ->
//                    val qty = quantities[product.id] ?: 0
//                    if (qty > 0) {
//                        CartItemRow(product, qty)
//                    }
//                }
//            }
//
//            Spacer(Modifier.height(8.dp))
//            Text("Grand Total: ₹$grandTotal", fontWeight = FontWeight.Bold, fontSize = 20.sp)
//
//            Button(
//                onClick = {
//                    isPlacingOrder = true
//                    placeOrder(
//                        userId, grandTotalFormatted.toDouble() , totalProductsCount,
//                        products, quantities
//                    ) {
//                        isPlacingOrder = false
//                        showSuccessDialog = true
//                    }
//                },
//                modifier = Modifier.fillMaxWidth()
//            ) {
//                Text("Order Now")
//            }
//        }
//    }
//
//    if (isPlacingOrder) {
//        LoadingLottieAnimation(R.raw.sandyloading, "Placing your order...")
//    }
//
//    if (showSuccessDialog) {
//        SuccessDialog {
//            navController.navigate(Screen.Home.route) {
//                popUpTo(Screen.Home.route) { inclusive = true }
//            }
//        }
//    }
//}

@Composable
fun OrderScreen(
    navController: NavHostController,
    productsJson: String?,
    userManager: UserPreferenceManager = UserPreferenceManager(LocalContext.current),
    cartManager: CartPreferenceManager = CartPreferenceManager(LocalContext.current)
) {
    val context = LocalContext.current
//    val productIds = remember { productsJson?:.split(",").map { it } }

    val productIds = remember {
        if (!productsJson.isNullOrBlank()) {
            productsJson.split(",").map { it }
        } else {
            cartManager.getAllQuantities().keys.toList()
        }
    }
    val quantities = remember { cartManager.getAllQuantities() }
    val products = remember { mutableStateListOf<Product>() }
    var isLoading by remember { mutableStateOf(true) }
    var isPlacingOrder by remember { mutableStateOf(false) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    // User data
    val userId = userManager.getUserId()
    val userName = userManager.getUserName()
    val userEmail = userManager.getUserEmail()
    val userPhone = userManager.getUserPhone()



    // Fetch products
    LaunchedEffect(productIds) {
        fetchOrderProducts(productIds) { fetchedProducts ->
            products.clear()
            products.addAll(fetchedProducts)
            isLoading = false
        }
    }

    val grandTotal = products
        .map { product ->
            val qty = quantities[product.id] ?: 0
            (product.price?.toBigDecimal() ?: BigDecimal.ZERO) * qty.toBigDecimal()
        }
        .fold(BigDecimal.ZERO, BigDecimal::add) // safer than reduce()

    val grandTotalFormatted = String.format("%.2f", grandTotal)
    val totalProductsCount = quantities.values.sum()

    if (isLoading) {
        LoadingLottieAnimation(R.raw.sandyloading, "Loading your cart...")
    } else if (products.isEmpty() || totalProductsCount == 0) {
        // ✅ Empty cart UI
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Your empty cart animation (put file in res/raw)
                LoadingLottieAnimation(R.raw.empty, "No products to purchase")
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "Browse products",
                    color = Color.Blue,
                    modifier = Modifier.clickable {
                        navController.navigate(Screen.Product.route) {
                            popUpTo(Screen.Product.route) { inclusive = true }
                        }
                    }
                )
            }
        }
    } else {
        // ✅ Normal cart UI
        Column(Modifier.fillMaxSize().padding(8.dp)) {
            Text("Name: $userName")
            Text("Email: $userEmail")
            Text("Phone: $userPhone")
            Spacer(Modifier.height(8.dp))

            LazyColumn(Modifier.weight(1f)) {
                items(products) { product ->
                    val qty = quantities[product.id] ?: 0
                    if (qty > 0) {
                        CartItemRow(product, qty)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text("Grand Total: ₹$grandTotal", fontWeight = FontWeight.Bold, fontSize = 20.sp)

            Button(
                onClick = {
                    isPlacingOrder = true
                    placeOrder(
                        userId, grandTotalFormatted.toDouble(), totalProductsCount,
                        products, quantities
                    ) {
                        isPlacingOrder = false
                        showSuccessDialog = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Order Now")
            }
        }
    }

    if (isPlacingOrder) {
        LoadingLottieAnimation(R.raw.sandyloading, "Placing your order...")
    }

    if (showSuccessDialog) {
        SuccessDialog {
            cartManager.clearCart()
            navController.navigate(Screen.Home.route) {
                popUpTo(Screen.Home.route) { inclusive = true }
            }
        }
    }
}




@Composable
fun LoadingLottieAnimation(rawResId: Int, message: String) {
    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(rawResId)
    )
    val progress by animateLottieCompositionAsState(composition, iterations = LottieConstants.IterateForever)
    Dialog(onDismissRequest = {}) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(MaterialTheme.colorScheme.onSecondaryContainer)) {
            LottieAnimation(composition, progress, modifier = Modifier.size(150.dp))
            Text(message)
        }
    }
}

@Composable
fun SuccessDialog(onGoHome: () -> Unit) {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.success))
    val progress by animateLottieCompositionAsState(composition, iterations = 1)
    LaunchedEffect(Unit) { delay(2000); onGoHome() }

    Dialog(onDismissRequest = {}) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            LottieAnimation(composition, progress, modifier = Modifier.size(150.dp).background(MaterialTheme.colorScheme.secondary))
            Spacer(modifier = Modifier.height(16.dp))

            Text("Order placed successfully!", fontWeight = FontWeight.Bold)
            Text(
                "Go to Home",
                color = Color.Blue,
                modifier = Modifier.clickable { onGoHome() }
            )
        }
    }
}

fun placeOrder(
    userId: String,
    grandTotal: Double,
    totalProducts: Int,
    products: List<Product>,
    quantities: Map<String, Int>,
    onComplete: () -> Unit
) {
    val db = Firebase.firestore
    val orderId = UUID.randomUUID().toString()

    val orderData = mapOf(
        "id" to orderId,
        "user_id" to userId,
        "grand_total" to grandTotal,
        "total_products" to totalProducts,
        "product_status" to 1,
        "date" to System.currentTimeMillis()
    )

    db.collection("orders").document(orderId)
        .set(orderData)
        .addOnSuccessListener {
            val batch = db.batch()
            products.forEach { product ->
                val qty = quantities[product.id] ?: 0
                if (qty > 0) {
                    val orderItemId = UUID.randomUUID().toString()
                    val itemRef = db.collection("order_items").document(orderItemId)
                    val itemData = mapOf(
                        "id" to orderItemId,
                        "order_id" to orderId,
                        "product_id" to product.id,
                        "product_name" to product.name,
                        "product_price" to product.price,
                        "total_quantity" to qty
                    )
                    batch.set(itemRef, itemData)
                }
            }
            batch.commit().addOnSuccessListener { onComplete() }
        }
}



@Composable
fun CartItemRow(
    product: Product,
    quantity: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color(0xFFF9F9F9), RoundedCornerShape(12.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Product Image


        product.imageBase64?.let { base64 ->
            DisplayBase64Image(base64)
            }
        Spacer(modifier = Modifier.width(12.dp))
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column{
            Text(product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("₹${product.price}", color = Color.Gray, fontSize = 14.sp)
        }

        // Quantity
        Text(
            text = "x$quantity",
            fontWeight = FontWeight.Medium,
            fontSize = 16.sp,
            modifier = Modifier.padding(start = 8.dp)
        )
    }



fun fetchOrderProducts(
    cartIds: List< String>,
    onResult: (List<Product>) -> Unit
) {
    val db = Firebase.firestore
    db.collection("products")
        .whereIn("id", cartIds)
        .get()
        .addOnSuccessListener { snapshot ->
            val products = snapshot.documents.mapNotNull { doc ->
                doc.toObject(Product::class.java)
            }
            onResult(products)
        }
        .addOnFailureListener {
            onResult(emptyList())
        }
}