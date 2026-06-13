package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import java.text.SimpleDateFormat
import java.util.*
import java.util.concurrent.TimeUnit

@Composable
fun MyFridgeScreen(
    navController : NavController,
    viewModel     : FridgeViewModel
) {
    val items by viewModel.items.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(text = "🧊 My Fridge",       color = DeepBrown, fontWeight = FontWeight.ExtraBold, fontSize = 26.sp)
        Text(
            text     = "Track items in your fridge — saved locally with Room",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .background(Color(0xFFEAF3DE), RoundedCornerShape(50.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text       = "🌾 ${items.size} item(s) in fridge",
                color      = Color(0xFF3B6D11),
                fontWeight = FontWeight.Bold,
                fontSize   = 13.sp
            )
        }

        if (items.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth().padding(vertical = 60.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🧊", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "Your fridge is empty",          color = DeepBrown.copy(alpha = 0.4f), fontSize = 16.sp)
                    Text(text = "Scan a barcode to add items!",  color = DeepBrown.copy(alpha = 0.3f), fontSize = 13.sp)
                }
            }
        } else {

            items.forEach { item ->
                val daysInFridge = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - item.addedAt).toInt()
                val daysLeft     = item.expiryDays - daysInFridge
                val isExpiring   = daysLeft <= 2

                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    colors    = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(
                        modifier              = Modifier.padding(12.dp),
                        verticalAlignment     = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Image
                        if (item.imageUrl.isNotBlank()) {
                            AsyncImage(
                                model              = item.imageUrl,
                                contentDescription = item.productName,
                                contentScale       = ContentScale.Crop,
                                modifier = Modifier
                                    .size(80.dp)
                                    .background(Cream, RoundedCornerShape(12.dp))
                            )
                        } else {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(80.dp)
                                    .background(Cream, RoundedCornerShape(12.dp))
                            ) {
                                Text(text = "🍔", fontSize = 32.sp)
                            }
                        }

                        // Info
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text       = item.productName,
                                color      = DeepBrown,
                                fontWeight = FontWeight.Bold,
                                fontSize   = 14.sp,
                                maxLines   = 2
                            )
                            if (item.brand.isNotBlank()) {
                                Text(text = item.brand, color = DeepBrown.copy(alpha = 0.5f), fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.height(4.dp))

                            // Expiry badge
                            Box(
                                modifier = Modifier
                                    .background(
                                        color = if (isExpiring) Color(0xFFFFEEEE) else Color(0xFFEAF3DE),
                                        shape = RoundedCornerShape(8.dp)
                                    )
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text       = when {
                                        daysLeft < 0   -> "⚠️ Expired ${-daysLeft}d ago"
                                        daysLeft == 0  -> "⚠️ Expires today"
                                        isExpiring     -> "⚠️ ${daysLeft}d left"
                                        else           -> "✓ ${daysLeft}d left"
                                    },
                                    color      = if (isExpiring) Color.Red else Color(0xFF3B6D11),
                                    fontSize   = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Delete button
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(32.dp)
                                .background(TagRed.copy(alpha = 0.1f), CircleShape)
                                .clickable { viewModel.deleteFromFridge(item) }
                        ) {
                            Text(text = "✕", color = TagRed, fontSize = 14.sp)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(WarmOrange, RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick   = { navController.navigate(NavRoutes.FOOD_DETAIL) },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(text = "📷 Scan New Item", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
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