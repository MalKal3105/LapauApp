package com.example.lapauapp

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {

    var visible by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue    = if (visible) 1f else 0f,
        animationSpec  = tween(durationMillis = 1000),
        label          = "splash_alpha"
    )

    LaunchedEffect(Unit) {
        visible = true
        delay(2500)
        navController.navigate(NavRoutes.ONBOARDING) {
            popUpTo(NavRoutes.SPLASH) { inclusive = true }
        }
    }

    Box(
        modifier         = Modifier
            .fillMaxSize()
            .background(Color(0xFF3B6D11)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier            = Modifier.alpha(alpha)
        ) {
            Text(text = "🌾", fontSize = 72.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text       = "LapauCare",
                color      = Color.White,
                fontWeight = FontWeight.ExtraBold,
                fontSize   = 36.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text     = "Order Food. Feed Communities.",
                color    = Color.White.copy(alpha = 0.8f),
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text     = "UN SDG 2 — Zero Hunger",
                color    = Color(0xFF8BC34A),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}