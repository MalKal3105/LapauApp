package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.lapauapp.data.FridgeItem

@Composable
fun FoodDetailScreen(
    navController   : NavController,
    viewModel       : FoodProductViewModel,
    fridgeViewModel : FridgeViewModel
) {
    var manualBarcode by remember { mutableStateOf("") }
    var showSuccess   by remember { mutableStateOf(false) }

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
            text       = "🔍 Food Product Lookup",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "Enter a barcode to fetch product info from OpenFoodFacts",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        // ── Scan button ───────────────────────────────────────
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(DeepBrown, RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick   = { navController.navigate(NavRoutes.BARCODE_SCANNER) },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth()
            ) {
                Text(
                    text       = "📷 Scan Barcode with Camera",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 16.sp
                )
            }
        }

        Text(
            text     = "— or enter manually —",
            color    = DeepBrown.copy(alpha = 0.4f),
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        // ── Barcode input ─────────────────────────────────────
        OutlinedTextField(
            value         = manualBarcode,
            onValueChange = {
                manualBarcode = it
                showSuccess   = false
            },
            label         = { Text("Barcode (e.g. 3017620422003)") },
            placeholder   = { Text("Try: 3017620422003 (Nutella)") },
            singleLine    = true,
            shape         = RoundedCornerShape(12.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // ── Fetch button ──────────────────────────────────────
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(WarmOrange, RoundedCornerShape(50.dp))
        ) {
            Button(
                onClick = {
                    if (manualBarcode.isNotBlank()) {
                        viewModel.fetchProduct(manualBarcode.trim())
                        showSuccess = false
                    }
                },
                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                elevation = ButtonDefaults.buttonElevation(0.dp),
                modifier  = Modifier.fillMaxWidth(),
                enabled   = !viewModel.isLoading
            ) {
                Text(
                    text       = if (viewModel.isLoading) "Fetching..." else "🔎 Fetch Product",
                    color      = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize   = 16.sp
                )
            }
        }

        // ── Loading state ─────────────────────────────────────
        if (viewModel.isLoading) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.fillMaxWidth().padding(20.dp)
            ) {
                CircularProgressIndicator(color = WarmOrange)
            }
        }

        // ── Error state ───────────────────────────────────────
        viewModel.errorMessage?.let { error ->
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(12.dp),
                colors    = CardDefaults.cardColors(containerColor = Color(0xFFFCEBEB))
            ) {
                Text(
                    text     = "⚠️ $error",
                    color    = Color(0xFFA32D2D),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // ── Product display ───────────────────────────────────
        viewModel.fetchedProduct?.let { product ->
            Card(
                modifier  = Modifier.fillMaxWidth(),
                shape     = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors    = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier            = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // Product image
                    product.image_url?.let { url ->
                        AsyncImage(
                            model              = url,
                            contentDescription = product.product_name,
                            contentScale       = ContentScale.Fit,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .background(Cream, RoundedCornerShape(12.dp))
                        )
                    }

                    Text(
                        text       = product.product_name ?: "Unknown Product",
                        color      = DeepBrown,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize   = 20.sp
                    )

                    ProfileRow(label = "🏷️ Brand",     value = product.brands           ?: "Unknown")
                    ProfileRow(label = "📦 Quantity",   value = product.quantity         ?: "N/A")
                    ProfileRow(label = "🍽️ Category",   value = product.categories?.take(40) ?: "N/A")
                    ProfileRow(label = "🅰️ Nutriscore", value = product.nutriscore_grade?.uppercase() ?: "Not rated")

                    if (!product.ingredients_text.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text       = "📝 Ingredients",
                            color      = DeepBrown,
                            fontWeight = FontWeight.Bold,
                            fontSize   = 14.sp
                        )
                        Text(
                            text     = product.ingredients_text.take(200) + "...",
                            color    = DeepBrown.copy(alpha = 0.7f),
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // ── Add to Fridge button (now works) ──────
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
                    ) {
                        Button(
                            onClick = {
                                fridgeViewModel.addToFridge(
                                    FridgeItem(
                                        barcode     = manualBarcode.trim(),
                                        productName = product.product_name ?: "Unknown Product",
                                        brand       = product.brands ?: "",
                                        imageUrl    = product.image_url ?: "",
                                        category    = product.categories?.take(50) ?: "",
                                        nutriscore  = product.nutriscore_grade?.uppercase() ?: ""
                                    )
                                )
                                showSuccess = true
                            },
                            colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            elevation = ButtonDefaults.buttonElevation(0.dp),
                            modifier  = Modifier.fillMaxWidth(),
                            enabled   = !showSuccess
                        ) {
                            Text(
                                text       = if (showSuccess) "✅ Added to Fridge!" else "+ Add to My Fridge",
                                color      = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize   = 15.sp
                            )
                        }
                    }

                    // ── View My Fridge button (after success) ─
                    if (showSuccess) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFEAF3DE), RoundedCornerShape(50.dp))
                        ) {
                            Button(
                                onClick   = { navController.navigate(NavRoutes.MY_FRIDGE) },
                                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                elevation = ButtonDefaults.buttonElevation(0.dp),
                                modifier  = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text       = "🧊 View My Fridge",
                                    color      = Color(0xFF3B6D11),
                                    fontWeight = FontWeight.Bold,
                                    fontSize   = 15.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        TextButton(
            onClick  = { navController.popBackStack() },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(text = "← Back", color = DeepBrown.copy(alpha = 0.5f))
        }
    }
}