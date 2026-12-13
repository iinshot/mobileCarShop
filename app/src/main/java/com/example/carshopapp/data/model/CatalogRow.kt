package com.example.carshopapp.data.model

data class CatalogRow(
    val id: String,
    val title: String,
    val subtitle: String,
    val phone: String? = null,
    val address: String? = null
)
