package com.manikandan.pkmart

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.composable
import androidx.navigation.NavController

import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.NavHost
import com.manikandan.pkmart.screens.ProductScreen


@Composable
fun MainScreen(navController: NavHostController) {
    val bottomNavItems : List<Screen> = listOf(
        Screen.Home,
        Screen.Product,
        Screen.About
    )

    val bottomNav : List<BottomNavResource> = listOf(
        BottomNavResource(Screen.Product,Icons.Default.ShoppingCart,"Product"),
        BottomNavResource(Screen.Home,Icons.Default.Home,"Home"),
        BottomNavResource(Screen.About,Icons.Default.Info,"About")
    )
    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry = navController.currentBackStackEntryAsState().value
                val currentRoute = navBackStackEntry?.destination?.route
                bottomNav.forEach { screen ->
                    NavigationBarItem(
                        selected = currentRoute == screen.screen.route,
                        onClick = {
                            navController.navigate(screen.screen.route) {
                                popUpTo(Screen.Home.route)
                                launchSingleTop = true
                            }
                        },
                        icon = { Icon(screen.routeIcon, contentDescription = screen.name) },
                        label = { Text(screen.name) }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Home Screen")
                }
            }
            composable(Screen.Product.route) {
                ProductScreen(navController)
            }
            composable(Screen.About.route) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("About Screen")
                }
            }
        }
    }
}



