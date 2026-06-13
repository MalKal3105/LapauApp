package com.example.lapauapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lapauapp.ui.theme.LapauAppTheme

// ── Colour tokens ─────────────────────────────────────────────
// ── Primary — Green (Zero Hunger / Nature) ────────────────────
val Green10  = Color(0xFF002200)
val Green20  = Color(0xFF003A00)
val Green30  = Color(0xFF005300)
val Green40  = Color(0xFF3B6D11)
val Green80  = Color(0xFF8BC34A)
val Green90  = Color(0xFFEAF3DE)

// ── Secondary — Warm Orange (Food / Energy) ───────────────────
val Orange10 = Color(0xFF2C1000)
val Orange40 = Color(0xFFFF6B35)
val Orange80 = Color(0xFFFFB77C)
val Orange90 = Color(0xFFFFEDD5)

// ── Neutral ───────────────────────────────────────────────────
val Brown10  = Color(0xFF2C1810)
val Neutral90 = Color(0xFFFFF8F0)
val Neutral99 = Color(0xFFFFFFFF)

// ── Semantic ──────────────────────────────────────────────────
val ErrorRed   = Color(0xFFE53935)
val StarYellow = Color(0xFFFFB800)

// ── App tokens ────────────────────────────────────────────────
val Cream      = Neutral90
val WarmOrange = Orange40
val DeepBrown  = Brown10
val CardBg     = Neutral99
val TagRed     = ErrorRed

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LapauAppTheme {
                LapauNavGraph()
            }
        }
    }
}

