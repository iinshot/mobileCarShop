package com.example.carshopapp.data.model

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    val email: String,
    val username: String,
    val password: String,
    @SerializedName("repeated_password") val repeatedPassword: String,
    val fio: String,
    val birthday: String
)

data class UserResponse(
    @SerializedName("user_id") val userId: Int = 0,
    val username: String = "",
    val email: String = "",
    val birthday: String = "",
    @SerializedName("email_verified") val emailVerified: Boolean = false
)

data class TokenResponse(
    @SerializedName("access_token") val accessToken: String = "",
    @SerializedName("token_type") val tokenType: String = "",
    val role: String? = null,
    val username: String? = null
)

data class CurrentUser(
    @SerializedName("user_id") val userId: Int = 0,
    val username: String = "",
    val email: String = "",
    @SerializedName("email_verified") val emailVerified: Boolean = false,
    val role: String = "user"
)

data class ConfirmEmailRequest(
    val email: String,
    val code: String
)

data class MessageResponse(
    val message: String = ""
)
