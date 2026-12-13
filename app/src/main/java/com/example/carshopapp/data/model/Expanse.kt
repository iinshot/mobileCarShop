package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Expanse(
    @SerializedName("id_expanse") val idExpanse: Int = 0,
    @SerializedName("expanse_type") val expanseType: String = "",
    @SerializedName("expanse_sum") val expanseSum: Double = 0.0,
    @SerializedName("expanse_name") val expanseName: String = ""
)

data class ExpanseList(
    val expanses: List<Expanse> = emptyList()
)
