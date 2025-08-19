package com.sellerxai.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sellerxai.app.ui.screens.AIChatScreen
import com.sellerxai.app.ui.screens.ChartScreen
import com.sellerxai.app.ui.screens.HomeScreen
import com.sellerxai.app.ui.screens.ProfileScreen
import com.sellerxai.app.ui.screens.TransactionScreen
import com.sellerxai.app.ui.theme.SellerXAITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SellerXAITheme(darkTheme = false, dynamicColor = false) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    // color = MaterialTheme.colorScheme.background
                ) {
                    SellerXAIApp()
                }
            }
        }
    }
}

@Composable
fun SellerXAIApp() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController = navController)
        }
        composable("profile") {
            ProfileScreen(navController = navController)
        }
        composable("charts") {
            ChartScreen(navController = navController)
        }
        composable("transactions") {
            TransactionScreen(navController = navController)
        }
        composable("chat") {
            AIChatScreen(navController = navController)
        }
    }
}
