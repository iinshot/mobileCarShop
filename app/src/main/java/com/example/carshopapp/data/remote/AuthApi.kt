package com.example.carshopapp.data.remote

import com.example.carshopapp.data.model.ConfirmEmailRequest
import com.example.carshopapp.data.model.CurrentUser
import com.example.carshopapp.data.model.MessageResponse
import com.example.carshopapp.data.model.RegisterRequest
import com.example.carshopapp.data.model.TokenResponse
import com.example.carshopapp.data.model.UserResponse
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthApi {

    @FormUrlEncoded
    @POST("auth/login")
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ): TokenResponse

    @POST("auth/register")
    suspend fun register(@Body body: RegisterRequest): UserResponse

    @POST("auth/confirm-email")
    suspend fun confirmEmail(@Body body: ConfirmEmailRequest): MessageResponse

    @POST("auth/logout")
    suspend fun logout(): MessageResponse

    @GET("auth/me")
    suspend fun me(): CurrentUser
}