@Composable
fun LapauNavGraph() {
    val navController       = rememberNavController()
    val foodViewModel       = viewModel<FoodViewModel>()
    val productViewModel    = viewModel<FoodProductViewModel>()
    val communityViewModel  = viewModel<CommunityViewModel>()

    val context     = androidx.compose.ui.platform.LocalContext.current
    val application = context.applicationContext as LapauApplication

    val donationViewModel: DonationViewModel = viewModel(
        factory = DonationViewModelFactory(application.donationRepository)
    )

    val fridgeViewModel: FridgeViewModel = viewModel(
        factory = FridgeViewModelFactory(application.fridgeRepository)
    )


    NavHost(
        navController    = navController,
        startDestination = NavRoutes.SPLASH
    ) {
        composable(NavRoutes.SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(NavRoutes.ONBOARDING) {
            OnboardingScreen(navController = navController)
        }
        composable(NavRoutes.HOME) {
            FoodHomeScreen(navController = navController, viewModel = foodViewModel)
        }
        composable(NavRoutes.PROFILE) {
            ProfileScreen(navController = navController, viewModel = foodViewModel)
        }
        composable(NavRoutes.ABOUT) {
            AboutScreen(navController = navController, viewModel = foodViewModel, donationViewModel = donationViewModel)
        }
        composable(NavRoutes.DONATION_LIST) {
            DonationListScreen(navController = navController, donationViewModel = donationViewModel)
        }
        composable(NavRoutes.IMPACT_CALCULATOR) {
            ImpactCalculatorScreen(navController = navController, viewModel = foodViewModel)
        }
        composable(NavRoutes.FOOD_AID) {
            FoodAidLocationScreen(navController = navController)
        }
        composable(NavRoutes.CHECKOUT) {
            CheckoutScreen(navController = navController, viewModel = foodViewModel)
        }
        composable(NavRoutes.FOOD_DETAIL) {
            FoodDetailScreen(navController = navController, viewModel = productViewModel, fridgeViewModel   = fridgeViewModel )
        }
        composable(NavRoutes.BARCODE_SCANNER) {
            BarcodeScannerScreen(navController = navController, viewModel = productViewModel)
        }

        composable(NavRoutes.MY_FRIDGE) {
            MyFridgeScreen(navController = navController, viewModel = fridgeViewModel)
        }

        composable(NavRoutes.DONATE) {
            DonateScreen(
                navController      = navController,
                viewModel          = foodViewModel,
                donationViewModel  = donationViewModel,
                communityViewModel = communityViewModel
            )
        }

        composable(NavRoutes.COMMUNITY_BANK) {
            CommunityFoodBankScreen(navController = navController, viewModel = communityViewModel)
        }
    }
}

@Composable
fun FoodHomeScreen(navController: NavController, viewModel: FoodViewModel) {

    var searchQuery      by remember { mutableStateOf("") }
    var menuExpanded     by remember { mutableStateOf(false) }
    var showCartModal    by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("All") }

    // ── Use viewModel cart instead of local state ─────────────
    val cartItems     = viewModel.cartItems
    val totalProgress = viewModel.totalProgress
    val summary       = viewModel.orderSummary

    val allFoods = listOf(
        listOf("Burger Kebabom", "15 Min", "RM 12", R.drawable.burger1,   "🍔 Burger"),
        listOf("Double Onion",   "20 Min", "RM 14", R.drawable.burger2,   "🍔 Burger"),
        listOf("Cheesy Crunch",  "10 Min", "RM 10", R.drawable.burger3,   "🍔 Burger"),
        listOf("Pepperoni",      "20 Min", "RM 15", R.drawable.pizza1,    "🍕 Pizza"),
        listOf("Margherita",     "15 Min", "RM 13", R.drawable.pizza2,    "🍕 Pizza"),
        listOf("Choc Lava",      "10 Min", "RM 8",  R.drawable.desert2,   "🍰 Dessert"),
        listOf("Ice Cream",      "5 Min",  "RM 6",  R.drawable.icecream1, "🍰 Dessert"),
        listOf("Lemon Tea",      "5 Min",  "RM 5",  R.drawable.drink1,    "🥤 Drink"),
        listOf("Mango Juice",    "5 Min",  "RM 6",  R.drawable.drink3,    "🥤 Drink"),
    )

    val filteredFoods = allFoods.filter { food ->
        val name     = food[0] as String
        val category = food[4] as String
        val matchesCategory = selectedCategory == "All" || category == selectedCategory
        val matchesSearch   = name.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesSearch
    }

    val categories = listOf("All", "🍕 Pizza", "🍰 Dessert", "🥤 Drink", "🍔 Burger")
    val goal       = 100
    val progress   = totalProgress.toFloat() / goal

    Box(modifier = Modifier.fillMaxSize()) {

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
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier              = Modifier.fillMaxWidth()
                ) {
                    Text(text = "🌾 ", fontSize = 18.sp)
                    Text(text = "Community meals donated: ", color = Color.White, fontSize = 13.sp)
                    Text(
                        text       = "$totalProgress",
                        color      = Color(0xFFFAC775),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize   = 16.sp
                    )
                }
            }

            // ── Progress bar ──────────────────────────────────
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "🎯 Monthly Goal",          color = DeepBrown,   fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    Text(text = "$totalProgress / $goal meals", color = WarmOrange, fontWeight = FontWeight.Bold, fontSize = 13.sp)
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

            // ── Hero ──────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
            ) {
                Image(
                    painter            = painterResource(id = R.drawable.bg),
                    contentDescription = null,
                    contentScale       = ContentScale.Crop,
                    modifier           = Modifier.fillMaxSize()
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

                // ── Hamburger menu ────────────────────────────
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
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
                        expanded         = menuExpanded,
                        onDismissRequest = { menuExpanded = false },
                        modifier         = Modifier.background(CardBg)
                    ) {
                        // ── 👤 Personal ──────────────────────────────────────────
                        DropdownMenuItem(
                            text    = { Text("👤  Profile", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false; navController.navigate(NavRoutes.PROFILE) }
                        )

                        // ── 🤲 Donation Features ─────────────────────────────────
                        DropdownMenuItem(
                            text    = { Text("🤲  Donate Food", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false; navController.navigate(NavRoutes.DONATE) }
                        )
                        DropdownMenuItem(
                            text    = { Text("📋  Donation List", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false; navController.navigate(NavRoutes.DONATION_LIST) }
                        )

                        // ── 🧮 Impact & Resources ────────────────────────────────
                        DropdownMenuItem(
                            text    = { Text("🧮  Impact Calculator", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false; navController.navigate(NavRoutes.IMPACT_CALCULATOR) }
                        )
                        DropdownMenuItem(
                            text    = { Text("📍  Food Aid Locations", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false; navController.navigate(NavRoutes.FOOD_AID) }
                        )
                        DropdownMenuItem(
                            text    = { Text("📊  About", color = DeepBrown, fontSize = 14.sp) },
                            onClick = { menuExpanded = false; navController.navigate(NavRoutes.ABOUT) }
                        )

                        // ── 🔍 Food Management ───────────────────────────────────
                        DropdownMenuItem(
                            text    = { Text("🔍  Lookup Food", color = DeepBrown, fontSize = 14.sp) },
                            onClick = {
                                menuExpanded = false
                                navController.navigate(NavRoutes.FOOD_DETAIL)
                            }
                        )
                        DropdownMenuItem(
                            text    = { Text("🧊  My Fridge", color = DeepBrown, fontSize = 14.sp) },
                            onClick = {
                                menuExpanded = false
                                navController.navigate(NavRoutes.MY_FRIDGE)
                            }
                        )

                        // ── 🌍 Cloud ─────────────────────────────────────────────
                        DropdownMenuItem(
                            text    = { Text("🌍  Community Food Bank", color = DeepBrown, fontSize = 14.sp) },
                            onClick = {
                                menuExpanded = false
                                navController.navigate(NavRoutes.COMMUNITY_BANK)
                            }
                        )
                    }
                }

                // ── Cart button ───────────────────────────────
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
                            .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
                            .clickable { showCartModal = true }
                    ) {
                        Text(text = "🛒", fontSize = 18.sp)
                    }

                    // ── Badge shows viewModel cart size ───────
                    if (cartItems.isNotEmpty()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(16.dp)
                                .background(WarmOrange, CircleShape)
                                .align(Alignment.TopEnd)
                        ) {
                            Text(
                                text       = cartItems.size.toString(),
                                color      = Color.White,
                                fontSize   = 9.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // ── Hero text ─────────────────────────────────
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(20.dp)
                ) {
                    Text(text = "Hi Lapau Squad!",              color = Color.White,                    fontWeight = FontWeight.ExtraBold, fontSize = 26.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = "Order food, feed a community.", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ── Search TextField ──────────────────────────────
            OutlinedTextField(
                value         = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder   = { Text(text = "Search food...", color = DeepBrown.copy(alpha = 0.4f), fontSize = 14.sp) },
                singleLine    = true,
                shape         = RoundedCornerShape(50.dp),
                colors        = TextFieldDefaults.colors(
                    focusedContainerColor   = CardBg,
                    unfocusedContainerColor = CardBg,
                    focusedIndicatorColor   = WarmOrange,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor             = WarmOrange
                ),
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text          = "SELECT YOUR FOOD",
                color         = DeepBrown,
                fontWeight    = FontWeight.Black,
                fontSize      = 13.sp,
                letterSpacing = 2.sp,
                modifier      = Modifier.padding(horizontal = 20.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ── Category chips ────────────────────────────────
            Row(
                modifier              = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 15.dp),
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

            Text(text = "Popular Picks", color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.padding(horizontal = 20.dp))

            Spacer(modifier = Modifier.height(12.dp))

            // ── Food cards ────────────────────────────────────
            if (filteredFoods.isEmpty()) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth().padding(40.dp)) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "🍽️", fontSize = 40.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "No food found for \"$searchQuery\"", color = DeepBrown.copy(alpha = 0.5f), fontSize = 14.sp)
                    }
                }
            } else {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier            = Modifier.padding(horizontal = 20.dp)
                ) {
                    filteredFoods.forEach { food ->
                        FoodCard(
                            foodName    = food[0] as String,
                            cookTime    = food[1] as String,
                            price       = food[2] as String,
                            imageRes    = food[3] as Int,
                            onAddToCart = {
                                // ── Parse price from "RM 12" to 12.0 ─────────────
                                val priceDouble = (food[2] as String)
                                    .replace("RM", "")
                                    .trim()
                                    .toDoubleOrNull() ?: 0.0

                                viewModel.addToCart(
                                    name     = food[0] as String,
                                    price    = priceDouble,
                                    imageRes = food[3] as Int
                                )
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
                modifier         = Modifier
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
                    // Handle bar
                    Box(
                        modifier = Modifier
                            .width(40.dp).height(4.dp)
                            .background(Color.LightGray, RoundedCornerShape(2.dp))
                            .align(Alignment.CenterHorizontally)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Title
                    Row(
                        modifier              = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Text(text = "🛒 My Cart",            color = DeepBrown,  fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                        Text(text = "${cartItems.size} item(s)", color = WarmOrange, fontWeight = FontWeight.Bold,  fontSize = 14.sp)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (cartItems.isEmpty()) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier         = Modifier.fillMaxWidth().padding(vertical = 32.dp)
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "🍽️", fontSize = 40.sp)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = "Your cart is empty", color = DeepBrown.copy(alpha = 0.4f), fontSize = 14.sp)
                            }
                        }
                    } else {

                        // ── Cart items with quantity control ──
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            cartItems.forEachIndexed { index, item ->
                                Row(
                                    modifier              = Modifier
                                        .fillMaxWidth()
                                        .background(Cream, RoundedCornerShape(12.dp))
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment     = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(text = item.name, color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text(text = "RM ${String.format("%.2f", item.price)}", color = WarmOrange, fontSize = 12.sp)
                                    }

                                    Row(
                                        verticalAlignment     = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(28.dp)
                                                .background(WarmOrange.copy(alpha = 0.15f), CircleShape)
                                                .clickable { viewModel.decreaseQuantity(item.name) }
                                        ) {
                                            Text(text = "−", color = WarmOrange, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                        }

                                        Text(text = "${item.quantity}", color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 15.sp)

                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(28.dp)
                                                .background(WarmOrange, CircleShape)
                                                .clickable { viewModel.increaseQuantity(item.name) }
                                        ) {
                                            Text(text = "+", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                        }

                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(28.dp)
                                                .background(TagRed.copy(alpha = 0.1f), CircleShape)
                                                .clickable { viewModel.removeFromCart(index) }
                                        ) {
                                            Text(text = "✕", color = TagRed, fontSize = 12.sp)
                                        }
                                    }
                                }
                            }
                        }  // end cart items Column

                        Spacer(modifier = Modifier.height(16.dp))

                        // ── Order breakdown ───────────────────
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Cream, RoundedCornerShape(12.dp))
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(text = "📋 Order Summary", color = DeepBrown, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            OrderRow(label = "Subtotal", value = "RM ${String.format("%.2f", summary.subtotal)}")
                            OrderRow(
                                label = if (summary.isFreeDelivery) "Delivery 🎉 Free" else "Delivery Fee (10%)",
                                value = if (summary.isFreeDelivery) "RM 0.00" else "RM ${String.format("%.2f", summary.deliveryFee)}",
                                color = if (summary.isFreeDelivery) Color(0xFF3B6D11) else DeepBrown
                            )
                            OrderRow(label = "Service Fee (6%)", value = "RM ${String.format("%.2f", summary.serviceFee)}")
                            OrderRow(label = "SST (8%)",          value = "RM ${String.format("%.2f", summary.sstAmount)}")

                            Row(
                                modifier              = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "🌱 Donation (5%)", color = Color(0xFF3B6D11), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(text = "RM ${String.format("%.2f", summary.donationAmount)}", color = Color(0xFF3B6D11), fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }

                            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.LightGray.copy(alpha = 0.5f)))

                            Row(
                                modifier              = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = "Total", color = DeepBrown,   fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                                Text(text = "RM ${String.format("%.2f", summary.totalAmount)}", color = WarmOrange, fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)
                            }
                        }  // end order breakdown Column

                        Spacer(modifier = Modifier.height(12.dp))

                        // ── Free delivery nudge ───────────────
                        if (!summary.isFreeDelivery) {
                            val remaining = OrderCalculator.FREE_DELIVERY_MINIMUM - summary.subtotal
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0xFFFFF3E0), RoundedCornerShape(12.dp))
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text       = "🚚 Add RM ${String.format("%.2f", remaining)} more for free delivery!",
                                    color      = Color(0xFFE65100),
                                    fontSize   = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }

                        // ── Zero Hunger impact ────────────────────────────────────────
                        val totalQuantity = cartItems.sumOf { it.quantity }
                        val itemsLeft     = OrderCalculator.ITEMS_PER_MEAL - (totalQuantity % OrderCalculator.ITEMS_PER_MEAL)

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFEAF3DE), RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {

                                if (summary.mealsFromOrder > 0) {
                                    Text(
                                        text       = "🌾 Your order funds ${summary.mealsFromOrder} meal(s) for someone in need. Thank you!",
                                        color      = Color(0xFF3B6D11),
                                        fontSize   = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                if (itemsLeft != OrderCalculator.ITEMS_PER_MEAL) {
                                    Text(
                                        text       = "➕ Add $itemsLeft more item(s) to fund another meal!",
                                        color      = Color(0xFF3B6D11),
                                        fontSize   = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                } else {
                                    Text(
                                        text     = "🛒 Every 3 items you order = 1 meal for someone in need",
                                        color    = Color(0xFF3B6D11),
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // ── Checkout button ───────────────────
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(WarmOrange, RoundedCornerShape(50.dp))
                        ) {
                            Button(
                                onClick = {
                                    showCartModal = false
                                    navController.navigate(NavRoutes.CHECKOUT)
                                },
                                colors    = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                                elevation = ButtonDefaults.buttonElevation(0.dp),
                                modifier  = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text       = "Checkout  RM ${String.format("%.2f", summary.totalAmount)} →",
                                    color      = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize   = 16.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                    }  // end else (cart not empty)

                }  // end modal Column
            }  // end modal Box
        }  // end if showCartModal

    }  // end root Box
}  // end FoodHomeScreen


// ── Order Row helper ──────────────────────────────────────────
@Composable
fun OrderRow(
    label : String,
    value : String,
    color : Color = DeepBrown
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = color.copy(alpha = 0.7f), fontSize = 13.sp)
        Text(text = value, color = color,                    fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}

// ── Category Chip ─────────────────────────────────────────────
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
            text       = label,
            color      = if (isSelected) Color.White else WarmOrange,
            fontWeight = FontWeight.Bold,
            fontSize   = 14.sp
        )
    }
}

