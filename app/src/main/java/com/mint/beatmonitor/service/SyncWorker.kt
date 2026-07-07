package com.mint.beatmonitor.service

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkRequest
import androidx.work.WorkerParameters
import com.mint.beatmonitor.data.repository.BeatRepository
import com.mint.beatmonitor.utils.Constants
import java.util.concurrent.TimeUnit

class SyncWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            val repository = BeatRepository(applicationContext)
            val result = repository.syncPendingScans()
            if (result.synced > 0) {
                android.util.Log.d("SyncWorker", "Synced ${result.synced} pending scans")
            }
            if (result.permanentlyFailed > 0) {
                android.util.Log.w(
                    "SyncWorker",
                    "${result.permanentlyFailed} scans permanently rejected by server (won't retry)"
                )
            }
            // Sync-2: Any record still unsynced means WorkManager must retry with
            // backoff. Before this, per-record failures were swallowed and the
            // worker reported success, so retry never fired and records sat stuck.
            if (result.failed > 0) {
                android.util.Log.w("SyncWorker", "${result.failed} scans failed to sync, will retry")
                Result.retry()
            } else {
                Result.success()
            }
        } catch (e: Exception) {
            android.util.Log.e("SyncWorker", "Sync failed: ${e.message}")
            Result.retry()
        }
    }

    companion object {
        const val WORK_NAME = "beat_sync_worker"
        const val SYNC_NOW_WORK_NAME = "beat_sync_now"

        private fun connectedConstraints() = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        // Periodic safety net — catches anything the one-time sync missed
        fun schedule(context: Context) {
            val syncRequest = PeriodicWorkRequestBuilder<SyncWorker>(
                Constants.OFFLINE_SYNC_INTERVAL_MINUTES,
                TimeUnit.MINUTES
            )
                .setConstraints(connectedConstraints())
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    WorkRequest.MIN_BACKOFF_MILLIS,
                    TimeUnit.MILLISECONDS
                )
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                syncRequest
            )
        }

        // Sync-3: One-time sync that fires as soon as the network is available.
        // Enqueued on every offline capture, at app start, and after login — this
        // is the "push when connectivity returns" trigger; the CONNECTED
        // constraint makes WorkManager start it the moment the device is online.
        fun syncNow(context: Context) {
            val request = OneTimeWorkRequestBuilder<SyncWorker>()
                .setConstraints(connectedConstraints())
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    WorkRequest.MIN_BACKOFF_MILLIS,
                    TimeUnit.MILLISECONDS
                )
                .build()

            // KEEP: if a sync is already queued or backing off, it will pick up
            // the new record anyway — the query grabs all pending rows
            WorkManager.getInstance(context).enqueueUniqueWork(
                SYNC_NOW_WORK_NAME,
                ExistingWorkPolicy.KEEP,
                request
            )
        }
    }
}
