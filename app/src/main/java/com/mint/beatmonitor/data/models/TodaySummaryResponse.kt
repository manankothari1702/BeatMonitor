package com.mint.beatmonitor.data.models

import com.google.gson.annotations.SerializedName

// Integration-3: Typed response for GET /beat-logs/today-summary/
// Replaces the previous Map<String, Any> return type — gives compile-time
// safety on field names and types.
data class TodaySummaryResponse(
    @SerializedName("date") val date: String,
    @SerializedName("total_scans") val totalScans: Int,
    @SerializedName("valid_scans") val validScans: Int,
    @SerializedName("invalid_scans") val invalidScans: Int,
    @SerializedName("checkpoints_covered") val checkpointsCovered: Int,
    @SerializedName("checkpoints_missed") val checkpointsMissed: Int,
    @SerializedName("last_scan_time") val lastScanTime: String?
)
