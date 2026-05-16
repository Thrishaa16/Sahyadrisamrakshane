package com.example.sahyadrisamrakshane.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.sahyadrisamrakshane.data.alertCategories
import com.example.sahyadrisamrakshane.data.categoryById
import com.example.sahyadrisamrakshane.model.AlertDraft
import com.example.sahyadrisamrakshane.ui.components.*
import com.example.sahyadrisamrakshane.ui.theme.*
import com.example.sahyadrisamrakshane.util.formatGps
import kotlin.random.Random

// ─────────────────────────────────────────────────────
// Step 1 — Choose alert type
// ─────────────────────────────────────────────────────
@Composable
fun AlertTypeScreen(draft: AlertDraft, onDraft: (AlertDraft) -> Unit, onNext: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("What did you observe?", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Choose the incident type so rangers can route it quickly.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))

        alertCategories.forEach { cat ->
            val selected = draft.categoryId == cat.id
            NatureCard(
                modifier = Modifier
                    .border(
                        width = if (selected) 2.dp else 1.dp,
                        color = if (selected) ForestGreen else LightGreen,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .clickable { onDraft(draft.copy(categoryId = cat.id)) }
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CategoryBadgeTile(cat.code, cat.emoji)
                    Column {
                        Text(cat.label, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = ForestDeep)
                        Text(cat.description, color = MediumGrey, fontSize = 13.sp)
                    }
                    if (selected) {
                        Spacer(Modifier.weight(1f))
                        Box(
                            Modifier.size(24.dp).background(SuccessGreen, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Text("✓", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))
        PrimaryButton("Next: Capture Photo", onClick = onNext)
    }
}

// ─────────────────────────────────────────────────────
// Step 2 — Capture evidence photo
// ─────────────────────────────────────────────────────
@Composable
fun CapturePhotoScreen(onCapture: () -> Unit) {
    val context = LocalContext.current
    var capturedBitmap by remember { mutableStateOf<Bitmap?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bmp ->
        if (bmp != null) {
            capturedBitmap = bmp
            onCapture()
        } else {
            Toast.makeText(context, "Camera closed without a photo", Toast.LENGTH_SHORT).show()
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) cameraLauncher.launch(null)
        else Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
    }

    fun launchCamera() {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED)
            cameraLauncher.launch(null)
        else
            permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Capture Evidence Photo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Stay at a safe distance. CameraX captures high-res evidence.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))

        if (capturedBitmap != null) {
            Image(
                bitmap = capturedBitmap!!.asImageBitmap(),
                contentDescription = "Evidence photo",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(Color.Black, RoundedCornerShape(12.dp))
            )
            Spacer(Modifier.height(8.dp))
            SecondaryButton("Retake Photo", onClick = { launchCamera() })
        } else {
            CameraViewfinder()
            Spacer(Modifier.height(12.dp))
            PrimaryButton("Open Camera & Capture", onClick = { launchCamera() })
        }

        SecondaryButton("Upload from Gallery (coming soon)", onClick = {
            Toast.makeText(context, "Gallery upload coming in v1.1", Toast.LENGTH_SHORT).show()
        })
    }
}

// ─────────────────────────────────────────────────────
// Step 3 — Confirm photo & see GPS stamp
// ─────────────────────────────────────────────────────
@Composable
fun ConfirmPhotoScreen(draft: AlertDraft, onNext: () -> Unit, onRetake: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Confirm Evidence Photo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Photo will be geo-tagged with GPS coordinates before submission.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))
        EvidencePhotoPreview()
        Spacer(Modifier.height(4.dp))
        GpsCoordinateCard(draft)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("Photo Confirmed — Next", onClick = onNext)
        SecondaryButton("Retake Photo", onClick = onRetake)
    }
}

