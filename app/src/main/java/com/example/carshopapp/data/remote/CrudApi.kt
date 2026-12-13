package com.example.carshopapp.data.remote

import com.google.gson.JsonObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Url

// Универсальный REST-клиент для любых сущностей (путь передаётся динамически через @Url).
interface CrudApi {

    @GET
    suspend fun list(@Url url: String): JsonObject

    @POST
    suspend fun create(@Url url: String, @Body body: Map<String, @JvmSuppressWildcards Any>): JsonObject

    @PUT
    suspend fun update(@Url url: String, @Body body: Map<String, @JvmSuppressWildcards Any>): JsonObject

    @DELETE
    suspend fun delete(@Url url: String): Response<Unit>
}
