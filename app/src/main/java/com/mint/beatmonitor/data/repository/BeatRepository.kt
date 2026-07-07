package com.mint.beatmonitor.data.repository

import android.content.Context
import android.location.Location
import androidx.lifecycle.LiveData
import com.mint.beatmonitor.data.api.ApiClient
import com.mint.beatmonitor.data.db.BeatDatabase
import com.mint.beatmonitor.data.db.PendingScan
import com.mint.beatmonitor.data.models.BeatLogResponse
import com.mint.beatmonitor.data.models.LoginRequest
import com.mint.beatmonitor.data.models.LoginResponse
import com.mint.beatmonitor.service.SyncWorker
import com.mint.beatmonitor.utils.ImageUtils
import com.mint.beatmonitor.utils.NetworkUtils
import com.mint.beatmonitor.utils.PrefsManager
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

// Sync-2: Worker needs to know how many records are still unsynced to decide
// between Result.success() and Result.retry(). Permanently rejected records
// (404/400) are excluded from `failed` so they never trigger a retry.
data class SyncResult(val synced: Int, val failed: Int, val permanentlyFailed: Int = 0)

class BeatRepository(private val context: Context) {
    private val api = ApiClient.api
    private val db = BeatDatabase.getInstance(context)
    private val prefs = PrefsManager(context)

