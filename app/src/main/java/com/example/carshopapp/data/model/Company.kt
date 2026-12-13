package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Company(
    val inn: Long = 0,
    @SerializedName("name_company") val nameCompany: String = "",
    val address: String = ""
)

data class CompanyList(
    val companies: List<Company> = emptyList()
)
