package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class OnboardingPage(
    val emoji       : String,
    val title       : String,
    val description : String,
    val bgColor     : Color
)

@Composable
fun OnboardingScreen(navController: NavController) {

    val pages = listOf(
        OnboardingPage(
            emoji       = "🌍",
            title       = "Zero Hunger Crisis",
            description = "Malaysia wastes 17,000 tonnes of food daily while thousands go hungry. LapauCare bridges this gap.",
            bgColor     = Color(0xFF3B6D11)
        ),
        OnboardingPage(
            emoji       = "🛒",
            title       = "Order & Give Back",
            description = "Every food order you place automatically donates 5% to fund meals for those in need. Eat well, do good.",
            bgColor     = Color(0xFFFF6B35)
        ),
        OnboardingPage(
            emoji       = "🤲",
            title       = "Donate Surplus Food",
            description = "Have leftover food? List it on LapauCare so it reaches someone who needs it before it goes to waste.",
            bgColor     = Color(0xFF2C1810)
        ),
        OnboardingPage(
            emoji       = "📍",
            title       = "Find Food Aid",
            description = "Locate nearby food banks, community kitchens and aid centres. No one should go to bed hungry.",
            bgColor     = Color(0xFF1565C0)
        )
    )

    var currentPage by remember { mutableStateOf(0) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(pages[currentPage].bgColor)
    ) {
        Column(
            modifier            = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Skip button
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(NavRoutes.ONBOARDING) { inclusive = true }
                    }
                }) {
                    Text(text = "Skip", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                }
            }

            // Content
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(text = pages[currentPage].emoji, fontSize = 80.sp)

                Text(
                    text       = pages[currentPage].title,
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 28.sp,
                    textAlign  = TextAlign.Center
                )

                Text(
                    text      = pages[currentPage].description,
                    color     = Color.White.copy(alpha = 0.85f),
                    fontSize  = 16.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {

                // Page indicators
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    pages.forEachIndexed { index, _ ->
                        Box(
                            modifier = Modifier
                                .size(if (index == currentPage) 24.dp else 8.dp, 8.dp)
                                .background(
                                    color = if (index == currentPage) Color.White
                                    else Color.White.copy(alpha = 0.4f),
                                    shape = RoundedCornerShape(4.dp)
                                )
                        )
                    }
                }

                // Next / Get Started button
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, RoundedCornerShape(50.dp))
                        .padding(vertical = 16.dp)
                ) {
                    Button(
                        onClick = {
                            if (currentPage < pages.size - 1) {
                                currentPage++
                            } else {
                                navController.navigate(NavRoutes.HOME) {
                                    popUpTo(NavRoutes.ONBOARDING) { inclusive = true }
                                }
                            }
                        },
                        colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                        elevation = ButtonDefaults.buttonElevation(0.dp),
                        modifier  = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text       = if (currentPage < pages.size - 1) "Next →" else "🌾 Get Started",
                            color      = pages[currentPage].bgColor,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize   = 16.sp
                        )
                    }
                }
            }
        }
    }
}