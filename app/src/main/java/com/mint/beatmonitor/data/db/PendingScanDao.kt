package com.mint.beatmonitor.data.db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PendingScanDao {
    @Insert
    suspend fun insert(scan: PendingScan): Long

    // W2: Fetch both PENDING and FAILED scans so failed scans are retried
    @Query("SELECT * FROM pending_scans WHERE syncStatus IN ('PENDING', 'FAILED')")
    suspend fun getPendingScans(): List<PendingScan>

    @Query("UPDATE pending_scans SET syncStatus = 'SYNCED' WHERE id = :id")
    suspend fun markSynced(id: Int)

    @Query("UPDATE pending_scans SET syncStatus = 'FAILED' WHERE id = :id")
    suspend fun markFailed(id: Int)

    // Terminal server rejection (404 unknown tag / 400 bad payload) — excluded
    // from getPendingScans, resetFailed, and the pending badge, so it is never
    // retried and can't block "All synced ✓"
    @Query("UPDATE pending_scans SET syncStatus = 'PERMANENT_FAILURE' WHERE id = :id")
    suspend fun markPermanentlyFailed(id: Int)

    // W2: Reset all FAILED scans back to PENDING at the start of each sync cycle
    @Query("UPDATE pending_scans SET syncStatus = 'PENDING' WHERE syncStatus = 'FAILED'")
    suspend fun resetFailed()

    // Sync-4: Count FAILED too — a record awaiting retry is still "pending sync".
    // Counting only PENDING made the UI show "All synced" while scans were stuck.
    @Query("SELECT COUNT(*) FROM pending_scans WHERE syncStatus IN ('PENDING', 'FAILED')")
    fun getPendingCount(): LiveData<Int>

    @Query("DELETE FROM pending_scans WHERE syncStatus = 'SYNCED'")
    suspend fun deleteSynced()
}
