package com.example.carshopapp.ui.screens.home

import androidx.lifecycle.ViewModel
import com.example.carshopapp.util.ServiceLocator

class HomeViewModel : ViewModel() {
    private val session = ServiceLocator.session

    val role: String get() = session.role
    val username: String? get() = session.username
}
