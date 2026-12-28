package com.aaspaas.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF18181B)
private val Purple = Color(0xFF7047EB)
private val Canvas = Color(0xFFF8F8FA)
private val Muted = Color(0xFF85858D)
private val Green = Color(0xFF168653)

@Composable
fun HomeScreen() {
    var search by remember { mutableStateOf("") }
    var openNow by remember { mutableStateOf(false) }

    val categories = listOf(
        "🛒 Grocery",
        "💊 Medical",
        "👕 Fashion",
        "💇 Salon",
        "🍔 Food",
        "🔧 Repair"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Canvas)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            "AASPAAS",
            fontSize = 27.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Ink
        )

        Text(
            "Everything you need, nearby.",
            color = Muted,
            fontSize = 14.sp
        )

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Search shops and services...")
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(Modifier.height(22.dp))

        Text(
            "Explore Categories",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Ink
        )

        Spacer(Modifier.height(14.dp))

        categories.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                pair.forEach { category ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .padding(bottom = 10.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Text(
                            category,
                            modifier = Modifier.padding(18.dp),
                            fontWeight = FontWeight.SemiBold,
                            color = Ink
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Nearby Shops",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            FilterChip(
                selected = openNow,
                onClick = { openNow = !openNow },
                label = { Text("Open Now") }
            )
        }

        Spacer(Modifier.height(12.dp))

        ShopCard(
            name = "Fresh Mart",
            category = "Grocery Store",
            status = "Open Now"
        )

        ShopCard(
            name = "City Medical",
            category = "Medical Store",
            status = "Open Now"
        )

        ShopCard(
            name = "Style Studio",
            category = "Fashion Store",
            status = "Open Now"
        )

        Spacer(Modifier.height(20.dp))

        Text(
            "Discover your neighbourhood.",
            color = Purple,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
    }
}

@Composable
fun ShopCard(
    name: String,
    category: String,
    status: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )

            Spacer(Modifier.height(5.dp))

            Text(
                category,
                color = Muted,
                fontSize = 14.sp
            )

            Spacer(Modifier.height(10.dp))

            Text(
                "● $status",
                color = Green,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
