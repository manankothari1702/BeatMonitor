package com.mint.beatmonitor.data.models

import com.google.gson.annotations.SerializedName

data class OfficerProfile(
    @SerializedName("id") val id: Int,
    @SerializedName("badge_number") val badgeNumber: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("zone") val zone: String,
    @SerializedName("rank") val rank: String,
    @SerializedName("is_active") val isActive: Boolean,
    @SerializedName("is_staff") val isStaff: Boolean
)
