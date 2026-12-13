package com.example.carshopapp.ui.screens.favorites

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.carshopapp.data.model.FavoriteCar
import com.example.carshopapp.util.ServiceLocator

class FavoritesViewModel : ViewModel() {

    private val repo = ServiceLocator.favoriteRepository

    val favorites = mutableStateListOf<FavoriteCar>()

    init {
        reload()
    }

    fun reload() {
        favorites.clear()
        favorites.addAll(repo.getAll())
    }

    fun remove(vin: String) {
        repo.remove(vin)
        reload()
    }
}
