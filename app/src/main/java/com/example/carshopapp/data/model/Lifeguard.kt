package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Lifeguard(
    @SerializedName("worker_id") val workerId: Int = 0,
    val uniform: String = "",
    val kit: String = "",
    @SerializedName("security_zone") val securityZone: String = ""
)

data class LifeguardList(
    val lifeguards: List<Lifeguard> = emptyList()
)
