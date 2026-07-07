package com.mint.beatmonitor.data.models

data class BeatLogRequest(
    val tag_uid: String,
    val scan_timestamp: String,
    val gps_latitude: Double,
    val gps_longitude: Double,
    val device_id: String,
    val was_offline: Boolean
)