    suspend fun login(badgeNumber: String, password: String): Result<LoginResponse> {
        return try {
            val response = api.login(LoginRequest(badgeNumber, password))
            prefs.saveTokens(response.accessToken, response.refreshToken)
            prefs.saveOfficerProfile(response.officer)
            // Sync-3: Fresh tokens — flush any scans that were stuck on an expired session
            SyncWorker.syncNow(context)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun textPart(value: String): RequestBody =
        value.toRequestBody("text/plain".toMediaType())

    private fun scanFields(
        tagUid: String,
        timestamp: String,
        latitude: Double,
        longitude: Double,
        deviceId: String,
        wasOffline: Boolean
    ): Map<String, RequestBody> = mapOf(
        "tag_uid" to textPart(tagUid),
        "scan_timestamp" to textPart(timestamp),
        "gps_latitude" to textPart(latitude.toString()),
        "gps_longitude" to textPart(longitude.toString()),
        "device_id" to textPart(deviceId),
        "was_offline" to textPart(if (wasOffline) "true" else "false")
    )

    private fun photoPart(photoFile: File?): MultipartBody.Part? {
        if (photoFile == null || !photoFile.exists()) return null
        return MultipartBody.Part.createFormData(
            "check_in_photo",
            photoFile.name,
            photoFile.asRequestBody("image/jpeg".toMediaType())
        )
    }

    /**
     * Submit a check-in captured on the punch screen. Location and selfie were
     * snapshotted when the officer pressed "Check in"; the timestamp is taken
     * here, at tag-tap time.
     *
     * The session photo file is NOT deleted on success — GPS_TOO_FAR retries
     * re-submit it. The ViewModel deletes it when the modal closes, unless an
     * offline save took ownership of it (SAVED_OFFLINE / SESSION_EXPIRED).
     */
    suspend fun submitScan(
        tagUid: String,
        deviceId: String,
        location: Location,
        photoFile: File?
    ): Result<BeatLogResponse> {
        val timestamp = java.time.Instant.now().toString()

        return if (NetworkUtils.isConnected(context)) {
            try {
                val response = api.submitScan(
                    scanFields(tagUid, timestamp, location.latitude, location.longitude,
                        deviceId, wasOffline = false),
                    photoPart(photoFile)
                )
                Result.success(response)
            } catch (e: retrofit2.HttpException) {
                // Integration-1: Branch on status code — only retryable errors go offline
                when (e.code()) {
                    401 -> {
                        // A 401 surfacing here means the TokenAuthenticator already
                        // tried the refresh token and failed — officer must re-login.
                        // Save the scan offline so it is NOT lost; it syncs right
                        // after the next successful login (login() enqueues syncNow).
                        saveOffline(tagUid, timestamp, location, deviceId, photoFile)
                        Result.failure(Exception("SESSION_EXPIRED"))
                    }
                    404 -> {
                        // Unknown NFC tag — do NOT save offline; retrying won't help
                        val errorMessage = try {
                            val body = e.response()?.errorBody()?.string()
                            val json = org.json.JSONObject(body ?: "{}")
                            json.optString("message", "Unknown NFC tag")
                        } catch (ex: Exception) {
                            "Unknown NFC tag — not registered in system"
                        }
                        Result.failure(Exception("TAG_NOT_FOUND:$errorMessage"))
                    }
                    400 -> {
                        // Bad request — do NOT save offline; invalid payload won't fix itself
                        val errorMessage = try {
                            val body = e.response()?.errorBody()?.string()
                            val json = org.json.JSONObject(body ?: "{}")
                            json.optString("message", "Invalid scan data")
                        } catch (ex: Exception) {
                            "Invalid scan request"
                        }
                        Result.failure(Exception("BAD_REQUEST:$errorMessage"))
                    }
                    in 500..599 -> {
                        // Server error — save offline, retry later (could be transient)
                        saveOffline(tagUid, timestamp, location, deviceId, photoFile)
                        Result.failure(Exception("SAVED_OFFLINE"))
                    }
                    else -> {
                        // Unknown HTTP error — fall back to offline
                        saveOffline(tagUid, timestamp, location, deviceId, photoFile)
                        Result.failure(Exception("SAVED_OFFLINE"))
                    }
                }
            } catch (e: Exception) {
                // Network error (timeout, no route) — save offline
                saveOffline(tagUid, timestamp, location, deviceId, photoFile)
                Result.failure(Exception("SAVED_OFFLINE"))
            }
        } else {
            saveOffline(tagUid, timestamp, location, deviceId, photoFile)
            Result.failure(Exception("SAVED_OFFLINE"))
        }
    }

    private suspend fun saveOffline(
        tagUid: String,
        timestamp: String,
        location: Location,
        deviceId: String,
        photoFile: File?
    ) {
        db.pendingScanDao().insert(
            PendingScan(
                tagUid = tagUid,
                scanTimestamp = timestamp,
                gpsLatitude = location.latitude,
                gpsLongitude = location.longitude,
                deviceId = deviceId,
                photoPath = photoFile?.takeIf { it.exists() }?.absolutePath
            )
        )
        // Sync-3: Queue a sync immediately — the CONNECTED constraint holds it
        // until the network is back, then WorkManager fires it automatically
        SyncWorker.syncNow(context)
    }

    suspend fun syncPendingScans(): SyncResult {
        // W2: Reset any previously-failed scans so they are retried this cycle
        db.pendingScanDao().resetFailed()

        val pending = db.pendingScanDao().getPendingScans()
        var synced = 0
        var permanentlyFailed = 0
        for (scan in pending) {
            try {
                // Records are marked SYNCED only after the server confirms 2xx —
                // Retrofit throws HttpException on any non-2xx status
                api.submitScan(
                    scanFields(scan.tagUid, scan.scanTimestamp, scan.gpsLatitude,
                        scan.gpsLongitude, scan.deviceId, wasOffline = true),
                    photoPart(scan.photoPath?.let { File(it) })
                )
                db.pendingScanDao().markSynced(scan.id)
                // Photo is on the server now — reclaim the local copy
                ImageUtils.deletePhoto(scan.photoPath)
                synced++
            } catch (e: retrofit2.HttpException) {
                when (e.code()) {
                    // Terminal rejections: the server will never accept this scan
                    // (unknown tag / invalid payload), so retrying is pointless —
                    // park it permanently so the queue can drain to "All synced ✓"
                    404, 400 -> {
                        db.pendingScanDao().markPermanentlyFailed(scan.id)
                        ImageUtils.deletePhoto(scan.photoPath)
                        permanentlyFailed++
                    }
                    // 401 here means token refresh already failed — every remaining
                    // record will 401 too, so stop hammering and let the worker retry
                    401 -> {
                        db.pendingScanDao().markFailed(scan.id)
                        break
                    }
                    else -> db.pendingScanDao().markFailed(scan.id)
                }
            } catch (e: Exception) {
                db.pendingScanDao().markFailed(scan.id)
            }
        }
        db.pendingScanDao().deleteSynced()
        return SyncResult(
            synced = synced,
            failed = pending.size - synced - permanentlyFailed,
            permanentlyFailed = permanentlyFailed
        )
    }

    fun getPendingCount(): LiveData<Int> = db.pendingScanDao().getPendingCount()
}
