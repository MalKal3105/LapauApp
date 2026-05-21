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
fun ImpactCalculatorScreen(
    navController : NavController,
    viewModel     : FoodViewModel
) {
    var peopleInput  by remember { mutableStateOf("") }
    var daysInput    by remember { mutableStateOf("") }
    var showResult   by remember { mutableStateOf(false) }
    var showError    by remember { mutableStateOf(false) }

    // ── Calculation results ───────────────────────────────────
    val people       = peopleInput.toIntOrNull() ?: 0
    val days         = daysInput.toIntOrNull() ?: 0
    val mealsNeeded  = people * days * 3        // 3 meals per day
    val costEstimate = mealsNeeded * 8          // RM8 per meal average
    val donationsNeeded = (mealsNeeded / 5)     // 1 donation feeds ~5 people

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
            text       = "🧮 Impact Calculator",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "Calculate how much food is needed to feed your community",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Number of people input
        OutlinedTextField(
            value         = peopleInput,
            onValueChange = {
                peopleInput = it
                showResult  = false
            },
            label         = { Text("Number of People") },
            placeholder   = { Text("e.g. 50") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Number of days input
        OutlinedTextField(
            value         = daysInput,
            onValueChange = {
                daysInput  = it
                showResult = false
            },
            label         = { Text("Number of Days") },
            placeholder   = { Text("e.g. 7") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // Error message
        if (showError) {
            Text(
                text     = "⚠️ Please enter valid numbers in both fields.",
                color    = Color.Red,
                fontSize = 13.sp
            )
        }

        // Calculate button
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(WarmOrange, RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick = {
                    if (peopleInput.isBlank() || daysInput.isBlank()
                        || peopleInput.toIntOrNull() == null
                        || daysInput.toIntOrNull() == null
                    ) {
                        showError  = true
                        showResult = false
                    } else {
                        showError  = false
                        showResult = true
                    }
                },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "Calculate 🧮",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 16.sp
                )
            }
        }

        // ── Result section ────────────────────────────────────
        if (showResult) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text       = "📊 Results",
                color      = DeepBrown,
                fontWeight = FontWeight.ExtraBold,
                fontSize   = 18.sp
            )

            // Result cards
            ResultCard(
                emoji = "🍽️",
                label = "Total Meals Needed",
                value = "$mealsNeeded meals",
                color = Color.White
            )
            ResultCard(
                emoji = "💰",
                label = "Estimated Cost",
                value = "RM $costEstimate",
                color = Color.White
            )
            ResultCard(
                emoji = "🤲",
                label = "Donations Needed",
                value = "$donationsNeeded donations",
                color = Color.White
            )
            ResultCard(
                emoji = "✅",
                label = "Donations Submitted",
                value = "${viewModel.donationItems.size} donations",
                color = Color(0xFFEAF3DE)
            )

            // Progress towards goal
            val donationProgress = if (donationsNeeded > 0)
                viewModel.donationItems.size.toFloat() / donationsNeeded
            else 0f

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFEAF3DE), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text       = "🌾 Donation Progress",
                    color      = Color(0xFF3B6D11),
                    fontWeight = FontWeight.Bold,
                    fontSize   = 14.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .background(Color.White, RoundedCornerShape(50.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(donationProgress.coerceIn(0f, 1f))
                            .height(12.dp)
                            .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text     = "${viewModel.donationItems.size} of $donationsNeeded donations completed",
                    color    = Color(0xFF3B6D11),
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Go donate button
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
            ) {
                Button(
                    onClick   = { navController.navigate(NavRoutes.DONATE) },
                    colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    elevation = ButtonDefaults.buttonElevation(0.dp),
                    modifier  = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text       = "🤲 Donate Now",
                        color      = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize   = 15.sp
                    )
                }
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

// ── Reusable result card ──────────────────────────────────────
@Composable
fun ResultCard(
    emoji : String,
    label : String,
    value : String,
    color : Color
) {
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors    = CardDefaults.cardColors(containerColor = color)
    ) {
        Row(
            modifier              = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(text = emoji, fontSize = 22.sp)
                Text(
                    text     = label,
                    color    = DeepBrown.copy(alpha = 0.6f),
                    fontSize = 13.sp
                )
            }
            Text(
                text       = value,
                color      = DeepBrown,
                fontWeight = FontWeight.ExtraBold,
                fontSize   = 14.sp
            )
        }
    }
}