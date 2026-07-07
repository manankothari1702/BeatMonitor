package com.mint.beatmonitor.data.models

import com.google.gson.annotations.SerializedName

data class Checkpoint(
    @SerializedName("id") val id: Int,
    @SerializedName("tag_uid") val tagUid: String,
    @SerializedName("name") val name: String,
    @SerializedName("zone") val zone: String,
    @SerializedName("location_type") val locationType: String,
    @SerializedName("latitude") val latitude: Double,
    @SerializedName("longitude") val longitude: Double,
    @SerializedName("radius_meters") val radiusMeters: Int
)
