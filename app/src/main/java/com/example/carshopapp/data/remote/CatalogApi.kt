package com.example.carshopapp.data.remote

import com.example.carshopapp.data.model.AccountantList
import com.example.carshopapp.data.model.AdmissionList
import com.example.carshopapp.data.model.ClientList
import com.example.carshopapp.data.model.CompanyList
import com.example.carshopapp.data.model.DirectorList
import com.example.carshopapp.data.model.DriverList
import com.example.carshopapp.data.model.ExpanseList
import com.example.carshopapp.data.model.LifeguardList
import com.example.carshopapp.data.model.SellerList
import retrofit2.http.GET

interface CatalogApi {

    @GET("clients/")
    suspend fun clients(): ClientList

    @GET("companies/")
    suspend fun companies(): CompanyList

    @GET("directors/")
    suspend fun directors(): DirectorList

    @GET("drivers/")
    suspend fun drivers(): DriverList

    @GET("sellers/")
    suspend fun sellers(): SellerList

    @GET("accountants/")
    suspend fun accountants(): AccountantList

    @GET("lifeguards/")
    suspend fun lifeguards(): LifeguardList

    @GET("admissions/")
    suspend fun admissions(): AdmissionList

    @GET("expanses/")
    suspend fun expanses(): ExpanseList
}
