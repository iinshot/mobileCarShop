package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Driver(
    @SerializedName("worker_id") val workerId: Int = 0,
    @SerializedName("car_number") val carNumber: String = "",
    val snacks: String = "",
    @SerializedName("number_vin") val numberVin: String? = null
)

data class DriverList(
    val drivers: List<Driver> = emptyList()
)
