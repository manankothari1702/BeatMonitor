package com.mint.beatmonitor.utils

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Looper
import androidx.core.app.ActivityCompat
import androidx.core.location.LocationManagerCompat
import com.google.android.gms.location.CurrentLocationRequest
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class LocationHelper(private val context: Context) {
    private val fusedClient = LocationServices.getFusedLocationProviderClient(context)
    private var updatesCallback: LocationCallback? = null

    private fun hasPermission(): Boolean =
        ActivityCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    /** True when the system location toggle is on (any provider enabled). */
    fun isLocationEnabled(): Boolean {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        return LocationManagerCompat.isLocationEnabled(lm)
    }

    /**
     * Continuous high-accuracy updates for the punch screen's live location
     * display. Raw fixes are delivered unfiltered — the ViewModel decides what
     * counts as a "good" fix. Returns false if permission is missing.
     */
    fun startUpdates(onFix: (Location) -> Unit): Boolean {
        if (!hasPermission()) return false
        stopUpdates()

        val request = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            Constants.GPS_UPDATE_INTERVAL_MS
        ).build()

        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let(onFix)
            }
        }
        updatesCallback = callback
        fusedClient.requestLocationUpdates(request, callback, Looper.getMainLooper())
        return true
    }

    fun stopUpdates() {
        updatesCallback?.let { fusedClient.removeLocationUpdates(it) }
        updatesCallback = null
    }

    /**
     * One-shot genuinely fresh fix (no cached locations) for the "Refresh
     * location" button and the GPS_TOO_FAR retry path. No accuracy filter —
     * callers surface poor accuracy to the officer instead of hiding the fix.
     */
    suspend fun getFreshLocation(): Location? {
        return suspendCancellableCoroutine { continuation ->
            if (!hasPermission()) {
                continuation.resume(null)
                return@suspendCancellableCoroutine
            }

            val request = CurrentLocationRequest.Builder()
                .setPriority(Priority.PRIORITY_HIGH_ACCURACY)
                .setDurationMillis(Constants.GPS_TIMEOUT_MS)
                .setMaxUpdateAgeMillis(0L)
                .build()

            fusedClient.getCurrentLocation(request, null)
                .addOnSuccessListener { location -> continuation.resume(location) }
                .addOnFailureListener { continuation.resume(null) }
        }
    }
}
