package com.mint.beatmonitor.data.models

import com.google.gson.annotations.SerializedName

// Represents one log entry returned by GET /beat-logs/my-logs/
data class BeatLogEntry(
    @SerializedName("id") val id: Int,
    @SerializedName("checkpoint_name") val checkpointName: String,
    @SerializedName("zone") val zone: String,
    @SerializedName("scan_timestamp") val scanTimestamp: String,
    @SerializedName("is_valid") val isValid: Boolean,
    @SerializedName("invalid_reason") val invalidReason: String = "",
    @SerializedName("distance_meters") val distanceMeters: Double?
)
