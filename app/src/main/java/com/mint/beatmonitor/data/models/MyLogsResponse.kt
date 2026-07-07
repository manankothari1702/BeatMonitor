package com.mint.beatmonitor.data.models

import com.google.gson.annotations.SerializedName

// Wrapper returned by GET /beat-logs/my-logs/
data class MyLogsResponse(
    @SerializedName("date") val date: String,
    @SerializedName("count") val count: Int,
    @SerializedName("logs") val logs: List<BeatLogEntry>
)
