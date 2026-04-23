package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// ── Colour tokens (same as MainActivity) ─────────────────────
val Cream2      = Color(0xFFFFF8F0)
val WarmOrange2 = Color(0xFFFF6B35)
val DeepBrown2  = Color(0xFF2C1810)
val CardBg2     = Color(0xFFFFFFFF)

@Composable
fun ProfileScreen(
    navController : NavController,
    viewModel     : FoodViewModel
) {
    var name    by remember { mutableStateOf(viewModel.userData.name) }
    var alamat by remember { mutableStateOf(viewModel.userData.alamat) }
    var phone   by remember { mutableStateOf(viewModel.userData.phone) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream2)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Title
        Text(
            text       = "👤 My Profile",
            color      = DeepBrown2,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )

        Text(
            text     = "Fill in your details below",
            color    = DeepBrown2.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Name TextField
        OutlinedTextField(
            value         = name,
            onValueChange = { name = it },
            label         = { Text("Full Name") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange2,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange2
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Address TextField
        OutlinedTextField(
            value         = alamat,
            onValueChange = { alamat = it },
            label         = { Text("Address") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange2,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange2
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Phone TextField
        OutlinedTextField(
            value         = phone,
            onValueChange = { phone = it },
            label         = { Text("Phone Number") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange2,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange2
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Save button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(WarmOrange2, RoundedCornerShape(50.dp))
                .padding(vertical = 14.dp)
        ) {
            Button(
                onClick = {
                    viewModel.updateUserData(name, alamat, phone)
                    navController.navigate(NavRoutes.ABOUT)
                },
                colors  = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "Save & Preview →",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 16.sp
                )
            }
        }

        // Back button
        TextButton(
            onClick  = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text  = "← Back to Home",
                color = DeepBrown2.copy(alpha = 0.5f)
            )
        }
    }
}