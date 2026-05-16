package com.example.sahyadrisamrakshane.model

// Navigation screens
enum class Screen {
    Splash, Login, Home, MyAlerts, EcoTips, GuardPanel,
    AlertType, CapturePhoto, ConfirmPhoto, GPSLocation, Details, Review, Success, AlertStatus
}

// Alert categories as per project brief
data class AlertCategory(
    val id: String,
    val code: String,
    val label: String,
    val description: String,
    val emoji: String
)

// Draft built up step-by-step during report flow
data class AlertDraft(
    val categoryId: String = "fire",
    val photoAttached: Boolean = false,
    val latitude: Double = 13.3325,
    val longitude: Double = 74.9900,
    val gpsAccuracyMeters: Int = 12,
    val landmark: String = "",
    val details: String = "",
    val anonymous: Boolean = false
)

// Persisted alert record
data class EcoAlert(
    val id: String,
    val categoryId: String,
    val categoryLabel: String,
    val landmark: String,
    val details: String,
    val status: String,          // "reported" | "verified" | "dispatched" | "resolved"
    val syncedToCloud: Boolean,
    val timestampMs: Long,
    val latitude: Double,
    val longitude: Double,
    val gpsAccuracyMeters: Int,
    val anonymous: Boolean
)
