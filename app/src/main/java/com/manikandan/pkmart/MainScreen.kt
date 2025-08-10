//package com.manikandan.pkmart
//
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Home
//import androidx.compose.material.icons.filled.Info
//import androidx.compose.material.icons.filled.ShoppingCart
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.NavigationBar
//import androidx.compose.material3.NavigationBarItem
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//import androidx.navigation.compose.composable
//import androidx.navigation.NavController
//
//import androidx.navigation.NavHostController
//import androidx.navigation.NavType
//import androidx.navigation.compose.currentBackStackEntryAsState
//import androidx.navigation.compose.NavHost
//import androidx.navigation.navArgument
//import com.manikandan.pkmart.screens.CartScreen
//import com.manikandan.pkmart.screens.OrderScreen
//import com.manikandan.pkmart.screens.ProductScreen
//import com.manikandan.pkmart.screens.SupermarketHomeScreen
//
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MainScreen(navController: NavHostController) {
//    val bottomNavItems : List<Screen> = listOf(
//        Screen.Home,
//        Screen.Product,
//        Screen.About
//    )
//
//    val bottomNav : List<BottomNavResource> = listOf(
//        BottomNavResource(Screen.Product,Icons.Default.ShoppingCart,"Product"),
//        BottomNavResource(Screen.Home,Icons.Default.Home,"Home"),
//        BottomNavResource(Screen.About,Icons.Default.Info,"About")
//    )
//    Scaffold(topBar = {
//        TopAppBar(
//            title = { Text(text = "PkMart") },
//            actions = {
//                IconButton(
//                    onClick = {
//                        navController.navigate(Screen.Cart.route)
//                    }
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.ShoppingCart,
//                        contentDescription = "Cart",
//                        tint = MaterialTheme.colorScheme.onSurface,
//                        modifier = Modifier.size(28.dp)
//                    )
//                }
//
//            },
//            colors = TopAppBarDefaults.topAppBarColors(
//                containerColor = MaterialTheme.colorScheme.primaryContainer
//            )
//        )
//    },
//        bottomBar = {
//            NavigationBar {
//                val navBackStackEntry = navController.currentBackStackEntryAsState().value
//                val currentRoute = navBackStackEntry?.destination?.route
//                bottomNav.forEach { screen ->
//                    NavigationBarItem(
//                        selected = currentRoute == screen.screen.route,
//                        onClick = {
//                            navController.navigate(screen.screen.route) {
//                                popUpTo(Screen.Home.route)
//                                launchSingleTop = true
//                            }
//                        },
//                        icon = { Icon(screen.routeIcon, contentDescription = screen.name) },
//                        label = { Text(screen.name) }
//                    )
//                }
//            }
//        }
//    ) { paddingValues ->
//        NavHost(
//            navController = navController,
//            startDestination = Screen.Home.route,
//            modifier = Modifier.padding(paddingValues)
//        ) {
//            composable(Screen.Home.route) {
//                SupermarketHomeScreen(navController)
//            }
//            composable(Screen.Product.route) {
//                ProductScreen(navController)
//            }
//            composable(Screen.About.route) {
//                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
//                    Text("About Screen")
//                }
//            }
//            composable(Screen.Cart.route) {
//                CartScreen(navController)
//            }
//            composable(
//                Screen.Checkout.route+"/{productsJson}",
//                arguments = listOf(navArgument("productsJson") { type = NavType.StringType })
//            ) { backStackEntry ->
//                val productsJson = backStackEntry.arguments?.getString("productsJson") ?: "[]"
//                OrderScreen(navController, productsJson)
//            }
//        }
//    }
//}
//
//
//


package com.manikandan.pkmart

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.sharp.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.manikandan.pkmart.prefernces.UserPreferenceManager
import com.manikandan.pkmart.screens.*



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController, context: Context) {

    val bottomNavItems = listOf(
        BottomNavResource(Screen.Product, Icons.Default.ShoppingCart, "Product"),
        BottomNavResource(Screen.Home, Icons.Default.Home, "Home"),
        BottomNavResource(Screen.About, Icons.Default.Info, "About")
    )

    val userManager : UserPreferenceManager = UserPreferenceManager(LocalContext.current)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // Screens without bottom bar and top bar
    val noBarScreens = listOf(Screen.Login.route, Screen.Register.route)

    val showBars = currentRoute !in noBarScreens

    Scaffold(
        topBar = {
            if (showBars) {
                TopAppBar(
                    title = { Text(text = "PkMart") },
                    actions = {
                        // Orders icon
                        IconButton(
                            onClick = {

                                navController.navigate(Screen.MyOrders.route)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Person, // 📋 icon for orders
                                contentDescription = "Orders",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        // Logout icon
                        IconButton(
                            onClick = {
                                userManager.clearUserData()
                                navController.navigate(Screen.Home.route) {
                                    popUpTo(Screen.Home.route) { inclusive = true }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ExitToApp ,
                                contentDescription = "Logout",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(28.dp)
                            )
                        }

                        // Cart icon (last one so it’s farthest right)
                        IconButton(
                            onClick = {
                                saveLastScreen(context, currentRoute ?: Screen.Home.route)
                                navController.navigate(Screen.Cart.route)
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Cart",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        },
                bottomBar = {
            if (showBars) {
                NavigationBar {
                    bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            selected = currentRoute == screen.screen.route,
                            onClick = {
                                saveLastScreen(context, screen.screen.route)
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
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = Screen.Login.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) { SupermarketHomeScreen(navController) }
            composable(Screen.Product.route) { ProductScreen(navController) }
            composable(Screen.About.route) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("About Screen")
                }
            }
            composable(Screen.Cart.route) { CartScreen(navController) }
            composable(
                Screen.Checkout.route + "/{productsJson}",
                arguments = listOf(navArgument("productsJson") { type = NavType.StringType })
            ) { backStackEntry ->
                val productsJson = backStackEntry.arguments?.getString("productsJson") ?: "[]"
                OrderScreen(navController, productsJson)
            }
            composable(Screen.Login.route) {
                LoginScreen(onLoginSuccess = {
                    val lastScreen = getLastScreen(context) ?: Screen.Home.route
                    navController.navigate(lastScreen) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }, onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                })
            }
            composable(Screen.Register.route) {
                RegisterScreen(onRegisterSuccess = {
                    val lastScreen = getLastScreen(context) ?: Screen.Home.route
                    navController.navigate(lastScreen) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                }, onLoginClick = {
                    navController.navigate(Screen.Login.route)
                })
            }
            composable(Screen.MyOrders.route) {
                MyOrdersScreen(navController)
            }
        }
    }
}

// Save last visited screen
fun saveLastScreen(context: Context, route: String) {
    val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    prefs.edit().putString("last_screen", route).apply()
}

// Get last visited screen
fun getLastScreen(context: Context): String? {
    val prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE)
    return prefs.getString("last_screen", null)
}
