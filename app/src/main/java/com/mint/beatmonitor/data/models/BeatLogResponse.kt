package com.mint.beatmonitor.data.models

import com.google.gson.annotations.SerializedName

data class BeatLogResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("log_id") val logId: Int?,
    @SerializedName("is_valid") val isValid: Boolean,
    // Integration-2: Server-provided reason code for invalid scans
    // (GPS_TOO_FAR, DUPLICATE_SCAN, SCAN_TOO_OLD, CHECKPOINT_INACTIVE, …)
    @SerializedName("invalid_reason") val invalidReason: String = "",
    @SerializedName("checkpoint_name") val checkpointName: String?,
    @SerializedName("distance_meters") val distanceMeters: Double?,
    @SerializedName("photo_url") val photoUrl: String? = null,
    @SerializedName("message") val message: String
)
