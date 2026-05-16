package com.example.sahyadrisamrakshane.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.sahyadrisamrakshane.data.categoryById
import com.example.sahyadrisamrakshane.data.seedAlerts
import com.example.sahyadrisamrakshane.model.AlertDraft
import com.example.sahyadrisamrakshane.model.EcoAlert
import com.example.sahyadrisamrakshane.model.Screen
import com.example.sahyadrisamrakshane.ui.components.*
import com.example.sahyadrisamrakshane.ui.screens.*
import com.example.sahyadrisamrakshane.ui.theme.*
import kotlin.random.Random

@Composable
fun SamrakshaneApp() {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary       = ForestGreen,
            secondary     = MediumGreen,
            background    = Cream,
            surface       = Cream,
            onPrimary     = Color.White,
            onSecondary   = Color.White,
            onBackground  = DarkText,
            onSurface     = DarkText
        )
    ) {
        var screen          by remember { mutableStateOf(Screen.Login) }
        var userName        by remember { mutableStateOf("Sentinel") }
        var draft           by remember { mutableStateOf(AlertDraft()) }
        var viewingAlertId  by remember { mutableStateOf("SS-2026-004521") }
        val alerts          = remember { mutableStateListOf(*seedAlerts().toTypedArray()) }

        fun openAlert(id: String) {
            viewingAlertId = id
            screen = Screen.AlertStatus
        }

        Surface(modifier = Modifier.fillMaxSize(), color = Cream) {
            when (screen) {

                // ── Auth ─────────────────────────────────────────
                Screen.Login -> LoginScreen(
                    onLogin = { name ->
                        userName = name
                        screen = Screen.Home
                    }
                )

                // ── Main tabs ────────────────────────────────────
                Screen.Home -> MainAppScaffold(
                    title        = "Sahyadri Samrakshane",
                    activeScreen = Screen.Home,
                    onNavTab     = { screen = it },
                    onLogout     = { screen = Screen.Login },
                    fab          = {
                        AlertFab {
                            draft = AlertDraft()
                            screen = Screen.AlertType
                        }
                    }
                ) { padding ->
                    HomeScreen(userName, alerts, padding, ::openAlert)
                }

                Screen.MyAlerts -> MainAppScaffold(
                    title        = "My Alerts",
                    activeScreen = Screen.MyAlerts,
                    onNavTab     = { screen = it },
                    onLogout     = { screen = Screen.Login }
                ) { padding ->
                    MyAlertsScreen(alerts, padding, ::openAlert)
                }

                Screen.EcoTips -> MainAppScaffold(
                    title        = "Eco Safety Tips",
                    activeScreen = Screen.EcoTips,
                    onNavTab     = { screen = it },
                    onLogout     = { screen = Screen.Login }
                ) { padding ->
                    EcoTipsScreen(padding)
                }

                Screen.GuardPanel -> MainAppScaffold(
                    title        = "Forest Guard Panel",
                    activeScreen = Screen.GuardPanel,
                    onNavTab     = { screen = it },
                    onLogout     = { screen = Screen.Login }
                ) { padding ->
                    GuardPanelScreen(alerts, padding, ::openAlert)
                }

                // ── 5-step report flow ───────────────────────────
                Screen.AlertType -> StepScaffold("Report Ecological Alert", 1, onBack = { screen = Screen.Home }) {
                    AlertTypeScreen(draft, onDraft = { draft = it }, onNext = { screen = Screen.CapturePhoto })
                }

                Screen.CapturePhoto -> StepScaffold("Capture Photo", 2, onBack = { screen = Screen.AlertType }) {
                    CapturePhotoScreen {
                        draft = draft.copy(photoAttached = true)
                        screen = Screen.ConfirmPhoto
                    }
                }

                Screen.ConfirmPhoto -> StepScaffold("Confirm Photo", 3, onBack = { screen = Screen.CapturePhoto }) {
                    ConfirmPhotoScreen(
                        draft    = draft,
                        onNext   = { screen = Screen.GPSLocation },
                        onRetake = { screen = Screen.CapturePhoto }
                    )
                }

                Screen.GPSLocation -> StepScaffold("GPS Location", 4, onBack = { screen = Screen.ConfirmPhoto }) {
                    GPSLocationScreen(
                        draft    = draft,
                        onDraft  = { draft = it },
                        onNext   = { screen = Screen.Details }
                    )
                }

                Screen.Details -> StepScaffold("Incident Details", 5, onBack = { screen = Screen.GPSLocation }) {
                    IncidentDetailsScreen(
                        draft    = draft,
                        onDraft  = { draft = it },
                        onReview = { screen = Screen.Review }
                    )
                }

                Screen.Review -> SamrakshaneScaffold(
                    "Review Alert",
                    onBack = { screen = Screen.Details }
                ) { padding ->
                    ReviewAlertScreen(
                        draft           = draft,
                        padding         = padding,
                        onEditType      = { screen = Screen.AlertType },
                        onEditPhoto     = { screen = Screen.CapturePhoto },
                        onEditLocation  = { screen = Screen.GPSLocation },
                        onEditDetails   = { screen = Screen.Details },
                        onSubmit        = {
                            val cat   = categoryById(draft.categoryId)
                            val newId = "SS-2026-${Random.nextInt(100_000, 999_999)}"
                            alerts.add(
                                0,
                                EcoAlert(
                                    id                 = newId,
                                    categoryId         = draft.categoryId,
                                    categoryLabel      = cat.label,
                                    landmark           = draft.landmark,
                                    details            = draft.details,
                                    status             = "reported",
                                    syncedToCloud      = true,
                                    timestampMs        = System.currentTimeMillis(),
                                    latitude           = draft.latitude,
                                    longitude          = draft.longitude,
                                    gpsAccuracyMeters  = draft.gpsAccuracyMeters,
                                    anonymous          = draft.anonymous
                                )
                            )
                            viewingAlertId = newId
                            draft          = AlertDraft()
                            screen         = Screen.Success
                        }
                    )
                }

                Screen.Success -> SubmissionSuccessScreen(
                    alertId = viewingAlertId,
                    onTrack = { screen = Screen.AlertStatus },
                    onHome  = { screen = Screen.Home }
                )

                // ── Status detail ────────────────────────────────
                Screen.AlertStatus -> SamrakshaneScaffold(
                    "Alert Status",
                    onBack = { screen = Screen.MyAlerts }
                ) { padding ->
                    AlertStatusScreen(
                        alert   = alerts.firstOrNull { it.id == viewingAlertId } ?: alerts.first(),
                        padding = padding
                    )
                }

                // Unused — no splash for now
                Screen.Splash -> LoginScreen(onLogin = { screen = Screen.Home })
            }
        }
    }
}
