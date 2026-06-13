package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun CommunityFoodBankScreen(
    navController : NavController,
    viewModel     : CommunityViewModel
) {
    val donations by viewModel.donations.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // ── Header ────────────────────────────────────────────
        Text(
            text       = "🌍 Community Food Bank",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "Live donations from across the community — powered by Firebase Cloud ☁️",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // ── Live count badge ──────────────────────────────────
        Box(
            modifier = Modifier
                .background(Color(0xFFE6F1FB), RoundedCornerShape(50.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text       = "☁️ ${donations.size} community donation(s) live",
                color      = Color(0xFF0C447C),
                fontWeight = FontWeight.Bold,
                fontSize   = 13.sp
            )
        }

        // ── Empty state ───────────────────────────────────────
        if (donations.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 60.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🌐", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "No community donations yet", color = DeepBrown.copy(alpha = 0.4f), fontSize = 16.sp)
                    Text(text = "Be the first to share!",     color = DeepBrown.copy(alpha = 0.3f), fontSize = 13.sp)
                }
            }
        } else {

            // ── Donation cards ────────────────────────────────
            donations.forEach { item ->
                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors    = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier            = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Donor row
                        Row(
                            verticalAlignment     = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color(0xFF3B6D11), CircleShape)
                            ) {
                                Text(
                                    text  = item.donorName.firstOrNull()?.uppercase() ?: "?",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.donorName.ifEmpty { "Anonymous" }, color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                Text(
                                    text     = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()).format(Date(item.timestamp)),
                                    color    = DeepBrown.copy(alpha = 0.5f),
                                    fontSize = 11.sp
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFFEAF3DE), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(text = "☁️ Cloud", color = Color(0xFF3B6D11), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Divider(color = Color.LightGray.copy(alpha = 0.3f))

                        ProfileRow(label = "🍔 Food",     value = item.foodName)
                        ProfileRow(label = "📦 Quantity", value = item.quantity)
                        ProfileRow(label = "📍 Location", value = item.location)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ── Donate to community button ────────────────────────
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF0C447C), RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick   = { navController.navigate(NavRoutes.DONATE) },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(text = "+ Share to Community", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
            }
        }

        TextButton(
            onClick  = { navController.navigate(NavRoutes.HOME) },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "← Back to Home", color = DeepBrown.copy(alpha = 0.5f))
        }
    }
}