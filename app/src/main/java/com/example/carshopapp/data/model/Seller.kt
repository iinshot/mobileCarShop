package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Seller(
    @SerializedName("worker_id") val workerId: Int = 0,
    @SerializedName("seller_type") val sellerType: String = "",
    @SerializedName("app_number") val appNumber: Int? = null
)

data class SellerList(
    val sellers: List<Seller> = emptyList()
)
