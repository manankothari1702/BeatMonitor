package com.mint.beatmonitor

import android.app.Application
import com.mint.beatmonitor.data.api.ApiClient
import com.mint.beatmonitor.service.SyncWorker

class BeatMonitorApp : Application() {
    override fun onCreate() {
        super.onCreate()
        ApiClient.init(this)
        SyncWorker.schedule(this)
        // Sync-3: Flush anything captured before the last app kill — runs as soon
        // as the network is (or becomes) available
        SyncWorker.syncNow(this)
    }
}
