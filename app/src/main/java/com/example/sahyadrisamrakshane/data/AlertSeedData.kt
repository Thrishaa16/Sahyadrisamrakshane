package com.example.sahyadrisamrakshane.data

import com.example.sahyadrisamrakshane.model.AlertCategory
import com.example.sahyadrisamrakshane.model.EcoAlert

// The four alert types specified in the project brief
val alertCategories = listOf(
    AlertCategory("fire",      "FF", "Forest Fire",          "Visible flames, smoke, or charred forest area",          "🔥"),
    AlertCategory("landslide", "LS", "Landslide",            "Earth collapse, rock fall, or blocked ghat road",        "⛰️"),
    AlertCategory("cutting",   "TC", "Illegal Tree Cutting",  "Unauthorized felling, timber hauling, or chainsaw noise", "🪓"),
    AlertCategory("wildlife",  "WS", "Wildlife Sighting",    "Injured, displaced, or threatening animal encounter",    "🐆")
)

fun categoryById(id: String): AlertCategory =
    alertCategories.firstOrNull { it.id == id } ?: alertCategories.first()

fun seedAlerts(): List<EcoAlert> {
    val now = System.currentTimeMillis()
    return listOf(
        EcoAlert(
            id = "SS-2026-004521",
            categoryId = "fire",
            categoryLabel = "Forest Fire",
            landmark = "Kudremukh Base Trail, near stream crossing",
            details = "Thick smoke rising from the eastern slope. Flames visible on the ridge line. Approximately 2 hectares affected.",
            status = "dispatched",
            syncedToCloud = true,
            timestampMs = now - 5_400_000L,
            latitude = 13.1856,
            longitude = 75.2411,
            gpsAccuracyMeters = 8,
            anonymous = false
        ),
        EcoAlert(
            id = "SS-2026-004519",
            categoryId = "cutting",
            categoryLabel = "Illegal Tree Cutting",
            landmark = "Agumbe Ghat Road, km 18 marker",
            details = "Two trucks with timber logs, no permits visible. Three workers with chainsaws. Active cutting in progress.",
            status = "verified",
            syncedToCloud = true,
            timestampMs = now - 18_000_000L,
            latitude = 13.5021,
            longitude = 75.0969,
            gpsAccuracyMeters = 15,
            anonymous = true
        ),
        EcoAlert(
            id = "SS-2026-004515",
            categoryId = "landslide",
            categoryLabel = "Landslide",
            landmark = "Shiradi Ghat, near hairpin bend 7",
            details = "Large boulders on road. Fresh mud flow from hillside. Road fully blocked. Possible more slippage.",
            status = "resolved",
            syncedToCloud = true,
            timestampMs = now - 86_400_000L,
            latitude = 12.8712,
            longitude = 75.6034,
            gpsAccuracyMeters = 20,
            anonymous = false
        ),
        EcoAlert(
            id = "SS-2026-004510",
            categoryId = "wildlife",
            categoryLabel = "Wildlife Sighting",
            landmark = "Bisle Reserve Forest, entry check post",
            details = "Leopard spotted near the check post at dusk. Appeared injured in right hind leg. Moving slowly.",
            status = "reported",
            syncedToCloud = false,
            timestampMs = now - 900_000L,
            latitude = 12.6544,
            longitude = 75.7881,
            gpsAccuracyMeters = 11,
            anonymous = false
        )
    )
}
