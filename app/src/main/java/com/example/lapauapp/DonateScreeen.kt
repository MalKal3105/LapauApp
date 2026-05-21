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

@Composable
fun DonateScreen(
    navController : NavController,
    viewModel     : FoodViewModel,
    donationViewModel : DonationViewModel
) {
    var foodName  by remember { mutableStateOf("") }
    var quantity  by remember { mutableStateOf("") }
    var location  by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Title
        Text(
            text       = "🤲 Donate Food",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "Fill in the details of the food you want to donate",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Food Name
        OutlinedTextField(
            value         = foodName,
            onValueChange = { foodName = it },
            label         = { Text("Food Name") },
            placeholder   = { Text("e.g. Nasi Lemak, Roti Canai") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Quantity
        OutlinedTextField(
            value         = quantity,
            onValueChange = { quantity = it },
            label         = { Text("Quantity / Portion") },
            placeholder   = { Text("e.g. 5 packets, 10 servings") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Pickup Location
        OutlinedTextField(
            value         = location,
            onValueChange = { location = it },
            label         = { Text("Pickup Location") },
            placeholder   = { Text("e.g. Masjid Tanah, Melaka") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Error message if fields empty
        if (showError) {
            Text(
                text     = "⚠️ Please fill in all fields before submitting.",
                color    = Color.Red,
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Submit button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick = {
                    if (foodName.isBlank() || quantity.isBlank() || location.isBlank()) {
                        showError = true
                    } else {
                        showError = false

                        // ── Save to Room database ─────────────────────────
                        donationViewModel.addDonation(
                            foodName = foodName,
                            quantity = quantity,
                            location = location
                        )

                        navController.navigate(NavRoutes.DONATION_LIST)
                    }
                },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "Submit Donation →",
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
                text  = "← Back",
                color = DeepBrown.copy(alpha = 0.5f)
            )
        }
    }
}