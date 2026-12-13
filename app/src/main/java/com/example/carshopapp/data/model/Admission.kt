package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Admission(
    @SerializedName("id_number") val idNumber: Int = 0,
    @SerializedName("admission_date") val admissionDate: String = "",
    val complectation: String = "",
    val color: String = "",
    val mark: String = "",
    val model: String = "",
    @SerializedName("year_create") val yearCreate: Int = 0
)

data class AdmissionList(
    val admissions: List<Admission> = emptyList()
)
