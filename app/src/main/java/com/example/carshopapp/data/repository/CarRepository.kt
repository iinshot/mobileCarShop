package com.example.carshopapp.data.repository

import com.example.carshopapp.data.model.Car
import com.example.carshopapp.data.model.CarPage
import com.example.carshopapp.data.model.CarRequest
import com.example.carshopapp.data.remote.ApiClient

class CarRepository(private val apiClient: ApiClient) {

    suspend fun getPaged(search: String, page: Int, size: Int): CarPage =
        apiClient.carApi.getPaged(search, page, size)

    suspend fun getAll(): List<Car> = apiClient.carApi.getAll().cars

    suspend fun get(vin: String): Car = apiClient.carApi.get(vin)

    suspend fun create(request: CarRequest): Car = apiClient.carApi.create(request)

    suspend fun update(vin: String, request: CarRequest): Car =
        apiClient.carApi.update(vin, request)

    suspend fun delete(vin: String) {
        apiClient.carApi.delete(vin)
    }
}
