package com.example.monappmobile.ui.theme.screens


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.monappmobile.R


@Composable
fun DetailScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E0E0E))
    ) {


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
        }

        Image(
            painter = painterResource(id = R.drawable.image6),
            contentDescription = "Ocean Breeze",
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .padding(horizontal = 22.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Column(modifier = Modifier.padding(horizontal = 22.dp)) {

            Text(
                text = "Ocean Breeze",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "A refreshing fragrance that captures the essence of a coastal escape, where invigorating marine notes blend with subtle floral and woody undertones.",
                fontSize = 14.sp,
                color = Color(0xFFB5B5B5)
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Fragrance Notes",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Top", color = Color(0xFFB5B5B5), fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Sea Salt,\nCitrus\nZest", color = Color.White, fontSize = 14.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text("Heart", color = Color(0xFFB5B5B5), fontSize = 13.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Water Lily,\nJuniper", color = Color.White, fontSize = 14.sp)
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))


        Button(
            onClick = { navController.navigate("cart") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC94D)),
            shape = RoundedCornerShape(30.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp)
                .height(55.dp)
        ) {
            Text(text = "Add to Cart", color = Color.Black, fontSize = 16.sp)
        }
        BottomNavBar(navController)
    }
}