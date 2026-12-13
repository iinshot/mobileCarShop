package com.example.carshopapp.data.repository

import com.example.carshopapp.data.local.SessionStore
import com.example.carshopapp.data.model.ConfirmEmailRequest
import com.example.carshopapp.data.model.CurrentUser
import com.example.carshopapp.data.model.RegisterRequest
import com.example.carshopapp.data.model.UserResponse
import com.example.carshopapp.data.remote.ApiClient

class AuthRepository(
    private val apiClient: ApiClient,
    private val session: SessionStore
) {

    suspend fun login(username: String, password: String) {
        val response = apiClient.authApi.login(username, password)
        session.token = response.accessToken
        session.role = response.role ?: SessionStore.ROLE_USER
        session.username = response.username ?: username
    }

    suspend fun register(request: RegisterRequest): UserResponse {
        return apiClient.authApi.register(request)
    }

    suspend fun confirmEmail(email: String, code: String) {
        apiClient.authApi.confirmEmail(ConfirmEmailRequest(email, code))
    }

    suspend fun me(): CurrentUser {
        return apiClient.authApi.me()
    }

    suspend fun logout() {
        runCatching { apiClient.authApi.logout() }
        session.clear()
        session.role = SessionStore.ROLE_GUEST
    }

    fun continueAsGuest() {
        session.clear()
        session.role = SessionStore.ROLE_GUEST
    }

    val isAuthorized: Boolean get() = session.isAuthorized
    val role: String get() = session.role
    val currentUsername: String? get() = session.username
}
