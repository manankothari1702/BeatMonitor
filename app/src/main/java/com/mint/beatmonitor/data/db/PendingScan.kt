package com.mint.beatmonitor.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pending_scans")
data class PendingScan(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tagUid: String,
    val scanTimestamp: String,
    val gpsLatitude: Double,
    val gpsLongitude: Double,
    val deviceId: String,
    // Absolute path of the compressed check-in selfie in app-internal storage;
    // null when the scan was captured without a photo
    val photoPath: String? = null,
    val syncStatus: String = "PENDING"
)
