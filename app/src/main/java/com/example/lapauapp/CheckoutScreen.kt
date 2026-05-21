package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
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

@Composable
fun CheckoutScreen(
    navController : NavController,
    viewModel     : FoodViewModel
) {
    val summary  = viewModel.orderSummary
    val user     = viewModel.userData
    var showSuccess by remember { mutableStateOf(false) }

    if (showSuccess) {
        // ── Success screen ────────────────────────────────────
        Box(
            modifier         = Modifier
                .fillMaxSize()
                .background(Cream),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier            = Modifier.padding(32.dp)
            ) {
                Text(text = "✅", fontSize = 72.sp)

                Text(
                    text       = "Order Placed!",
                    color      = DeepBrown,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 28.sp
                )

                Card(
                    modifier  = Modifier.fillMaxWidth(),
                    shape     = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(4.dp),
                    colors    = CardDefaults.cardColors(containerColor = Color(0xFFEAF3DE))
                ) {
                    Column(
                        modifier            = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(text = "🌾", fontSize = 32.sp)
                        Text(
                            text       = "RM ${String.format("%.2f", summary.donationAmount)} from your order has been donated to feed ${summary.mealsFromOrder} person(s) in need.",
                            color      = Color(0xFF3B6D11),
                            fontWeight = FontWeight.Bold,
                            fontSize   = 14.sp,
                            lineHeight = 22.sp
                        )
                        Text(
                            text     = "Thank you for fighting Zero Hunger! 🌱",
                            color    = Color(0xFF3B6D11),
                            fontSize = 13.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
                ) {
                    Button(
                        onClick   = {
                            viewModel.clearCart()
                            navController.navigate(NavRoutes.HOME) {
                                popUpTo(NavRoutes.HOME) { inclusive = true }
                            }
                        },
                        colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        elevation = ButtonDefaults.buttonElevation(0.dp),
                        modifier  = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "Back to Home", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                    }
                }
            }
        }

    } else {

        // ── Checkout screen ───────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(text = "🧾 Checkout", color = DeepBrown, fontWeight = FontWeight.ExtraBold, fontSize = 26.sp)

            // ── Delivery info ─────────────────────────────────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                colors    = CardDefaults.cardColors(containerColor = CardBg)
            ) {
                Column(
                    modifier            = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(text = "📍 Delivery Info", color = DeepBrown, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                    Divider()
                    ProfileRow(label = "Name",    value = user.name.ifEmpty    { "Not set — update profile" })
                    ProfileRow(label = "Address", value = user.alamat.ifEmpty  { "Not set — update profile" })
                    ProfileRow(label = "Phone",   value = user.phone.ifEmpty   { "Not set — update profile" })
                }
            }

            // ── Order items ───────────────────────────────────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                colors    = CardDefaults.cardColors(containerColor = CardBg)
            ) {
                Column(
                    modifier            = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(text = "🛒 Order Items", color = DeepBrown, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                    Divider()
                    viewModel.cartItems.forEach { item ->
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "${item.name} x${item.quantity}", color = DeepBrown, fontSize = 14.sp)
                            Text(text = "RM ${String.format("%.2f", item.totalPrice)}", color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                    }
                }
            }

            // ── Payment breakdown ─────────────────────────────
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                colors    = CardDefaults.cardColors(containerColor = CardBg)
            ) {
                Column(
                    modifier            = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(text = "💳 Payment Breakdown", color = DeepBrown, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                    Divider()
                    OrderRow(label = "Subtotal",          value = "RM ${String.format("%.2f", summary.subtotal)}")
                    OrderRow(
                        label = if (summary.isFreeDelivery) "Delivery 🎉 Free" else "Delivery (10%)",
                        value = if (summary.isFreeDelivery) "RM 0.00" else "RM ${String.format("%.2f", summary.deliveryFee)}",
                        color = if (summary.isFreeDelivery) Color(0xFF3B6D11) else DeepBrown
                    )
                    OrderRow(label = "Service Fee (6%)",  value = "RM ${String.format("%.2f", summary.serviceFee)}")
                    OrderRow(label = "SST (8%)",           value = "RM ${String.format("%.2f", summary.sstAmount)}")
                    Divider()

                    // Donation row
                    Row(
                        modifier              = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "🌱 Zero Hunger Donation (5%)", color = Color(0xFF3B6D11), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        Text(text = "RM ${String.format("%.2f", summary.donationAmount)}",     color = Color(0xFF3B6D11), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }

                    Divider()

                    Row(
                        modifier              = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = "Total",                                                                    color = DeepBrown,   fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                        Text(text = "RM ${String.format("%.2f", summary.totalAmount)}", color = WarmOrange, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                    }
                }
            }

            // ── SDG impact preview ────────────────────────────────────────
            val totalQuantity = viewModel.cartItems.sumOf { it.quantity }
            val itemsLeft     = OrderCalculator.ITEMS_PER_MEAL - (totalQuantity % OrderCalculator.ITEMS_PER_MEAL)

            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(2.dp),
                colors    = CardDefaults.cardColors(containerColor = Color(0xFFEAF3DE))
            ) {
                Column(
                    modifier            = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text       = "🌾 Your Impact",
                        color      = Color(0xFF3B6D11),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize   = 15.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    if (summary.mealsFromOrder > 0) {
                        Text(
                            text       = "✅ Your order funds ${summary.mealsFromOrder} meal(s) for someone in need!",
                            color      = Color(0xFF3B6D11),
                            fontSize   = 13.sp,
                            fontWeight = FontWeight.Bold,
                            lineHeight = 20.sp
                        )
                    } else {
                        Text(
                            text      = "🛒 Every 3 items = 1 meal for someone in need.",
                            color     = Color(0xFF3B6D11),
                            fontSize  = 13.sp,
                            lineHeight = 20.sp
                        )
                    }

                    // Progress towards next meal
                    val progressToNextMeal = (totalQuantity % OrderCalculator.ITEMS_PER_MEAL).toFloat() / OrderCalculator.ITEMS_PER_MEAL

                    Text(
                        text     = "Progress to next meal: ${totalQuantity % OrderCalculator.ITEMS_PER_MEAL} / ${OrderCalculator.ITEMS_PER_MEAL} items",
                        color    = Color(0xFF3B6D11).copy(alpha = 0.7f),
                        fontSize = 12.sp
                    )

                    // Progress bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .background(Color.White, RoundedCornerShape(50.dp))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressToNextMeal.coerceIn(0f, 1f))
                                .height(8.dp)
                                .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Place order button ────────────────────────────
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(WarmOrange, RoundedCornerShape(50.dp))
            ) {
                Button(
                    onClick   = { showSuccess = true },
                    colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    elevation = ButtonDefaults.buttonElevation(0.dp),
                    modifier  = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text       = "Place Order  RM ${String.format("%.2f", summary.totalAmount)} →",
                        color      = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize   = 16.sp
                    )
                }
            }

            TextButton(
                onClick  = { navController.popBackStack() },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(text = "← Back to Cart", color = DeepBrown.copy(alpha = 0.5f))
            }
        }
    }
}