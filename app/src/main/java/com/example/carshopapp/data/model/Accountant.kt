package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Accountant(
    @SerializedName("worker_id") val workerId: Int = 0,
    val qual: Int = 0,
    val kit: String = "",
    @SerializedName("id_number") val idNumber: Int? = null
)

data class AccountantList(
    val accountants: List<Accountant> = emptyList()
)
