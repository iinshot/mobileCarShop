package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Client(
    @SerializedName("app_number") val appNumber: Int = 0,
    val budget: Double = 0.0,
    @SerializedName("current_car") val currentCar: String = "",
    @SerializedName("prefer_car") val preferCar: String = ""
)

data class ClientList(
    val clients: List<Client> = emptyList()
)
