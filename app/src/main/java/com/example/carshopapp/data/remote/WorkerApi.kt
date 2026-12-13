package com.example.carshopapp.data.remote

import com.example.carshopapp.data.model.Worker
import com.example.carshopapp.data.model.WorkerList
import com.example.carshopapp.data.model.WorkerRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface WorkerApi {

    @GET("workers/")
    suspend fun getAll(): WorkerList

    @GET("workers/{id}")
    suspend fun get(@Path("id") id: Int): Worker

    @POST("workers/")
    suspend fun create(@Body body: WorkerRequest): Worker

    @PUT("workers/{id}")
    suspend fun update(@Path("id") id: Int, @Body body: WorkerRequest): Worker

    @DELETE("workers/{id}")
    suspend fun delete(@Path("id") id: Int): retrofit2.Response<Unit>
}
