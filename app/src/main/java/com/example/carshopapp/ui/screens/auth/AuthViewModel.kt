package com.example.carshopapp.ui.screens.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshopapp.data.model.RegisterRequest
import com.example.carshopapp.util.ServiceLocator
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val repo = ServiceLocator.authRepository

    var loading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)

    fun login(username: String, password: String, onSuccess: () -> Unit) {
        if (username.isBlank() || password.isBlank()) {
            error = "Заполните логин и пароль"
            return
        }
        loading = true
        error = null
        viewModelScope.launch {
            runCatching { repo.login(username, password) }
                .onSuccess { loading = false; onSuccess() }
                .onFailure { loading = false; error = it.localizedMessage ?: "Ошибка входа" }
        }
    }

    fun register(request: RegisterRequest, onSuccess: (email: String, verified: Boolean) -> Unit) {
        if (request.password != request.repeatedPassword) {
            error = "Пароли не совпадают"
            return
        }
        loading = true
        error = null
        viewModelScope.launch {
            runCatching { repo.register(request) }
                .onSuccess { loading = false; onSuccess(it.email, it.emailVerified) }
                .onFailure { loading = false; error = it.localizedMessage ?: "Ошибка регистрации" }
        }
    }

    fun confirm(email: String, code: String, onSuccess: () -> Unit) {
        loading = true
        error = null
        viewModelScope.launch {
            runCatching { repo.confirmEmail(email, code) }
                .onSuccess { loading = false; onSuccess() }
                .onFailure { loading = false; error = it.localizedMessage ?: "Неверный код" }
        }
    }

    fun continueAsGuest(onSuccess: () -> Unit) {
        repo.continueAsGuest()
        onSuccess()
    }
}
