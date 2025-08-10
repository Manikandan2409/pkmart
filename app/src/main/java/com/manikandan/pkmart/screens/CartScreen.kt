package com.manikandan.pkmart.screens

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.manikandan.pkmart.Product
import com.manikandan.pkmart.R
import com.manikandan.pkmart.Screen
import com.manikandan.pkmart.prefernces.CartPreferenceManager

//@Composable
//fun CartScreen(
//    navController: NavHostController,
//    cartManager: CartPreferenceManager = CartPreferenceManager(navController.context)
//) {
//    var isLoading by remember { mutableStateOf(true) }
//    var cartProducts by remember { mutableStateOf<List<Product>>(emptyList()) }
//
//
//    val quantities = remember { cartManager.getAllQuantities() }
//
//
//    LaunchedEffect(Unit) {
//
//        fetchCartProducts(quantities) { products ->
//            cartProducts = products
//            isLoading = false
//        }
//    }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(Color.White)
//    ) {
//        if (isLoading) {
//            val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.sandyloading))
//            val progress by animateLottieCompositionAsState(composition)
//
//            Box(
//                modifier = Modifier.fillMaxSize(),
//                contentAlignment = Alignment.Center
//            ) {
//                LottieAnimation(
//                    composition = composition,
//                    progress = { progress },
//                    modifier = Modifier.size(200.dp)
//                )
//            }
//        } else {
//            if (cartProducts.isEmpty()) {
//                Box(
//                    modifier = Modifier.fillMaxSize(),
//                    contentAlignment = Alignment.Center
//                ) {
//                    Text("Your cart is empty")
//                }
//            } else {
//                LazyColumn(
//                    modifier = Modifier
//                        .weight(1f)
//                        .padding(8.dp)
//                ) {
//                    cartProducts = cartProducts.filter {
//                        it.quantity >0
//                    }
//                    items(cartProducts) { product ->
//                        ProductCard(product = product, cartManager = cartManager)
//                    }
//                }
//
//                Button(
//                    onClick = {
//
//                        val productsJson = cartProducts.joinToString(",") { it.id.toString() }
//                        navController.navigate(Screen.Checkout.route + "/$productsJson")
//                    },
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(16.dp)
//                ) {
//                    Text("Order Now")
//                }
//            }
//        }
//    }
//}



@Composable
fun CartScreen(
    navController: NavHostController,
    cartManager: CartPreferenceManager = CartPreferenceManager(navController.context)
) {
    var isLoading by remember { mutableStateOf(true) }
    var cartProducts by remember { mutableStateOf<List<Product>>(emptyList()) }

    val quantities = remember { cartManager.getAllQuantities() }

    // If no quantities → show empty cart screen directly
    if (quantities.isEmpty()) {
        val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.empty))
        val progress by animateLottieCompositionAsState(composition)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier.size(200.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "No cart items found\nGo to Products",
                    textAlign = TextAlign.Center,
                    color = Color.Blue,
                    fontSize = 16.sp,
                    modifier = Modifier
                        .clickable {
                            navController.navigate(Screen.Product.route)
                        }
                        .padding(8.dp)
                )
            }
        }
        return // Exit early — don't load products
    }

    // Otherwise → fetch products for cart
    LaunchedEffect(Unit) {
        fetchCartProducts(quantities) { products ->
            cartProducts = products
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        if (isLoading) {
            val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.sandyloading))
            val progress by animateLottieCompositionAsState(composition)

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier.size(200.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            ) {
                cartProducts = cartProducts.filter { it.quantity > 0 }
                items(cartProducts) { product ->
                    if( quantities.getOrDefault(product.id,0) > 0)
                    ProductCard(product = product, cartManager = cartManager)
                }
            }

            Button(
                onClick = {
                    val productsJson = cartProducts.joinToString(",") { it.id }
                    navController.navigate(Screen.Checkout.route + "/$productsJson")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Order Now")
            }
        }
    }
}




fun fetchCartProducts(
    cartIds: Map<String, Int>,
    onResult: (List<Product>) -> Unit
) {
    val db = Firebase.firestore
    db.collection("products")
        .whereIn("id", cartIds.keys.toList())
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
