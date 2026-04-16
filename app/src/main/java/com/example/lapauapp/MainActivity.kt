package com.example.lapauapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lapauapp.ui.theme.LapauAppTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.foundation.clickable
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.foundation.border
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically


// ── Colour tokens ──────────────────────────────────────────────
val Cream     = Color(0xFFFFF8F0)
val WarmOrange  = Color(0xFFFF6B35)
val DeepBrown   = Color(0xFF2C1810)
val CardBg      = Color(0xFFFFF8F0)
val StarYellow  = Color(0xFFFFB800)
val TagRed      = Color(0xFFE53935)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LapauAppTheme {
                FoodHomeScreen()
            }
        }
    }
}

// ── Screen ─────────────────────────────────────────────────────
@Composable
fun FoodHomeScreen() {

    // ── State Management ──────────────────────────────────────
    var searchQuery      by remember { mutableStateOf("") }
    var menuExpanded     by remember { mutableStateOf(false) }
    var showCartModal    by remember { mutableStateOf(false) }
    var cartItems        by remember { mutableStateOf(listOf<String>()) }
    var mealsDonated     by remember { mutableStateOf(0) }
    var selectedCategory by remember { mutableStateOf("All") }

    // ── Food data ─────────────────────────────────────────────
    val allFoods = listOf(
        listOf("Burger Kebabom", "15 Min", "RM 12", R.drawable.burger1, "🍔 Burger"),
        listOf("Double Onion",   "20 Min", "RM 14", R.drawable.burger2, "🍔 Burger"),
        listOf("Cheesy Crunch",  "10 Min", "RM 10", R.drawable.burger3, "🍔 Burger"),
        listOf("Pepperoni",      "20 Min", "RM 15", R.drawable.pizza1,  "🍕 Pizza"),
        listOf("Margherita",     "15 Min", "RM 13", R.drawable.pizza2,  "🍕 Pizza"),
        listOf("Choc Lava",      "10 Min", "RM 8",  R.drawable.desert2, "🍰 Dessert"),
        listOf("Ice Cream",      "5 Min",  "RM 6",  R.drawable.icecream1, "🍰 Dessert"),
        listOf("Lemon Tea",      "5 Min",  "RM 5",  R.drawable.drink1,  "🥤 Drink"),
        listOf("Mango Juice",    "5 Min",  "RM 6",  R.drawable.drink3,  "🥤 Drink"),
    )

    // ── Filter by category AND search ─────────────────────────
    val filteredFoods = allFoods.filter { food ->
        val name     = food[0] as String
        val category = food[4] as String
        val matchesCategory = selectedCategory == "All" || category == selectedCategory
        val matchesSearch   = name.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    val categories = listOf("All", "🍕 Pizza", "🍰 Dessert", "🥤 Drink", "🍔 Burger")

    val goal     = 100
    val progress = mealsDonated.toFloat() / goal

    // Root Box
    Box(modifier = Modifier.fillMaxSize()) {

        //  Main screen
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Cream)
                .verticalScroll(rememberScrollState())
        ) {

            // ── Green donation banner ─────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF3B6D11))
                    .padding(vertical = 12.dp, horizontal = 20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "🌾 ", fontSize = 18.sp)
                    Text(
                        text = "Community meals donated: ",
                        color = Color.White,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "$mealsDonated",
                        color = Color(0xFFFAC775),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 16.sp
                    )
                }
            }

            // ── Progress bar ──────────────────────────────────
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "🎯 Monthly Goal",
                        color = DeepBrown,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "$mealsDonated / $goal meals",
                        color = WarmOrange,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .background(Color(0xFFEAF3DE), RoundedCornerShape(50.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress.coerceIn(0f, 1f))
                            .height(10.dp)
                            .background(Color(0xFF3B6D11), RoundedCornerShape(50.dp))
                    )
                }
            }

            // Hero
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.bg),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, DeepBrown.copy(alpha = 0.75f))
                            )
                        )
                )

                // Hamburger menu (top start)
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = Color.White.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { menuExpanded = !menuExpanded }
                    ) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            repeat(3) {
                                Box(
                                    modifier = Modifier
                                        .width(18.dp)
                                        .height(2.dp)
                                        .background(Color.White, RoundedCornerShape(2.dp))
                                )
                            }
                        }
                    }
                    DropdownMenu(
                        expanded = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                        modifier = Modifier.background(CardBg)
                    ) {
                        DropdownMenuItem(
                            text = { Text("Donate Food",        color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Food Aid Locations", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Profile",            color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Terms & Conditions", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Privacy Policy",     color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false }
                        )
                        DropdownMenuItem(
                            text = { Text("Sign Up / Login",    color = WarmOrange, fontWeight = FontWeight.Bold, fontSize = 14.sp) },
                            onClick = { menuExpanded = false }
                        )
                    }
                }

                // Cart button (top end)
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(
                                color = Color.White.copy(alpha = 0.2f),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { showCartModal = true }
                    ) {
                        Text(text = "🛒", fontSize = 18.sp)
                    }
                    if (cartItems.isNotEmpty()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(16.dp)
                                .background(WarmOrange, CircleShape)
                                .align(Alignment.TopEnd)
                        ) {
                            Text(
                                text = cartItems.size.toString(),
                                color = Color.White,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Hero text
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(20.dp)
                ) {
                    Text(
                        text = "Hi Lapau Squad!",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 26.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Order food, feed a community.",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Search TextField ──────────────────────────────
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        text = "Search food...",
                        color = DeepBrown.copy(alpha = 0.4f),
                        fontSize = 14.sp
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(50.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor   = CardBg,
                    unfocusedContainerColor = CardBg,
                    focusedIndicatorColor   = WarmOrange,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor             = WarmOrange
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ── Section label ─────────────────────────────────
            Text(
                text = "SELECT YOUR FOOD",
                color = DeepBrown,
                fontWeight = FontWeight.Black,
                fontSize = 13.sp,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ── Category chips ────────────────────────────────
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 15.dp),
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                categories.forEach { label ->
                    CategoryChip(
                        label      = label,
                        isSelected = selectedCategory == label,
                        onClick    = { selectedCategory = label }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Popular picks ─────────────────────────────────
            Text(
                text = "Popular Picks",
                color = DeepBrown,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ── Food cards ────────────────────────────────────
            if (filteredFoods.isEmpty()) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(40.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "🍽️", fontSize = 40.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "No food found for \"$searchQuery\"",
                            color = DeepBrown.copy(alpha = 0.5f),
                            fontSize = 14.sp
                        )
                    }
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.padding(horizontal = 20.dp)
                ) {
                    filteredFoods.forEach { food ->
                        FoodCard(
                            foodName    = food[0] as String,
                            cookTime    = food[1] as String,
                            price       = food[2] as String,
                            imageRes    = food[3] as Int,
                            onAddToCart = {
                                cartItems    = cartItems + (food[0] as String)
                                mealsDonated++
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

        } // end Column

        // ── Cart Modal ────────────────────────────────────────
        if (showCartModal) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.5f))
                    .clickable { showCartModal = false },
                contentAlignment = Alignment.BottomCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardBg, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                        .padding(24.dp)
                        .clickable(enabled = false) {}
                ) {
                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .height(4.dp)
                            .background(Color.LightGray, RoundedCornerShape(2.dp))
                            .align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🛒 My Cart",
                            color = DeepBrown,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp
                        )
                        Text(
                            text = "${cartItems.size} item(s)",
                            color = WarmOrange,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (cartItems.isEmpty()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "🍽️", fontSize = 40.sp)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Your cart is empty",
                                    color = DeepBrown.copy(alpha = 0.4f),
                                    fontSize = 14.sp
                                )
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            cartItems.forEachIndexed { index, item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Cream, RoundedCornerShape(12.dp))
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Text(text = "🍔", fontSize = 20.sp)
                                        Text(
                                            text = item,
                                            color = DeepBrown,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 14.sp
                                        )
                                    }
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .size(28.dp)
                                            .background(TagRed.copy(alpha = 0.1f), CircleShape)
                                            .clickable {
                                                cartItems = cartItems.toMutableList().also {
                                                    it.removeAt(index)
                                                }
                                                if (mealsDonated > 0) mealsDonated--
                                            }
                                    ) {
                                        Text(text = "✕", color = TagRed, fontSize = 12.sp)
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFEAF3DE), RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = "🌱 Your order will feed ${cartItems.size} person(s) in need. Thank you!",
                                color = Color(0xFF3B6D11),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(WarmOrange, RoundedCornerShape(50.dp))
                                .clickable { showCartModal = false }
                                .padding(vertical = 14.dp)
                        ) {
                            Text(
                                text = "Checkout  →",
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

    } 
}

// Category Chip
@Composable
fun CategoryChip(
    label      : String,
    isSelected : Boolean = false,
    onClick    : () -> Unit = {}
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .background(
                color = if (isSelected) WarmOrange else WarmOrange.copy(alpha = 0.12f),
                shape = RoundedCornerShape(50.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 18.dp, vertical = 10.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) Color.White else WarmOrange,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

// ── Food Card ──────────────────────────────────────────────────
@Composable
fun FoodCard(
    foodName   : String,
    cookTime   : String,
    price      : String,
    imageRes   : Int,
    onAddToCart: () -> Unit = {}
) {
    // expanded state for animation
    var expanded by remember { mutableStateOf(false) }

    // Card wrapping
    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors    = CardDefaults.cardColors(containerColor = CardBg),
        onClick   = { expanded = !expanded }
    ) {
        Column {
            // Food image
            Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                Image(
                    painter        = painterResource(id = imageRes),
                    contentDescription = foodName,
                    contentScale   = ContentScale.Crop,
                    modifier       = Modifier.fillMaxSize()
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(WarmOrange, shape = RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text       = price,
                        color      = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize   = 14.sp
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier             = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment    = Alignment.CenterVertically
                ) {
                    Text(
                        text       = foodName,
                        color      = DeepBrown,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 17.sp
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        repeat(4) { Text(text = "★", color = StarYellow, fontSize = 14.sp) }
                        Text(text = "★", color = Color.LightGray, fontSize = 14.sp)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier             = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment    = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment     = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(modifier = Modifier.size(10.dp).background(TagRed, CircleShape))
                        Text(
                            text  = cookTime,
                            color = DeepBrown.copy(alpha = 0.6f),
                            fontSize = 13.sp
                        )
                    }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(DeepBrown, shape = RoundedCornerShape(50.dp))
                            .clickable { onAddToCart() }
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text       = "+ Add to Cart",
                            color      = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize   = 13.sp
                        )
                    }
                }

                // Expandable section
                if (expanded) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFEAF3DE), RoundedCornerShape(10.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text       = "🌱 Every order feeds 1 person in need",
                            color      = Color(0xFF3B6D11),
                            fontSize   = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text     = "Tap card to collapse",
                            color    = Color(0xFF3B6D11).copy(alpha = 0.6f),
                            fontSize = 11.sp
                        )
                    }
                    // Animated expandable section
                    AnimatedVisibility(
                        visible = expanded,
                        enter   = expandVertically(),
                        exit    = shrinkVertically()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                                .background(Color(0xFFEAF3DE), RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text       = "🌱 Every order feeds 1 person in need",
                                color      = Color(0xFF3B6D11),
                                fontSize   = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text     = "Tap card again to collapse",
                                color    = Color(0xFF3B6D11).copy(alpha = 0.6f),
                                fontSize = 11.sp
                            )
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text     = "Tap card for more info ↓",
                        color    = DeepBrown.copy(alpha = 0.3f),
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FoodHomeScreenPreview() {
    LapauAppTheme {
        FoodHomeScreen()
    }
}

