package com.manikandan.pkmart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.google.firebase.firestore.auth.User
import com.manikandan.pkmart.prefernces.UserPreferenceManager
import com.manikandan.pkmart.screens.LoginScreen
import com.manikandan.pkmart.ui.theme.PkMartTheme
import kotlinx.coroutines.delay
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PkMartTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    AppNavigator()
                }
            }
        }
    }
}


@Composable
fun AppNavigator() {
    val navController = rememberNavController()
    var showSplash by remember { mutableStateOf(true) }
        val context = LocalContext.current
    val userPreferenceManager : UserPreferenceManager = UserPreferenceManager(context = context)

    LaunchedEffect(Unit) {
        delay(2000) // 2 second splash
        showSplash = false
    }
    if (showSplash) {
        SplashScreen()
    }
    else{
        MainScreen(navController,LocalContext.current)

    }

}




