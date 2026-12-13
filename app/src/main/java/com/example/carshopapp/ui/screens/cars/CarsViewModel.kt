package com.example.carshopapp.ui.screens.cars

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshopapp.data.local.SessionStore
import com.example.carshopapp.data.model.Car
import com.example.carshopapp.util.ServiceLocator
import com.example.carshopapp.util.UiState
import kotlinx.coroutines.launch

class CarsViewModel : ViewModel() {

    private val repo = ServiceLocator.carRepository
    private val favorites = ServiceLocator.favoriteRepository
    private val session = ServiceLocator.session

    private val pageSize = 10

    val cars = mutableStateListOf<Car>()
    val favoriteVins = mutableStateListOf<String>()

    var search by mutableStateOf("")
        private set
    var state by mutableStateOf<UiState<Unit>>(UiState.Loading)
        private set
    var total by mutableStateOf(0)
        private set

    private var page = 1

    val isAdmin: Boolean get() = session.role == SessionStore.ROLE_ADMIN

    fun onSearchChange(value: String) {
        search = value
    }

    fun reload() {
        page = 1
        state = UiState.Loading
        viewModelScope.launch {
            runCatching { repo.getPaged(search, page, pageSize) }
                .onSuccess {
                    cars.clear()
                    cars.addAll(it.cars)
                    total = it.total
                    refreshFavorites()
                    state = UiState.Success(Unit)
                }
                .onFailure { state = UiState.Error(it.localizedMessage ?: "error") }
        }
    }

    fun loadMore() {
        if (cars.size >= total) return
        page += 1
        viewModelScope.launch {
            runCatching { repo.getPaged(search, page, pageSize) }
                .onSuccess { cars.addAll(it.cars) }
        }
    }

    private fun refreshFavorites() {
        favoriteVins.clear()
        favoriteVins.addAll(favorites.getAll().map { it.numberVin })
    }

    fun isFavorite(vin: String): Boolean = favoriteVins.contains(vin)

    fun toggleFavorite(car: Car): Boolean {
        val added = favorites.toggle(car)
        refreshFavorites()
        return added
    }

    fun delete(vin: String, onDone: () -> Unit) {
        viewModelScope.launch {
            runCatching { repo.delete(vin) }
                .onSuccess { reload(); onDone() }
        }
    }
}
