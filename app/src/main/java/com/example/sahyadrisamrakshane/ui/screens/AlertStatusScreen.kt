package com.example.sahyadrisamrakshane.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahyadrisamrakshane.model.AlertDraft
import com.example.sahyadrisamrakshane.model.EcoAlert
import com.example.sahyadrisamrakshane.ui.components.*
import com.example.sahyadrisamrakshane.ui.theme.*

@Composable
fun AlertStatusScreen(alert: EcoAlert, padding: PaddingValues) {
    val stageIndex = when (alert.status) {
        "verified"   -> 1
        "dispatched" -> 2
        "resolved"   -> 3
        else         -> 0
    }

    val timeline = listOf(
        "Reported"        to "Received by forest department",
        "Verified"        to "Incident confirmed by officer",
        "Team Dispatched" to "Forest rangers en route to location",
        "Resolved"        to "Response completed — thank you"
    )

    ScrollableContent(padding) {
        Text("Alert Status", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        AlertCard(alert, onOpen = {})

        SectionHeading("Response Timeline")
        timeline.forEachIndexed { idx, (label, sub) ->
            val done    = idx < stageIndex
            val current = idx == stageIndex
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            when {
                                done    -> SuccessGreen
                                current -> EarthBrown
                                else    -> Color.White
                            },
                            CircleShape
                        )
                        .border(2.dp, if (done || current) Color.Transparent else LightGreen, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = when { done -> "✓"; current -> "●"; else -> "" },
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
                Column {
                    Text(label, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = if (current) ForestDeep else DarkText)
                    Text(
                        if (idx <= stageIndex) sub else "Waiting for update",
                        color = MediumGrey,
                        fontSize = 13.sp
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
        }

        SectionHeading("Latest Update")
        NatureCard {
            Text(
                if (alert.syncedToCloud)
                    "The response desk is reviewing incident details and evidence."
                else
                    "Saved locally — will auto-sync when connectivity returns."
            )
            Text("Updated 2 minutes ago", color = MediumGrey, fontSize = 12.sp)
        }

        SectionHeading("Incident Location")
        GpsMapPreview()
        Spacer(Modifier.height(4.dp))
        GpsCoordinateCard(
            AlertDraft(
                latitude          = alert.latitude,
                longitude         = alert.longitude,
                gpsAccuracyMeters = alert.gpsAccuracyMeters
            )
        )
        Spacer(Modifier.height(4.dp))
        SecondaryButton("Contact Forest Department", onClick = {})
    }
}
