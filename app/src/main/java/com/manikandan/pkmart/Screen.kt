package com.manikandan.pkmart

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object Product : Screen("product")
    object About : Screen("about")
}


data class BottomNavItem(val title: String, val icon: ImageVector, val screen: Screen)

val bottomNavItems = listOf(

    BottomNavItem("Home", Icons.Default.Home, Screen.Home),
    BottomNavItem("Product", Icons.Default.ShoppingCart, Screen.Product),
    BottomNavItem("About", Icons.Default.Info, Screen.About)
)