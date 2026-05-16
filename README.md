# Sahyadri Samrakshane 🌿
### Forest Sentinel — Citizen Science Android App

> **Project #55 — Android App Development using GenAI**  
> *Protecting India's Water Tower — The Western Ghats*

---

## Problem Statement

The Western Ghats are sensitive eco-zones. Local communities often notice forest fires, illegal logging,
or landslides, but lack a direct way to report these to the forest department with exact coordinates.
By the time news reaches officials, the damage is often done.

**Sahyadri Samrakshane** is a "Forest Sentinel" app that allows a trekker or local villager to report
an "Ecological Alert." The app captures a high-res photo and the high-precision GPS location, allowing
forest guards to reach the exact spot quickly.

---

## Features

| Feature | Detail |
|---------|--------|
| 4 Alert Types | Forest Fire 🔥, Landslide ⛰️, Illegal Tree Cutting 🪓, Wildlife Sighting 🐆 |
| 5-Step Report Flow | Type → Photo → Confirm → GPS → Details → Review → Submit |
| CameraX Integration | High-res evidence photo capture |
| FusedLocationProvider | Accurate GPS with ±accuracy display |
| Offline Cache | Reports saved locally, auto-synced when connectivity returns |
| Alert Status | Reported → Verified → Team Dispatched → Resolved timeline |
| Guard Panel | Officer dashboard with map view and incoming alerts |
| Eco Tips | Field safety guidance for fire, landslide, wildlife, illegal cutting |
| Anonymous Reporting | Option to hide identity from responding officers |
| Nature-Friendly UI | Green/Earth-tone palette as per spec |

---

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose + Material 3
- **Camera:** CameraX (`camera-camera2`, `camera-lifecycle`, `camera-view`)
- **Location:** Google Play Services — FusedLocationProviderClient
- **Database / Sync:** Firebase Firestore (mocked central dashboard sync)
- **Min SDK:** 24 (Android 7.0)  |  **Target SDK:** 35

---

## Project Structure

```
app/src/main/java/com/example/sahyadrisamrakshane/
├── MainActivity.kt
├── app/
│   └── SamrakshaneApp.kt          ← Root composable + navigation state
├── model/
│   └── AppModels.kt               ← Screen enum, AlertDraft, EcoAlert
├── data/
│   └── AlertSeedData.kt           ← 4 alert categories + seed demo data
├── util/
│   └── Formatters.kt              ← GPS formatter, elapsed-time helper
└── ui/
    ├── theme/
    │   └── AppColors.kt           ← Nature-friendly color palette
    ├── components/
    │   ├── Buttons.kt
    │   ├── Cards.kt
    │   ├── CommonWidgets.kt
    │   ├── Inputs.kt
    │   ├── MapCameraWidgets.kt
    │   └── Scaffolds.kt
    └── screens/
        ├── AuthScreens.kt         ← Login
        ├── HomeScreens.kt         ← Dashboard, My Alerts, Eco Tips, Guard Panel
        ├── ReportFlowScreens.kt   ← 5-step reporting wizard
        └── AlertStatusScreen.kt   ← Status timeline + GPS detail
```

---

## Setup

1. Open in **Android Studio Ladybug** (or newer)
2. Let Gradle sync dependencies
3. Run on a physical device or emulator with API 24+
4. Login with default credentials (any email/password or Google button)

---

## Success Criteria

- ✅ App works with low / no signal (reports cached locally, sync on reconnect)
- ✅ GPS coordinates displayed on screen during reporting
- ✅ Nature-friendly UI (Greens / Earth tones throughout)
- ✅ CameraX evidence photo capture
- ✅ Firebase sync stub for central dashboard

---

*Sahyadri Samrakshane — सह्याद्री संरक्षणे*