// ── Food Card ─────────────────────────────────────────────────
@Composable
fun FoodCard(
    foodName   : String,
    cookTime   : String,
    price      : String,
    imageRes   : Int,
    onAddToCart: () -> Unit = {}
) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors    = CardDefaults.cardColors(containerColor = CardBg),
        onClick   = { expanded = !expanded }
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                Image(
                    painter            = painterResource(id = imageRes),
                    contentDescription = foodName,
                    contentScale       = ContentScale.Crop,
                    modifier           = Modifier.fillMaxSize()
                )
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(WarmOrange, RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(text = price, color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Text(text = foodName, color = DeepBrown, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        repeat(4) { Text(text = "★", color = StarYellow, fontSize = 14.sp) }
                        Text(text = "★", color = Color.LightGray, fontSize = 14.sp)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Box(modifier = Modifier.size(10.dp).background(TagRed, CircleShape))
                        Text(text = cookTime, color = DeepBrown.copy(alpha = 0.6f), fontSize = 13.sp)
                    }
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .background(DeepBrown, RoundedCornerShape(50.dp))
                            .clickable { onAddToCart() }
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                    ) {
                        Text(text = "+ Add to Cart", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }

                // ── FIX 2: AnimatedVisibility only, no duplicate ──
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
                        Text(text = "🌱 Every order feeds 1 person in need", color = Color(0xFF3B6D11), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = "Tap card again to collapse", color = Color(0xFF3B6D11).copy(alpha = 0.6f), fontSize = 11.sp)
                    }
                }

                if (!expanded) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Tap card for more info ↓", color = DeepBrown.copy(alpha = 0.3f), fontSize = 11.sp)
                }
            }
        }
    }
}

// ── FIX 3: Preview uses rememberNavController ─────────────────
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun FoodHomeScreenPreview() {
    LapauAppTheme {
        LapauNavGraph()
    }
}