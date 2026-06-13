package com.example.lapauapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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

// ── Data model for location ───────────────────────────────────
data class AidLocation(
    val name     : String,
    val hours    : String,
    val address  : String,
    val type     : String,   // "Collect" / "Drop Off" / "Both"
    val isOpen   : Boolean,
    val phone    : String,
    val emoji    : String,
)

@Composable
fun FoodAidLocationScreen(
    navController : NavController
) {
    // ── Hardcoded locations ───────────────────────────────────
    val allLocations = listOf(
        AidLocation(
            name    = "Masjid Tanah Community Kitchen",
            hours   = "Daily 12pm - 2pm",
            address = "Masjid Tanah, Melaka",
            type    = "Collect",
            isOpen  = true,
            phone   = "06-3841234",
            emoji   = ""
        ),
        AidLocation(
            name    = "Pertubuhan Kebajikan Melaka",
            hours   = "Mon - Fri 9am - 5pm",
            address = "Ayer Keroh, Melaka",
            type    = "Both",
            isOpen  = true,
            phone   = "06-2328888",
            emoji   = ""
        ),
        AidLocation(
            name    = "Pusat Komuniti Alor Gajah",
            hours   = "Sat - Sun 8am - 12pm",
            address = "Alor Gajah, Melaka",
            type    = "Drop Off",
            isOpen  = false,
            phone   = "06-5561234",
            emoji   = ""
        ),
        AidLocation(
            name    = "Mobile Kitchen Melaka",
            hours   = "Daily 6pm - 8pm",
            address = "Dataran Pahlawan, Melaka",
            type    = "Collect",
            isOpen  = true,
            phone   = "017-3334455",
            emoji   = ""
        ),
        AidLocation(
            name    = "Food Bank Muar",
            hours   = "Mon - Fri 10am - 4pm",
            address = "Muar, Johor",
            type    = "Both",
            isOpen  = false,
            phone   = "06-9521234",
            emoji   = ""
        ),
        AidLocation(
            name    = "Masjid Negeri Seremban",
            hours   = "Daily 1pm - 3pm",
            address = "Seremban, Negeri Sembilan",
            type    = "Collect",
            isOpen  = true,
            phone   = "06-7621234",
            emoji   = ""
        ),
    )

    var searchQuery      by remember { mutableStateOf("") }
    var selectedFilter   by remember { mutableStateOf("All") }
    val filters          = listOf("All", "Collect", "Drop Off", "Both", "Open Now")

    // ── Filter logic ──────────────────────────────────────────
    val filteredLocations = allLocations.filter { loc ->
        val matchesSearch = loc.name.contains(searchQuery, ignoreCase = true) ||
                loc.address.contains(searchQuery, ignoreCase = true)
        val matchesFilter = when (selectedFilter) {
            "All"      -> true
            "Open Now" -> loc.isOpen
            else       -> loc.type == selectedFilter
        }
        matchesSearch && matchesFilter
    }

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
            text       = "Food Aid Locations",
            color      = DeepBrown,
            fontWeight = FontWeight.ExtraBold,
            fontSize   = 26.sp
        )
        Text(
            text     = "Find nearby food aid centres in your community",
            color    = DeepBrown.copy(alpha = 0.5f),
            fontSize = 14.sp
        )

        // ── Search bar ────────────────────────────────────────
        OutlinedTextField(
            value         = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder   = { Text("Search by name or area...", color = DeepBrown.copy(alpha = 0.4f), fontSize = 14.sp) },
            singleLine    = true,
            shape         = RoundedCornerShape(50.dp),
            colors        = OutlinedTextFieldDefaults.colors(
                focusedBorderColor   = WarmOrange,
                unfocusedBorderColor = Color.LightGray,
                cursorColor          = WarmOrange
            ),
            modifier = Modifier.fillMaxWidth()
        )

        // ── Filter chips ──────────────────────────────────────
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            filters.forEach { filter ->
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .background(
                            color = if (selectedFilter == filter) WarmOrange
                            else WarmOrange.copy(alpha = 0.12f),
                            shape = RoundedCornerShape(50.dp)
                        )
                        .clickable { selectedFilter = filter }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text       = filter,
                        color      = if (selectedFilter == filter) Color.White else WarmOrange,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 13.sp
                    )
                }
            }
        }

        // ── Result count ──────────────────────────────────────
        Text(
            text     = "${filteredLocations.size} location(s) found",
            color    = DeepBrown.copy(alpha = 0.4f),
            fontSize = 12.sp
        )

        // ── Empty state ───────────────────────────────────────
        if (filteredLocations.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 40.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "📍", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text     = "No locations found",
                        color    = DeepBrown.copy(alpha = 0.4f),
                        fontSize = 16.sp
                    )
                    Text(
                        text     = "Try a different search or filter",
                        color    = DeepBrown.copy(alpha = 0.3f),
                        fontSize = 13.sp
                    )
                }
            }

        } else {

            // ── Location cards ────────────────────────────────
            filteredLocations.forEach { loc ->
                AidLocationCard(location = loc)
            }
        }

        // ── Back button ───────────────────────────────────────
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

// ── Location Card ─────────────────────────────────────────────
@Composable
fun AidLocationCard(location: AidLocation) {

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors    = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier            = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            // ── Name + Open/Closed badge ──────────────────────
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier              = Modifier.weight(1f)
                ) {
                    Text(text = location.emoji, fontSize = 22.sp)
                    Text(
                        text       = location.name,
                        color      = DeepBrown,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 14.sp
                    )
                }

                // Open / Closed badge
                Box(
                    modifier = Modifier
                        .background(
                            color = if (location.isOpen) Color(0xFFEAF3DE)
                            else Color(0xFFFFEEEE),
                            shape = RoundedCornerShape(50.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text       = if (location.isOpen) "Open" else "Closed",
                        color      = if (location.isOpen) Color(0xFF3B6D11) else Color.Red,
                        fontWeight = FontWeight.Bold,
                        fontSize   = 11.sp
                    )
                }
            }

            // ── Divider ───────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color.LightGray.copy(alpha = 0.4f))
            )

            // ── Details ───────────────────────────────────────
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "", fontSize = 14.sp)
                Text(text = location.hours, color = DeepBrown.copy(alpha = 0.6f), fontSize = 13.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "", fontSize = 14.sp)
                Text(text = location.address, color = DeepBrown.copy(alpha = 0.6f), fontSize = 13.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "", fontSize = 14.sp)
                Text(text = location.phone, color = DeepBrown.copy(alpha = 0.6f), fontSize = 13.sp)
            }

            // ── Type badge ────────────────────────────────────
            Box(
                modifier = Modifier
                    .background(
                        color = when (location.type) {
                            "Collect"  -> Color(0xFFE3F2FD)
                            "Drop Off" -> Color(0xFFFFF3E0)
                            else       -> Color(0xFFEAF3DE)
                        },
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = when (location.type) {
                        "Collect"  -> "🍽️ Collect Food"
                        "Drop Off" -> "📦 Drop Off Point"
                        else       -> "🔄 Collect & Drop Off"
                    },
                    color = when (location.type) {
                        "Collect"  -> Color(0xFF1565C0)
                        "Drop Off" -> Color(0xFFE65100)
                        else       -> Color(0xFF3B6D11)
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize   = 12.sp
                )
            }
        }
    }
}