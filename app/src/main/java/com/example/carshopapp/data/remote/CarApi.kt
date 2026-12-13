package com.example.carshopapp.data.remote

import com.example.carshopapp.data.model.Car
import com.example.carshopapp.data.model.CarList
import com.example.carshopapp.data.model.CarPage
import com.example.carshopapp.data.model.CarRequest
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface CarApi {

    @GET("cars/")
    suspend fun getAll(): CarList

    @GET("cars/paged")
    suspend fun getPaged(
        @Query("search") search: String = "",
        @Query("page") page: Int = 1,
        @Query("size") size: Int = 10
    ): CarPage

    @GET("cars/{vin}")
    suspend fun get(@Path("vin") vin: String): Car

    @POST("cars/")
    suspend fun create(@Body body: CarRequest): Car

    @PUT("cars/{vin}")
    suspend fun update(@Path("vin") vin: String, @Body body: CarRequest): Car

    @DELETE("cars/{vin}")
    suspend fun delete(@Path("vin") vin: String): retrofit2.Response<Unit>
}
