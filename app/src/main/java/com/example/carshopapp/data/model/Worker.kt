package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class Worker(
    @SerializedName("worker_id") val workerId: Int = 0,
    val surname: String = "",
    val firstname: String = "",
    val lastname: String = "",
    @SerializedName("phone_number") val phoneNumber: Long = 0,
    val address: String = "",
    val salary: Int = 20000,
    val post: String = "",
    val experience: Int = 0,
    @SerializedName("id_expanse") val idExpanse: Int? = null,
    @SerializedName("inn_director") val innDirector: Int? = null
)

data class WorkerRequest(
    val surname: String,
    val firstname: String,
    val lastname: String,
    @SerializedName("phone_number") val phoneNumber: Long,
    val address: String,
    val salary: Int,
    val post: String,
    val experience: Int
)

data class WorkerList(
    val workers: List<Worker> = emptyList()
)
