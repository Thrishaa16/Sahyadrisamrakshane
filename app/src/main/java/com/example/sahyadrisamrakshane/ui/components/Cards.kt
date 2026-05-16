package com.example.sahyadrisamrakshane.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sahyadrisamrakshane.data.categoryById
import com.example.sahyadrisamrakshane.model.AlertDraft
import com.example.sahyadrisamrakshane.model.EcoAlert
import com.example.sahyadrisamrakshane.ui.theme.*
import com.example.sahyadrisamrakshane.util.elapsedTime
import com.example.sahyadrisamrakshane.util.formatGps
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun NatureCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = PaleGreen),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            content = content
        )
    }
}

@Composable
fun AlertCard(alert: EcoAlert, onOpen: (String) -> Unit) {
    val cat = categoryById(alert.categoryId)
    NatureCard {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CategoryBadgeTile(cat.code, cat.emoji)
            Column(modifier = Modifier.weight(1f)) {
                Text(alert.categoryLabel, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text("ID: ${alert.id}", color = MediumGrey, fontSize = 12.sp)
                Spacer(Modifier.height(4.dp))
                StatusPill(alert)
                Spacer(Modifier.height(4.dp))
                Text("${elapsedTime(alert.timestampMs)} · ${alert.landmark.take(32)}…", color = MediumGrey, fontSize = 12.sp)
                TextButton(
                    onClick = { onOpen(alert.id) },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("View Details →", color = ForestGreen, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun StatusPill(alert: EcoAlert) {
    val (label, color) = when {
        !alert.syncedToCloud -> "Queued — Pending Sync" to EarthBrown
        alert.status == "verified"   -> "Verified" to SuccessGreen
        alert.status == "dispatched" -> "Team Dispatched" to MediumGreen
        alert.status == "resolved"   -> "Resolved" to ForestDeep
        else                         -> "Reported" to MediumGreen
    }
    Box(
        modifier = Modifier
            .background(color, RoundedCornerShape(999.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(label, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CategoryBadgeTile(code: String, emoji: String) {
    Column(
        modifier = Modifier
            .size(56.dp)
            .background(ForestGreen, RoundedCornerShape(10.dp)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(emoji, fontSize = 20.sp)
        Text(code, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
    }
}

@Composable
fun StatTile(label: String, count: Int, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.White.copy(alpha = 0.7f), RoundedCornerShape(10.dp))
            .padding(12.dp)
    ) {
        Text(count.toString(), color = ForestGreen, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(label, fontSize = 12.sp, color = DarkText)
    }
}

@Composable
fun GpsCoordinateCard(draft: AlertDraft) {
    NatureCard {
        Text("GPS Coordinates", fontWeight = FontWeight.Bold, color = ForestGreen)
        Text("Latitude  : ${draft.latitude.formatGps()} °N", fontFamily = FontFamily.Monospace, fontSize = 13.sp)
        Text("Longitude : ${draft.longitude.formatGps()} °E", fontFamily = FontFamily.Monospace, fontSize = 13.sp)
        Text("Accuracy  : ±${draft.gpsAccuracyMeters} m",    fontFamily = FontFamily.Monospace, fontSize = 13.sp)
        Text(
            "Time      : ${SimpleDateFormat("HH:mm:ss dd-MMM", Locale.getDefault()).format(Date())}",
            fontFamily = FontFamily.Monospace,
            fontSize = 13.sp
        )
    }
}

@Composable
fun ReviewRow(title: String, value: String, onEdit: () -> Unit) {
    NatureCard {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title.uppercase(), color = MediumGrey, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text(value, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
            }
            TextButton(onClick = onEdit) {
                Text("Edit", color = ForestGreen, fontWeight = FontWeight.Bold)
            }
        }
    }
}
