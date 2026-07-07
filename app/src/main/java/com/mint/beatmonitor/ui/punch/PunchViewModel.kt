package com.mint.beatmonitor.ui.punch

import android.app.Application
import android.location.Geocoder
import android.location.Location
import android.os.SystemClock
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mint.beatmonitor.data.repository.BeatRepository
import com.mint.beatmonitor.utils.Constants
import com.mint.beatmonitor.utils.ImageUtils
import com.mint.beatmonitor.utils.LocationHelper
import com.mint.beatmonitor.utils.NetworkUtils
import com.mint.beatmonitor.utils.PrefsManager
import java.io.File
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

enum class GpsStatus { NO_PERMISSION, LOCATION_OFF, ACQUIRING, NO_SIGNAL, GOOD, POOR }

data class LocationUi(
    val status: GpsStatus,
    val location: Location?,
    val address: String?,
    // Timeout elapsed with only a poor fix — check-in allowed with a warning.
    // Display gating only; the server still validates the geofence.
    val lowAccuracyAllowed: Boolean
) {
    val canCheckIn: Boolean
        get() = location != null && (status == GpsStatus.GOOD || lowAccuracyAllowed)
}

// Everything except Idle/CapturingSelfie renders inside the check-in modal;
// NFC foreground dispatch is enabled only while the modal is open
sealed class PunchState {
    object Idle : PunchState()
    object CapturingSelfie : PunchState()
    object WaitingForTag : PunchState()
    object Submitting : PunchState()
    object ReacquiringGps : PunchState()
    data class CheckedIn(
        val checkpointName: String,
        val time: String,
        val distanceMeters: Int?
    ) : PunchState()
    // GPS_TOO_FAR — retryable without leaving the flow
    data class TooFar(val distanceMeters: Int?) : PunchState()
    // Other server-side rejections (WRONG_ZONE, DUPLICATE_SCAN, …)
    data class Rejected(val title: String, val message: String) : PunchState()
    object SavedOffline : PunchState()
    data class Failed(val message: String) : PunchState()
}

class PunchViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BeatRepository(application)
    private val prefsManager = PrefsManager(application)
    private val locationHelper = LocationHelper(application)

    private val _punchState = MutableLiveData<PunchState>(PunchState.Idle)
    val punchState: LiveData<PunchState> = _punchState

    private val _locationUi = MutableLiveData(
        LocationUi(GpsStatus.ACQUIRING, null, null, lowAccuracyAllowed = false)
    )
    val locationUi: LiveData<LocationUi> = _locationUi

    val pendingCount: LiveData<Int> = repository.getPendingCount()

    private val _todayCount = MutableLiveData(0)
    val todayCount: LiveData<Int> = _todayCount

    private val _officerName = MutableLiveData("")
    val officerName: LiveData<String> = _officerName

    private val _officerZone = MutableLiveData("")
    val officerZone: LiveData<String> = _officerZone

    // C3: Signal PunchActivity to navigate to LoginActivity
    private val _sessionExpired = MutableLiveData(false)
    val sessionExpired: LiveData<Boolean> = _sessionExpired

    // Check-in session — snapshotted when "Check in" is pressed
    private var sessionPhoto: File? = null
    private var sessionLocation: Location? = null
    // True once an offline save recorded the photo path in Room — the file then
    // belongs to the sync queue and must survive modal close
    private var photoOwnedByQueue = false

    // Best-fix tracking: prefer better accuracy, but let a fresher fix win once
    // the best one goes stale
    private var bestFix: Location? = null
    private var bestFixAtMs = 0L
    private var acquireTimerJob: Job? = null
    private var acquireTimedOut = false
    private var lastGeocoded: Location? = null
    private var cachedAddress: String? = null

    init {
        viewModelScope.launch {
            _officerName.value = prefsManager.getOfficerName() ?: "Officer"
            _officerZone.value = prefsManager.getOfficerZone() ?: "Zone"
        }
        loadTodayCount()
    }

    private fun loadTodayCount() {
        if (!NetworkUtils.isConnected(getApplication())) return
        viewModelScope.launch {
            try {
                _todayCount.value = com.mint.beatmonitor.data.api.ApiClient.api
                    .getTodaySummary().validScans
            } catch (e: Exception) {
                // Non-critical; count falls back to local increments
            }
        }
    }

    // ── Live location ────────────────────────────────────────────────────────

    fun startLocationUpdates() {
        val started = locationHelper.startUpdates { fix -> onFix(fix) }
        if (!started) {
            _locationUi.value = LocationUi(GpsStatus.NO_PERMISSION, null, null, false)
            return
        }
        if (bestFix == null) restartAcquireWindow()
        publishLocationUi()
    }

    fun stopLocationUpdates() {
        locationHelper.stopUpdates()
        acquireTimerJob?.cancel()
    }

    /**
     * Top-right refresh button: request a fresh fix. The current best fix is
     * retained until a new one replaces it via [onFix] — pressing Refresh must
     * never leave the officer worse off than before.
     */
    fun refreshLocation() {
        if (bestFix == null) restartAcquireWindow()
        publishLocationUi()
        viewModelScope.launch {
            locationHelper.getFreshLocation()?.let { onFix(it) }
            // On null the continuous updates keep feeding fixes; the acquire
            // timer handles the low-accuracy fallback
        }
    }

    private fun restartAcquireWindow() {
        acquireTimedOut = false
        acquireTimerJob?.cancel()
        acquireTimerJob = viewModelScope.launch {
            delay(Constants.GPS_ACQUIRE_TIMEOUT_MS)
            acquireTimedOut = true
            publishLocationUi()
        }
    }

    private fun onFix(fix: Location) {
        val now = SystemClock.elapsedRealtime()
        val best = bestFix
        if (best == null ||
            fix.accuracy <= best.accuracy ||
            now - bestFixAtMs > Constants.GPS_BEST_FIX_MAX_AGE_MS
        ) {
            bestFix = fix
            bestFixAtMs = now
        }
        maybeGeocode(bestFix!!)
        publishLocationUi()
    }

    private fun publishLocationUi() {
        val fix = bestFix
        val status = when {
            fix == null && !locationHelper.isLocationEnabled() -> GpsStatus.LOCATION_OFF
            fix == null && acquireTimedOut -> GpsStatus.NO_SIGNAL
            fix == null -> GpsStatus.ACQUIRING
            fix.accuracy <= Constants.GPS_GOOD_ACCURACY_M -> GpsStatus.GOOD
            else -> GpsStatus.POOR
        }
        _locationUi.postValue(
            LocationUi(
                status = status,
                location = fix,
                address = cachedAddress,
                lowAccuracyAllowed = status == GpsStatus.POOR && acquireTimedOut
            )
        )
    }

    private fun maybeGeocode(fix: Location) {
        val last = lastGeocoded
        if (last != null && last.distanceTo(fix) < 50f) return
        lastGeocoded = fix
        viewModelScope.launch {
            val address = withContext(Dispatchers.IO) {
                try {
                    @Suppress("DEPRECATION")
                    Geocoder(getApplication(), Locale.getDefault())
                        .getFromLocation(fix.latitude, fix.longitude, 1)
                        ?.firstOrNull()
                        ?.let { addr ->
                            listOfNotNull(addr.thoroughfare, addr.subLocality, addr.locality)
                                .distinct()
                                .joinToString(", ")
                                .ifEmpty { addr.getAddressLine(0) }
                        }
                } catch (e: Exception) {
                    null
                }
            }
            if (address != null) {
                cachedAddress = address
                publishLocationUi()
            }
        }
    }

    // ── Check-in flow ────────────────────────────────────────────────────────

    /**
     * Officer pressed "Check in". Snapshots the current location; the activity
     * captures the selfie and reports back via [onSelfieCaptured]. Returns
     * false if a check-in is already in progress or no usable fix exists.
     */
    fun beginCheckIn(): Boolean {
        if (_punchState.value != PunchState.Idle) return false
        val ui = _locationUi.value ?: return false
        if (!ui.canCheckIn) return false
        sessionLocation = ui.location
        photoOwnedByQueue = false
        _punchState.value = PunchState.CapturingSelfie
        return true
    }

    /** Selfie result (null = capture failed; check-in proceeds without photo). */
    fun onSelfieCaptured(photo: File?) {
        if (_punchState.value != PunchState.CapturingSelfie) {
            photo?.delete()
            return
        }
        sessionPhoto = photo
        _punchState.value = PunchState.WaitingForTag
    }

    fun onTagTapped(tagUid: String) {
        if (_punchState.value != PunchState.WaitingForTag) return
        val location = sessionLocation ?: return
        _punchState.value = PunchState.Submitting

        viewModelScope.launch {
            val deviceId = android.provider.Settings.Secure.getString(
                getApplication<Application>().contentResolver,
                android.provider.Settings.Secure.ANDROID_ID
            ) ?: "unknown"

            val result = repository.submitScan(tagUid, deviceId, location, sessionPhoto)

            result.fold(
                onSuccess = { response ->
                    val distance = response.distanceMeters?.toInt()
                    if (response.isValid) {
                        _todayCount.value = (_todayCount.value ?: 0) + 1
                        _punchState.value = PunchState.CheckedIn(
                            checkpointName = response.checkpointName ?: "Checkpoint",
                            time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")),
                            distanceMeters = distance
                        )
                    } else {
                        _punchState.value = when (response.invalidReason) {
                            "GPS_TOO_FAR" -> PunchState.TooFar(distance)
                            "WRONG_ZONE" -> PunchState.Rejected(
                                "Wrong zone",
                                "${response.checkpointName ?: "This checkpoint"} is outside your assigned zone. The check-in was recorded as invalid."
                            )
                            "DUPLICATE_SCAN" -> PunchState.Rejected(
                                "Already checked in",
                                "You already checked in at ${response.checkpointName ?: "this checkpoint"} within the last ${Constants.DUPLICATE_SCAN_MINUTES} minutes."
                            )
                            "CHECKPOINT_INACTIVE" -> PunchState.Rejected(
                                "Checkpoint inactive",
                                "${response.checkpointName ?: "This checkpoint"} is currently inactive. Report this to your supervisor."
                            )
                            "SCAN_TOO_OLD" -> PunchState.Rejected(
                                "Scan too old",
                                "The scan timestamp is more than 24 hours old, so the server rejected it. Check the device clock."
                            )
                            else -> PunchState.Rejected(
                                "Check-in invalid",
                                response.message
                            )
                        }
                    }
                },
                onFailure = { error ->
                    _punchState.value = when {
                        error.message == "SAVED_OFFLINE" -> {
                            photoOwnedByQueue = true
                            PunchState.SavedOffline
                        }
                        error.message == "SESSION_EXPIRED" -> {
                            photoOwnedByQueue = true
                            viewModelScope.launch {
                                delay(2500)
                                _sessionExpired.value = true
                            }
                            PunchState.Failed(
                                "Session expired — check-in saved offline and will sync after you log in again."
                            )
                        }
                        error.message?.startsWith("TAG_NOT_FOUND:") == true ->
                            PunchState.Failed(error.message!!.removePrefix("TAG_NOT_FOUND:"))
                        error.message?.startsWith("BAD_REQUEST:") == true ->
                            PunchState.Failed(error.message!!.removePrefix("BAD_REQUEST:"))
                        else ->
                            PunchState.Failed(error.message ?: "Check-in failed. Please try again.")
                    }
                }
            )
        }
    }

    /** Retry after GPS_TOO_FAR: re-acquire GPS, keep the selfie, tap again. */
    fun retryAfterTooFar() {
        if (_punchState.value !is PunchState.TooFar) return
        _punchState.value = PunchState.ReacquiringGps
        viewModelScope.launch {
            locationHelper.getFreshLocation()?.let { fresh ->
                sessionLocation = fresh
                onFix(fresh)
            }
            // No fresh fix → keep the previous coordinates; officer may still retry
            _punchState.value = PunchState.WaitingForTag
        }
    }

    fun closeModal() {
        if (!photoOwnedByQueue) {
            sessionPhoto?.let { ImageUtils.deletePhoto(it.absolutePath) }
        }
        sessionPhoto = null
        sessionLocation = null
        photoOwnedByQueue = false
        _punchState.value = PunchState.Idle
    }

    fun sessionPhotoFile(): File? = sessionPhoto

    fun logout() {
        viewModelScope.launch {
            prefsManager.clearAll()
        }
    }

    override fun onCleared() {
        super.onCleared()
        locationHelper.stopUpdates()
    }
}
