package com.example.carshopapp.data.repository

import com.example.carshopapp.data.model.Worker
import com.example.carshopapp.data.model.WorkerRequest
import com.example.carshopapp.data.remote.ApiClient

class WorkerRepository(private val apiClient: ApiClient) {

    suspend fun getAll(): List<Worker> = apiClient.workerApi.getAll().workers

    suspend fun get(id: Int): Worker = apiClient.workerApi.get(id)

    suspend fun create(request: WorkerRequest): Worker = apiClient.workerApi.create(request)

    suspend fun update(id: Int, request: WorkerRequest): Worker =
        apiClient.workerApi.update(id, request)

    suspend fun delete(id: Int) {
        apiClient.workerApi.delete(id)
    }
}
