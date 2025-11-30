package com.example.monappmobile.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
fun ShopScreen(navController: NavController) {


    var selectedPerfume: String? by remember { mutableStateOf(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0E0E0E))
            .padding(horizontal = 14.dp)
    ) {

        Spacer(modifier = Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }

            Text(
                text = "Perfumes",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            IconButton(onClick = { }) {
                Icon(
                    imageVector = Icons.Filled.FilterList,
                    contentDescription = "Filter",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Filter",
                color = Color(0xFFADAD93),
                fontSize = 15.sp
            )

            Icon(
                imageVector = Icons.Filled.FilterList,
                contentDescription = "Filter Icon",
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {

            item {
                ShopItem(
                    title = "Midnight Bloom",
                    notes = "Jasmine, Sandalwood, Musk",
                    price = "120 DH",
                    image = R.drawable.image1,
                    isNew = true,
                    onClick = { selectedPerfume = "Midnight Bloom" }
                )
            }

            item {
                ShopItem(
                    title = "Velvet Dusk",
                    notes = "Rose, Amber, Vanilla",
                    price = "110 DH",
                    image = R.drawable.image2,
                    isNew = false,
                    onClick = { selectedPerfume = "Velvet Dusk" }
                )
            }

            item {
                ShopItem(
                    title = "Citrus Burst",
                    notes = "Lemon, Bergamot, Orange",
                    price = "95 DH",
                    image = R.drawable.image3,
                    isNew = false,
                    onClick = { selectedPerfume = "Citrus Burst" }
                )
            }

            item {
                ShopItem(
                    title = "Ocean Breeze",
                    notes = "Sea Salt, Lavender, Cedarwood",
                    price = "105 DH",
                    image = R.drawable.image4,
                    isNew = false,
                    onClick = { navController.navigate("perfume_detail") }
                )
            }

            item {
                ShopItem(
                    title = "Spiced Woods",
                    notes = "Cinnamon, Clove, Patchouli",
                    price = "115 DH",
                    image = R.drawable.image5,
                    isNew = false,
                    onClick = { selectedPerfume = "Spiced Woods" }
                )
            }
        }

        BottomNavBar(navController)
    }
}

@Composable
fun ShopItem(
    title: String,
    notes: String,
    price: String,
    image: Int,
    isNew: Boolean,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp)
    ) {

        Column(modifier = Modifier.weight(1f)) {

            if (isNew) {
                Text(
                    text = "New",
                    fontSize = 13.sp,
                    color = Color(0xFFADAD93)
                )
            }

            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Text(
                text = notes,
                fontSize = 13.sp,
                color = Color(0xFFADAD93)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .background(Color(0xFF2A2A20), RoundedCornerShape(10.dp))
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Text(text = price, color = Color.White, fontSize = 13.sp)
            }
        }

        Spacer(modifier = Modifier.width(18.dp))

        Image(
            painter = painterResource(id = image),
            contentDescription = title,
            modifier = Modifier.size(120.dp)
        )
    }
}

