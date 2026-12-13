package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Director(
    val inn: Long = 0,
    val profit: Double = 0.0,
    val surname: String = "",
    val firstname: String = "",
    val lastname: String = "",
    @SerializedName("inn_company") val innCompany: Long? = null
)

data class DirectorList(
    val directors: List<Director> = emptyList()
)
