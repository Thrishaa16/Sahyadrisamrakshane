package com.example.sahyadrisamrakshane.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahyadrisamrakshane.data.categoryById
import com.example.sahyadrisamrakshane.model.EcoAlert
import com.example.sahyadrisamrakshane.ui.components.*
import com.example.sahyadrisamrakshane.ui.theme.*

// ─────────────────────────────────────────────────────
// Home / Dashboard
// ─────────────────────────────────────────────────────
@Composable
fun HomeScreen(
    userName: String,
    alerts: List<EcoAlert>,
    padding: PaddingValues,
    onOpen: (String) -> Unit
) {
    val active     = alerts.count { it.status != "resolved" }
    val verified   = alerts.count { it.status == "verified" }
    val dispatched = alerts.count { it.status == "dispatched" }

    ScrollableContent(padding) {
        Text("Welcome, $userName 👋", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Western Ghats — Ecological Sentinel", color = MediumGrey)

        Spacer(Modifier.height(8.dp))

        NatureCard {
            Text("Alert Overview", fontWeight = FontWeight.Bold, color = ForestGreen)
            Spacer(Modifier.height(6.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                StatTile("Active",     active,     Modifier.weight(1f))
                StatTile("Verified",   verified,   Modifier.weight(1f))
                StatTile("Dispatched", dispatched, Modifier.weight(1f))
            }
        }

        SectionHeading("Recent Ecological Alerts")
        alerts.sortedByDescending { it.timestampMs }.take(4).forEach {
            AlertCard(it, onOpen)
        }
    }
}

// ─────────────────────────────────────────────────────
// My Alerts
// ─────────────────────────────────────────────────────
@Composable
fun MyAlertsScreen(
    alerts: List<EcoAlert>,
    padding: PaddingValues,
    onOpen: (String) -> Unit
) {
    ScrollableContent(padding) {
        Text("My Ecological Alerts", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Track submissions and locally queued reports.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))

        if (alerts.isEmpty()) {
            NatureCard {
                Text("No alerts submitted yet.", color = MediumGrey)
                Text("Tap ＋ on the home screen to report an ecological incident.", color = MediumGrey, fontSize = 13.sp)
            }
        } else {
            alerts.sortedByDescending { it.timestampMs }.forEach {
                AlertCard(it, onOpen)
            }
        }
    }
}

// ─────────────────────────────────────────────────────
// Eco Safety Tips
// ─────────────────────────────────────────────────────
@Composable
fun EcoTipsScreen(padding: PaddingValues) {
    val tips = listOf(
        Triple("🔥", "Forest Fire",
            "Move cross-wind. Stay on cleared paths. Avoid smoke valleys. Report flame direction and approximate area."),
        Triple("⛰️", "Landslide",
            "Watch for fresh cracks, mud odour, tilting trees, blocked streams. Move uphill immediately."),
        Triple("🪓", "Illegal Cutting",
            "Note vehicle numbers, count of people, direction of travel. Do NOT confront directly."),
        Triple("🐆", "Wildlife Encounter",
            "Keep 50 m distance. No flash. Do not run. Leave a clear escape route and report immediately."),
        Triple("📡", "Low Signal Zone",
            "The app caches your report locally. It will auto-sync when connectivity returns."),
        Triple("📍", "GPS Accuracy",
            "Stand still for 10 seconds outdoors for best FusedLocationProvider accuracy. Check ±m before submitting.")
    )

    ScrollableContent(padding) {
        Text("Eco Safety Tips", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Quick field guidance for Western Ghats sentinels.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))
        tips.forEach { (emoji, heading, body) ->
            NatureCard {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(emoji, fontSize = 26.sp)
                    Column {
                        Text(heading, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = ForestDeep)
                        Text(body, color = DarkText, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────
// Forest Guard Panel (Officer Dashboard)
// ─────────────────────────────────────────────────────
@Composable
fun GuardPanelScreen(
    alerts: List<EcoAlert>,
    padding: PaddingValues,
    onOpen: (String) -> Unit
) {
    ScrollableContent(padding) {
        Text("Forest Guard Panel", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Incident map, evidence review, and dispatch controls.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))
        GpsMapPreview(
            modifier = Modifier.height(280.dp),
            alerts = alerts
        )
        SectionHeading("Incoming Alerts")
        alerts.forEach { AlertCard(it, onOpen) }
    }
}
