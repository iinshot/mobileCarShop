package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Car(
    @SerializedName("number_vin") val numberVin: String = "",
    val complectation: String = "",
    val color: String = "",
    val mark: String = "",
    val model: String = "",
    @SerializedName("year_create") val yearCreate: Int = 0,
    @SerializedName("app_number") val appNumber: Int? = null
)

data class CarRequest(
    val complectation: String,
    val color: String,
    val mark: String,
    val model: String,
    @SerializedName("year_create") val yearCreate: Int
)

data class CarList(
    val cars: List<Car> = emptyList()
)

data class CarPage(
    val cars: List<Car> = emptyList(),
    val total: Int = 0,
    val page: Int = 1,
    val size: Int = 10
)
