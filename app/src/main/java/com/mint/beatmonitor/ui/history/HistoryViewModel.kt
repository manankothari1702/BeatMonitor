package com.mint.beatmonitor.ui.history

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.mint.beatmonitor.data.api.ApiClient
import com.mint.beatmonitor.data.db.BeatDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.OffsetDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

data class TodaySummary(val total: Int, val valid: Int, val invalid: Int)

data class ScanLogItem(
    val checkpointName: String,
    val time: String,
    val isValid: Boolean,
    val zone: String,
    val distance: String
)

class HistoryViewModel(application: Application) : AndroidViewModel(application) {

    private val api = ApiClient.api
    private val db = BeatDatabase.getInstance(application)

    private val _todaySummary = MutableLiveData(TodaySummary(0, 0, 0))
    val todaySummary: LiveData<TodaySummary> = _todaySummary

    private val _scanLogs = MutableLiveData<List<ScanLogItem>>(emptyList())
    val scanLogs: LiveData<List<ScanLogItem>> = _scanLogs

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val formatter = DateTimeFormatter
        .ofPattern("HH:mm")
        .withZone(ZoneId.systemDefault())

    init {
        loadTodayLogs()
    }

    fun loadTodayLogs() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                // Step 1: try to load validated logs from the server
                val response = withContext(Dispatchers.IO) {
                    api.getMyLogs()
                }

                val items = response.logs.map { entry ->
                    val formattedTime = try {
                        // OffsetDateTime handles both UTC "Z" and offset "+05:30" formats
                        formatter.format(OffsetDateTime.parse(entry.scanTimestamp))
                    } catch (e: Exception) {
                        entry.scanTimestamp
                    }
                    val distanceText = entry.distanceMeters?.let {
                        "${it.toInt()} m"
                    } ?: "—"

                    ScanLogItem(
                        checkpointName = entry.checkpointName,
                        time = formattedTime,
                        isValid = entry.isValid,
                        zone = entry.zone,
                        distance = distanceText
                    )
                }

                _scanLogs.value = items
                _todaySummary.value = TodaySummary(
                    total = items.size,
                    valid = items.count { it.isValid },
                    invalid = items.count { !it.isValid }
                )

            } catch (e: Exception) {
                // Step 2: server failed — fall back to Room pending scans
                android.util.Log.w("HistoryViewModel", "Server fetch failed, showing pending scans: ${e.message}")
                loadFromRoom()
            } finally {
                _isLoading.value = false
            }
        }
    }

    private suspend fun loadFromRoom() {
        try {
            val pendingScans = withContext(Dispatchers.IO) {
                db.pendingScanDao().getPendingScans()
            }

            val items = pendingScans.map { scan ->
                val formattedTime = try {
                    formatter.format(OffsetDateTime.parse(scan.scanTimestamp))
                } catch (e: Exception) {
                    scan.scanTimestamp
                }
                ScanLogItem(
                    checkpointName = scan.tagUid,
                    time = formattedTime,
                    isValid = false,
                    zone = "Pending sync",
                    distance = "—"
                )
            }

            _scanLogs.value = items
            _todaySummary.value = TodaySummary(
                total = items.size,
                valid = 0,
                invalid = items.size
            )
        } catch (e: Exception) {
            android.util.Log.e("HistoryViewModel", "Room fallback failed: ${e.message}")
            _scanLogs.value = emptyList()
            _todaySummary.value = TodaySummary(0, 0, 0)
        }
    }
}
