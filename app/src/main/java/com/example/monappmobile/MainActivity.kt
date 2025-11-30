package com.example.monappmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.monappmobile.ui.theme.screens.CartScreen
import com.example.monappmobile.ui.theme.screens.DetailScreen
import com.example.monappmobile.ui.theme.screens.LoginScreen
import com.example.monappmobile.ui.theme.screens.ShopScreen
import com.example.monappmobile.ui.theme.screens.SignUpScreen
import com.example.monappmobile.ui.theme.screens.WelcomeScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                NavigationApp()
            }
        }
    }
}

@Composable
fun NavigationApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "welcome") {

        composable("welcome") {
            WelcomeScreen(
                onGetStartedClick = { navController.navigate("login") }
            )
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("signup") {
            SignUpScreen(navController)
        }
        composable("shop") {
            ShopScreen(navController)
        }
        composable("perfume_detail") {
            DetailScreen(navController)
        }
        composable("cart") {
            CartScreen(navController)
        }

    }
}

@Composable
fun CustomInputField(placeholder: String) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .background(Color(0xFF2A2A20), RoundedCornerShape(12.dp))
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(
            text = placeholder,
            fontSize = 15.sp,
            color = Color(0xFFADAD93)
        )
    }
}