package com.mint.beatmonitor.utils

object Constants {

    // ─────────────────────────────────────────────────────────────────────────
    // ⚠️  DEPLOYMENT CHECKLIST — do all three before releasing production APK:
    //   1. Change BASE_URL to BASE_URL_PROD
    //   2. Remove android:usesCleartextTraffic="true" from AndroidManifest.xml
    //   3. Ensure server has a valid HTTPS certificate
    // ─────────────────────────────────────────────────────────────────────────
    private const val BASE_URL_DEV  = "http://192.168.1.14:8000/api/"
    private const val BASE_URL_PROD = "https://beatmonitor.mint.gov.in/api/"

    // Switch to BASE_URL_PROD before deployment
    const val BASE_URL = BASE_URL_DEV

    const val GPS_TIMEOUT_MS = 8000L
    const val DUPLICATE_SCAN_MINUTES = 20
    const val OFFLINE_SYNC_INTERVAL_MINUTES = 15L

    // Punch screen GPS UX (display/gating only — the geofence radius is
    // enforced server-side and is NOT affected by these values)
    const val GPS_UPDATE_INTERVAL_MS = 2000L
    const val GPS_GOOD_ACCURACY_M = 35f
    const val GPS_ACQUIRE_TIMEOUT_MS = 20000L
    const val GPS_BEST_FIX_MAX_AGE_MS = 10000L

    // Check-in selfie compression
    const val PHOTO_MAX_DIMENSION_PX = 1024
    const val PHOTO_JPEG_QUALITY = 70

    // DataStore preference keys
    const val PREF_ACCESS_TOKEN  = "access_token"
    const val PREF_REFRESH_TOKEN = "refresh_token"
    const val PREF_OFFICER_ID    = "officer_id"
    const val PREF_OFFICER_NAME  = "officer_name"
    const val PREF_OFFICER_ZONE  = "officer_zone"
    const val PREF_OFFICER_BADGE = "officer_badge"
}
