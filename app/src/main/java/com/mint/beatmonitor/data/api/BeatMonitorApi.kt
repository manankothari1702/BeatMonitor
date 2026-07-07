package com.mint.beatmonitor.data.api

import com.mint.beatmonitor.data.models.BeatLogEntry
import com.mint.beatmonitor.data.models.BeatLogRequest
import com.mint.beatmonitor.data.models.BeatLogResponse
import com.mint.beatmonitor.data.models.MyLogsResponse
import com.mint.beatmonitor.data.models.Checkpoint
import com.mint.beatmonitor.data.models.LoginRequest
import com.mint.beatmonitor.data.models.LoginResponse
import com.mint.beatmonitor.data.models.OfficerProfile
import com.mint.beatmonitor.data.models.TodaySummaryResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.PartMap
import retrofit2.http.Query

interface BeatMonitorApi {
    @POST("officers/login/")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("officers/profile/")
    suspend fun getProfile(): OfficerProfile

    @GET("checkpoints/")
    suspend fun getCheckpoints(@Query("zone") zone: String? = null): List<Checkpoint>

    // Multipart so the optional check-in selfie rides along as "check_in_photo";
    // scan fields (tag_uid, gps_*, …) go as form fields the serializer accepts
    @Multipart
    @POST("beat-logs/submit/")
    suspend fun submitScan(
        @PartMap fields: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part photo: MultipartBody.Part?
    ): BeatLogResponse

    @POST("beat-logs/bulk-submit/")
    suspend fun bulkSubmit(@Body body: Map<String, List<BeatLogRequest>>): Map<String, Any>

    // Integration-3: Typed response replaces Map<String, Any>
    @GET("beat-logs/today-summary/")
    suspend fun getTodaySummary(): TodaySummaryResponse

    // History screen — officer's own beat logs for today
    @GET("beat-logs/my-logs/")
    suspend fun getMyLogs(@Query("date") date: String? = null): MyLogsResponse
}
