package com.example.sahyadrisamrakshane.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.viewinterop.AndroidView
import com.example.sahyadrisamrakshane.ui.theme.*

/** Simulated camera viewfinder for PhotoScreen */
@Composable
fun CameraViewfinder(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(260.dp)
            .background(
                Brush.linearGradient(listOf(ForestDeep, MediumGreen, WarningOrange)),
                RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        // Crosshair overlay
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2
            val cy = size.height / 2
            val arm = 30.dp.toPx()
            val stroke = 3.dp.toPx()
            drawLine(Color.White.copy(alpha = 0.8f), Offset(cx - arm, cy), Offset(cx + arm, cy), stroke)
            drawLine(Color.White.copy(alpha = 0.8f), Offset(cx, cy - arm), Offset(cx, cy + arm), stroke)
            drawCircle(Color.White.copy(alpha = 0.3f), radius = arm, center = Offset(cx, cy), style = Stroke(stroke))
        }
        Text(
            "📷  Camera Live Preview",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 14.dp)
        )
    }
}

/** Placeholder for a captured evidence photo */
@Composable
fun EvidencePhotoPreview(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(260.dp)
            .background(
                Brush.verticalGradient(listOf(LightGreen, PaleGreen, ForestGreen)),
                RoundedCornerShape(12.dp)
            )
    ) {
        Text(
            "🌿  Evidence Photo Captured",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.BottomStart).padding(14.dp)
        )
    }
}

/**
 * Actual GPS map preview using Osmdroid.
 * [alerts] = list of EcoAlerts to show as map pins.
 */
@Composable
fun GpsMapPreview(modifier: Modifier = Modifier, alerts: List<com.example.sahyadrisamrakshane.model.EcoAlert> = emptyList()) {
    AndroidView(
        factory = { context ->
            org.osmdroid.config.Configuration.getInstance().userAgentValue = context.packageName
            org.osmdroid.views.MapView(context).apply {
                setTileSource(org.osmdroid.tileprovider.tilesource.TileSourceFactory.MAPNIK)
                setMultiTouchControls(true)
                val mapController = controller
                mapController.setZoom(10.0)
                mapController.setCenter(org.osmdroid.util.GeoPoint(13.3325, 74.9900))
                
                alerts.forEach { alert ->
                    val marker = org.osmdroid.views.overlay.Marker(this)
                    marker.position = org.osmdroid.util.GeoPoint(alert.latitude, alert.longitude)
                    marker.title = alert.categoryLabel
                    marker.snippet = alert.details
                    marker.setAnchor(org.osmdroid.views.overlay.Marker.ANCHOR_CENTER, org.osmdroid.views.overlay.Marker.ANCHOR_BOTTOM)
                    overlays.add(marker)
                }
            }
        },
        update = { view ->
            view.overlays.clear()
            alerts.forEach { alert ->
                val marker = org.osmdroid.views.overlay.Marker(view)
                marker.position = org.osmdroid.util.GeoPoint(alert.latitude, alert.longitude)
                marker.title = alert.categoryLabel
                marker.snippet = alert.details
                marker.setAnchor(org.osmdroid.views.overlay.Marker.ANCHOR_CENTER, org.osmdroid.views.overlay.Marker.ANCHOR_BOTTOM)
                view.overlays.add(marker)
            }
            view.invalidate()
        },
        modifier = modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(RoundedCornerShape(12.dp))
            .border(1.dp, LightGreen, RoundedCornerShape(12.dp))
    )
}
