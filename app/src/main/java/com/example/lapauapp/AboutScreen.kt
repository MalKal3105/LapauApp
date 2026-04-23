package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun AboutScreen(
    navController : NavController,
    viewModel     : FoodViewModel
) {
    val user = viewModel.userData

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream2)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text       = "🌾 Profile Preview",
            color      = DeepBrown2,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )

        Text(
            text     = "Here is your saved information",
            color    = DeepBrown2.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // ── Card showing user data ────────────────────────────
        Card(
            modifier  = Modifier.fillMaxWidth(),
            shape     = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            colors    = CardDefaults.cardColors(containerColor = CardBg2)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ProfileRow(label = "👤 Name",         value = user.name.ifEmpty    { "Not set" })
                ProfileRow(label = "📍 Address",      value = user.alamat.ifEmpty { "Not set" })
                ProfileRow(label = "📞 Phone",        value = user.phone.ifEmpty   { "Not set" })
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // SDG info card
        Card(
            modifier  = Modifier.fillMaxWidth(),
            shape     = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors    = CardDefaults.cardColors(containerColor = Color(0xFFEAF3DE))
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text       = "🌱 About LapauApp",
                    color      = Color(0xFF3B6D11),
                    fontWeight = FontWeight.Bold,
                    fontSize   = 16.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text     = "LapauApp is built around UN SDG 2 — Zero Hunger. Every order you place feeds someone in need.",
                    color    = Color(0xFF3B6D11),
                    fontSize = 13.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Back to home button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(DeepBrown2, RoundedCornerShape(50.dp))
                .padding(vertical = 14.dp)
        ) {
            Button(
                onClick   = { navController.navigate(NavRoutes.HOME) },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "← Back to Home",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 16.sp
                )
            }
        }
    }
}

// ── Reusable row for profile info ─────────────────────────────
@Composable
fun ProfileRow(label: String, value: String) {
    Row(
        modifier             = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment    = Alignment.CenterVertically
    ) {
        Text(
            text       = label,
            color      = DeepBrown2.copy(alpha = 0.6f),
            fontSize   = 13.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text       = value,
            color      = DeepBrown2,
            fontSize   = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}