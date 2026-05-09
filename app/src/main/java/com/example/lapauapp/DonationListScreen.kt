package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
fun DonationListScreen(
    navController : NavController,
    viewModel     : FoodViewModel
) {
    val donations = viewModel.donationItems

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Title
        Text(
            text       = "📋 Donation List",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "All food donations submitted by the community",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Empty state
        if (donations.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 60.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🍽️", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text     = "No donations yet",
                        color    = DeepBrown.copy(alpha = 0.4f),
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text     = "Be the first to donate!",
                        color    = DeepBrown.copy(alpha = 0.3f),
                        fontSize = 13.sp
                    )
                }
            }
        } else {

            // Donation count badge
            Box(
                modifier = Modifier
                    .background(Color(0xFFEAF3DE), RoundedCornerShape(50.dp))
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Text(
                    text       = "🌾 ${donations.size} donation(s) submitted",
                    color      = Color(0xFF3B6D11),
                    fontWeight = FontWeight.Bold,
                    fontSize   = 13.sp
                )
            }

            // Donation cards
            donations.forEachIndexed { index, item ->
                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors    = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Donation number
                        Text(
                            text       = "Donation #${index + 1}",
                            color      = WarmOrange,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize   = 13.sp
                        )

                        // Food name
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "🍔 Food",     color = DeepBrown.copy(alpha = 0.5f), fontSize = 13.sp)
                            Text(text = item.foodName, color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }

                        // Quantity
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "📦 Quantity", color = DeepBrown.copy(alpha = 0.5f), fontSize = 13.sp)
                            Text(text = item.quantity, color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }

                        // Location
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "📍 Location", color = DeepBrown.copy(alpha = 0.5f), fontSize = 13.sp)
                            Text(text = item.location, color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Add more donation button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(WarmOrange, RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick   = { navController.navigate(NavRoutes.DONATE) },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "+ Add Another Donation",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 15.sp
                )
            }
        }

        // Back to home
        TextButton(
            onClick  = { navController.navigate(NavRoutes.HOME) },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text  = "← Back to Home",
                color = DeepBrown.copy(alpha = 0.5f)
            )
        }
    }
}