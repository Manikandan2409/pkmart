package com.manikandan.pkmart.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.manikandan.pkmart.R
import kotlinx.coroutines.delay
import kotlin.math.absoluteValue

@Composable
fun SupermarketHomeScreen(navController: NavController) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .verticalScroll(scrollState)
            .background(Color.White)
    ) {
        BannerSlider()
        Spacer(modifier = Modifier.height(16.dp))
        AnimatedSectionTitle("Explore Categories")
        CategorySlider()
        Spacer(modifier = Modifier.height(16.dp))
        AnimatedSectionTitle("About Us")
        AboutUsSection()
    }
}

@Composable
fun BannerSlider() {
    val banners = listOf(
        R.drawable.flours,
        R.drawable.snacks,
        R.drawable.snacks
    )
    var index by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(3000)
            index = (index + 1) % banners.size
        }
    }

    val scale by animateFloatAsState(
        targetValue = 1.0f,
        animationSpec = tween(durationMillis = 1000, easing = EaseOutElastic)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(horizontal = 16.dp)
            .scale(scale)
            .shadow(8.dp, shape = MaterialTheme.shapes.medium)
    ) {
        Image(
            painter = rememberAsyncImagePainter(banners[index]),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )
    }
}

@Composable
fun AnimatedSectionTitle(title: String) {
    val offsetX = remember { Animatable(-300f) }
    LaunchedEffect(Unit) {
        offsetX.animateTo(0f, tween(800, easing = FastOutSlowInEasing))
    }
    Text(
        text = title,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(start = 16.dp, bottom = 8.dp)
            .graphicsLayer(translationX = offsetX.value)
    )
}

@Composable
fun CategorySlider() {
    val categories = listOf(
        Pair("Cookie", R.drawable.cookie),
        Pair("Restaurants", R.drawable.restaurant),
        Pair("Barrels", R.drawable.barrel)

    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        categories.forEach { (name, iconUrl) ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .width(80.dp)
                    .padding(8.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter(iconUrl),
                    contentDescription = name,
                    modifier = Modifier
                        .size(64.dp)
                        .shadow(4.dp, shape = MaterialTheme.shapes.small),
                    contentScale = ContentScale.FillBounds
                )
                Text(name, fontSize = 14.sp, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}

@Composable
fun AboutUsSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            "Welcome to PK Mart, your friendly neighborhood supermarket with the freshest produce, daily essentials, and unbeatable deals.",
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Image(
            painter = rememberAsyncImagePainter("https://images.unsplash.com/photo-1586864381509-4ca48c76bc3b"),
            contentDescription = "Store",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(MaterialTheme.shapes.medium),
            contentScale = ContentScale.Crop
        )
    }
}
