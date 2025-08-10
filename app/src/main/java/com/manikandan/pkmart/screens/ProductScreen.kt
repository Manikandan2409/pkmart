package com.manikandan.pkmart.screens

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Log
import android.util.Log.e
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.manikandan.pkmart.Product
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.manikandan.pkmart.R
import com.manikandan.pkmart.Screen
import com.manikandan.pkmart.viewModel.ProductViewModel

import kotlin.io.encoding.ExperimentalEncodingApi
import com.manikandan.pkmart.prefernces.CartPreferenceManager
import com.manikandan.pkmart.prefernces.UserPreferenceManager
import com.manikandan.pkmart.saveLastScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.logging.Logger
import android.util.Base64

@Composable
fun ProductScreen(
    navHostController: NavHostController,
    viewModel: ProductViewModel = viewModel()
) {
    val context = LocalContext.current
    val cartManager = remember { CartPreferenceManager(context) }

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<String?>(null) }
    var sortAscending by remember { mutableStateOf(true) }
    val userManager : UserPreferenceManager = UserPreferenceManager(LocalContext.current)
    val filteredProducts = viewModel.products
        .filter { it.isShow }
        .filter { it.name.contains(searchQuery, ignoreCase = true) }
        .filter { selectedCategory == null || it.category == selectedCategory }
        .sortedBy { if (sortAscending) it.price else -it.price }

    if (viewModel.isLoading) {

        LottieAnimationLoader()
    } else {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = { Text("Search") },
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = { sortAscending = !sortAscending }) {
                    Icon(Icons.Default.KeyboardArrowUp, contentDescription = "Sort")
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(filteredProducts) { product ->
                    Log.d("ImageLoader", "Launching Compose for product: ${product.name}")
                    ProductCard(product = product, cartManager = cartManager)
                }
                Toast.makeText(context,"Product displayed",Toast.LENGTH_SHORT).show()
            }

            Button(
                onClick = {
                    if (!userManager.isLoggedIn()){
                        saveLastScreen(context, Screen.Product.route)
                        navHostController.navigate(Screen.Login.route)
                    }else{
                        val productsJson = cartManager.getAllQuantities().keys.joinToString(",")
                        navHostController.navigate(Screen.Checkout.route+"/$productsJson")

                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Shop Now")
            }
        }
    }
}


@Composable
fun LottieAnimationLoader() {
    val composition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.sandyloading))
    val progress by animateLottieCompositionAsState(composition)

//    LottieAnimation(
//        composition = composition,
//        progress = { progress },
//        modifier = Modifier.size(200.dp)
//    )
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
}



private const val TAG = "DisplayBase64Image"

@OptIn(ExperimentalEncodingApi::class)
@Composable
fun DisplayBase64Image(
    base64ImageString: String,
    modifier: Modifier = Modifier,
    onLoadingFinished: ((Boolean) -> Unit)? = null
) {
    val context = LocalContext.current
    val bitmapState = produceState<Bitmap?>(initialValue = null, base64ImageString) {
        onLoadingFinished?.invoke(false)
        Log.d(TAG, "Starting image decode")

        value = try {
            val imageBytes = withContext(Dispatchers.Default) {
                Base64.decode(base64ImageString, Base64.DEFAULT)
            }
            Log.d(TAG, "Base64 decoded to byte array, size=${imageBytes.size}")

            val bmp = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.size)
            if (bmp != null) {
                Log.d(TAG, "Bitmap decoded successfully: ${bmp.width}x${bmp.height}")
            } else {
                Log.e(TAG, "Bitmap decode returned null")
                Toast.makeText(context, "Failed to decode image", Toast.LENGTH_SHORT).show()
            }
            bmp
        } catch (e: Exception) {
            Log.e(TAG, "Exception decoding Base64 image", e)
            Toast.makeText(context, "Error loading image: ${e.localizedMessage}", Toast.LENGTH_SHORT).show()
            null
        }
        onLoadingFinished?.invoke(true)
    }

    if (bitmapState.value != null) {
        Image(
            painter = BitmapPainter(bitmapState.value!!.asImageBitmap()),
            contentDescription = "Image from Firestore",
            modifier = modifier
        )
    } else {
        Box(
            modifier = modifier
                .background(Color.LightGray)
                .height(150.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun ProductCard(
    product: Product,
    cartManager: CartPreferenceManager
) {
    val context = LocalContext.current
    var quantity by remember { mutableStateOf(cartManager.getQuantity(product.id)) }
    var isInCart by remember { mutableStateOf(quantity > 0) }
    var imageLoaded by remember { mutableStateOf(false) }

    LaunchedEffect(quantity) {
        cartManager.saveQuantity(product.id, quantity)
        isInCart = quantity > 0
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            product.imageBase64?.let { base64 ->
                DisplayBase64Image(
                    base64ImageString = base64,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .padding(bottom = 8.dp),
                    onLoadingFinished = { loaded ->
                        imageLoaded = loaded
                        Log.d(TAG, "Image loading finished: $loaded for product: ${product.name}")
                    }
                )
            } ?: Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(Color.LightGray)
            )

            Text(product.name, style = MaterialTheme.typography.titleMedium)
            Text("Price: ₹${product.price}", style = MaterialTheme.typography.bodyMedium)
            Text(
                "Available: ${product.quantity}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )

            // Quantity selector with Toast throttling to avoid multiple toasts (optional)
            var lastToastShown by remember { mutableStateOf(0L) }
            val toastCooldownMs = 2000L // 2 seconds cooldown

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { if (quantity > 0) quantity-- }) { Text("-") }

                TextField(
                    value = quantity.toString(),
                    onValueChange = {
                        val typedValue = it.toIntOrNull() ?: 0
                        if (typedValue <= product.quantity) {
                            quantity = typedValue
                        } else {
                            val now = System.currentTimeMillis()
                            if (now - lastToastShown > toastCooldownMs) {
                                Toast.makeText(
                                    context,
                                    "Only ${product.quantity} available",
                                    Toast.LENGTH_SHORT
                                ).show()
                                lastToastShown = now
                            }
                        }
                    },
                    modifier = Modifier.size(width = 60.dp, height = 56.dp),
                    singleLine = true
                )

                Button(
                    onClick = {
                        if (quantity < product.quantity) {
                            quantity++
                        } else {
                            val now = System.currentTimeMillis()
                            if (now - lastToastShown > toastCooldownMs) {
                                Toast.makeText(
                                    context,
                                    "Only ${product.quantity} available",
                                    Toast.LENGTH_SHORT
                                ).show()
                                lastToastShown = now
                            }
                        }
                    }
                ) { Text("+") }
            }

            IconButton(
                onClick = {
                    if (isInCart) {
                        quantity = quantity
                    } else {
                        if (quantity == 0) quantity = 1
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .padding(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.ShoppingCart,
                    contentDescription = if (isInCart) "In Cart" else "Add to Cart",
                    tint = if (isInCart) MaterialTheme.colorScheme.onSecondaryContainer
                    else MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (isInCart) MaterialTheme.colorScheme.secondaryContainer
                            else MaterialTheme.colorScheme.primaryContainer
                        )
                        .padding(4.dp)
                )
            }
        }
    }
}



