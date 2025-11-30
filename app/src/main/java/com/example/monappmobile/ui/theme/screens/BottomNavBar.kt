package com.example.monappmobile.ui.theme.screens


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun BottomNavBar(navController: NavController) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1A1A14))
            .padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.Home, contentDescription = "Home", tint = Color(0xFFADAD93))
            Text("Home", color = Color(0xFFADAD93), fontSize = 13.sp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.Search, contentDescription = "Shop", tint = Color.White)
            Text("Shop", color = Color.White, fontSize = 13.sp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart", tint = Color(0xFFADAD93))
            Text("Cart", color = Color(0xFFADAD93), fontSize = 13.sp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Filled.Person, contentDescription = "Profile", tint = Color(0xFFADAD93))
            Text("Profile", color = Color(0xFFADAD93), fontSize = 13.sp)
        }
    }
}