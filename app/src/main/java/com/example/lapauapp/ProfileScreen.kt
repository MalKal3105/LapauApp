package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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

@Composable
fun ProfileScreen(
    navController : NavController,
    viewModel     : FoodViewModel
) {
    var name         by remember { mutableStateOf(viewModel.userData.name) }
    var alamat       by remember { mutableStateOf(viewModel.userData.alamat) }
    var phone        by remember { mutableStateOf(viewModel.userData.phone) }
    var selectedRole by remember { mutableStateOf(viewModel.userData.role) }

    val roles = listOf(
        "🍽️ I want to order food",
        "🤲 I want to donate food",
        "🆘 I need food assistance"
    )

    // ── Everything inside ONE Column ──────────────────────────
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // ── Title ─────────────────────────────────────────────
        Text(
            text       = "👤 My Profile",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "Fill in your details below",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        // ── Name ──────────────────────────────────────────────
        OutlinedTextField(
            value         = name,
            onValueChange = { name = it },
            label         = { Text("Full Name") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // ── Alamat ────────────────────────────────────────────
        OutlinedTextField(
            value         = alamat,
            onValueChange = { alamat = it },
            label         = { Text("Alamat") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // ── Phone ─────────────────────────────────────────────
        OutlinedTextField(
            value         = phone,
            onValueChange = { phone = it },
            label         = { Text("Phone Number") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(4.dp))

        // ── Role selection ────────────────────────────────────
        Text(
            text       = "I am here to:",
            color      = DeepBrown,
            fontWeight = FontWeight.Bold,
            fontSize   = 14.sp
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            roles.forEach { role ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = if (selectedRole == role) WarmOrange.copy(alpha = 0.1f)
                            else Color.LightGray.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .clickable { selectedRole = role }
                        .padding(12.dp),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Radio circle
                    Box(
                        modifier = Modifier
                            .size(20.dp)
                            .background(
                                color = if (selectedRole == role) WarmOrange
                                else Color.LightGray,
                                shape = CircleShape
                            )
                    )
                    Text(
                        text       = role,
                        color      = if (selectedRole == role) WarmOrange else DeepBrown,
                        fontWeight = if (selectedRole == role) FontWeight.Bold
                        else FontWeight.Normal,
                        fontSize   = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // ── Save button ───────────────────────────────────────
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(WarmOrange, RoundedCornerShape(50.dp))
                .padding(vertical = 14.dp)
        ) {
            Button(
                onClick = {
                    viewModel.updateUserData(name, alamat, phone, selectedRole)
                    navController.navigate(NavRoutes.ABOUT)
                },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "Save & Preview →",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 16.sp
                )
            }
        }

        // ── Back button ───────────────────────────────────────
        TextButton(
            onClick  = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text  = "← Back to Home",
                color = DeepBrown.copy(alpha = 0.5f)
            )
        }
    }
}