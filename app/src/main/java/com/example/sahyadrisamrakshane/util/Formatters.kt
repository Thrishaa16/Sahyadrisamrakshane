package com.example.sahyadrisamrakshane.util

import kotlin.math.roundToInt

/** Format a GPS coordinate to 4 decimal places */
fun Double.formatGps(): String = ((this * 10_000.0).roundToInt() / 10_000.0).toString()

/** Human-readable elapsed time */
fun elapsedTime(timestampMs: Long): String {
    val elapsed = System.currentTimeMillis() - timestampMs
    val mins  = elapsed / 60_000
    if (mins < 1)  return "just now"
    if (mins < 60) return "$mins min ago"
    val hrs = mins / 60
    if (hrs  < 24) return "$hrs hr ago"
    return "${hrs / 24} days ago"
}

/** Return true if we should attempt cloud sync (stub — always true for demo) */
fun hasConnectivity(): Boolean = true