// ─────────────────────────────────────────────────────
// Step 4 — GPS location
// ─────────────────────────────────────────────────────
@Composable
fun GPSLocationScreen(draft: AlertDraft, onDraft: (AlertDraft) -> Unit, onNext: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("GPS Location", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("FusedLocationProvider gives the most accurate coordinate lock.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))
        GpsMapPreview()
        Spacer(Modifier.height(4.dp))
        GpsCoordinateCard(draft)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("Confirm Location", onClick = onNext)
        SecondaryButton("Refresh GPS", onClick = {
            onDraft(
                draft.copy(
                    latitude  = draft.latitude  + Random.nextDouble(-0.0008, 0.0008),
                    longitude = draft.longitude + Random.nextDouble(-0.0008, 0.0008),
                    gpsAccuracyMeters = Random.nextInt(5, 25)
                )
            )
        })
    }
}

// ─────────────────────────────────────────────────────
// Step 5 — Description & landmark
// ─────────────────────────────────────────────────────
@Composable
fun IncidentDetailsScreen(draft: AlertDraft, onDraft: (AlertDraft) -> Unit, onReview: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Incident Details", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Practical details help rangers reach the exact spot quickly.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))

        SamrakshaneTextField(
            label = "Nearby landmark or road name",
            value = draft.landmark,
            onValue = { onDraft(draft.copy(landmark = it)) }
        )
        Spacer(Modifier.height(4.dp))
        SamrakshaneTextField(
            label = "Describe what you saw (max 500 chars)",
            value = draft.details,
            onValue = { if (it.length <= 500) onDraft(draft.copy(details = it)) },
            minLines = 4
        )
        Text(
            "${draft.details.length}/500",
            color = MediumGrey,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.End,
            fontSize = 12.sp
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = draft.anonymous,
                onCheckedChange = { onDraft(draft.copy(anonymous = it)) },
                colors = CheckboxDefaults.colors(checkedColor = ForestGreen)
            )
            Column {
                Text("Submit anonymously", fontWeight = FontWeight.Bold)
                Text("Your name will not be visible to responding officers.", color = MediumGrey, fontSize = 12.sp)
            }
        }

        Spacer(Modifier.height(8.dp))
        PrimaryButton(
            "Review Report",
            enabled = draft.landmark.isNotBlank() && draft.details.isNotBlank(),
            onClick = onReview
        )
    }
}

// ─────────────────────────────────────────────────────
// Review screen — summary before submit
// ─────────────────────────────────────────────────────
@Composable
fun ReviewAlertScreen(
    draft: AlertDraft,
    padding: PaddingValues,
    onEditType: () -> Unit,
    onEditPhoto: () -> Unit,
    onEditLocation: () -> Unit,
    onEditDetails: () -> Unit,
    onSubmit: () -> Unit
) {
    val cat = categoryById(draft.categoryId)
    ScrollableContent(padding) {
        Text("Review Your Alert", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = ForestDeep)
        Text("Confirm all details before sending to the forest department.", color = MediumGrey)
        Spacer(Modifier.height(8.dp))
        ReviewRow("Alert Type",   "${cat.emoji} ${cat.label}", onEditType)
        ReviewRow("Photo",        if (draft.photoAttached) "Evidence photo attached ✓" else "No photo captured", onEditPhoto)
        ReviewRow("GPS Location", "${draft.latitude.formatGps()} °N, ${draft.longitude.formatGps()} °E  ±${draft.gpsAccuracyMeters}m", onEditLocation)
        ReviewRow("Landmark",     draft.landmark, onEditDetails)
        ReviewRow("Description",  draft.details, onEditDetails)
        ReviewRow("Submitted as", if (draft.anonymous) "Anonymous reporter" else "Identity visible to officers", onEditDetails)
        Spacer(Modifier.height(8.dp))
        PrimaryButton("Submit Ecological Alert 🌿", onClick = onSubmit)
        SecondaryButton("Back to Edit", onClick = onEditDetails)
        Text(
            "Report will be sent to forest authorities and cached locally if offline.",
            color = MediumGrey,
            textAlign = TextAlign.Center,
            fontSize = 13.sp,
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )
    }
}

// ─────────────────────────────────────────────────────
// Success / Confirmation screen
// ─────────────────────────────────────────────────────
@Composable
fun SubmissionSuccessScreen(alertId: String, onTrack: () -> Unit, onHome: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(SuccessGreen, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("✓", color = Color.White, fontSize = 42.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(18.dp))
        Text(
            "Ecological Alert Submitted!",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = ForestDeep
        )
        Text(
            "Your report has been sent to the forest department queue.",
            color = MediumGrey,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp)
        )
        Spacer(Modifier.height(20.dp))

        NatureCard {
            Text(
                "TRACKING ID",
                color = MediumGrey,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 12.sp
            )
            Text(
                alertId,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = ForestGreen,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                SecondaryButton("Copy ID",  modifier = Modifier.weight(1f), onClick = {})
                SecondaryButton("Share",   modifier = Modifier.weight(1f), onClick = {})
            }
        }

        Spacer(Modifier.height(12.dp))
        NatureCard {
            Text("Next Steps", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = ForestDeep)
            Spacer(Modifier.height(4.dp))
            Text("✅  Alert queued for forest department")
            Text("✅  Rangers notified automatically")
            Text("⏳  Status update: within 2 hours")
            Text("🔔  Notification when verified")
        }

        Spacer(Modifier.height(16.dp))
        PrimaryButton("Track My Alert", onClick = onTrack)
        Spacer(Modifier.height(10.dp))
        SecondaryButton("Back to Home", onClick = onHome)
        Spacer(Modifier.height(20.dp))
        Text(
            "Thank you for protecting the Western Ghats! 🌿",
            color = MediumGrey,
            textAlign = TextAlign.Center,
            fontSize = 13.sp
        )
        Spacer(Modifier.height(20.dp))
    }
}
