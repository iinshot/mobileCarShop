package com.example.carshopapp.ui.screens.cars

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshopapp.data.model.CarRequest
import com.example.carshopapp.util.ServiceLocator
import kotlinx.coroutines.launch

class CarFormViewModel : ViewModel() {

    private val repo = ServiceLocator.carRepository

    var mark by mutableStateOf("")
    var model by mutableStateOf("")
    var color by mutableStateOf("")
    var complectation by mutableStateOf("")
    var year by mutableStateOf("")

    var loading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)

    private var editVin: String? = null

    fun load(vin: String?) {
        editVin = vin
        if (vin == null) return
        loading = true
        viewModelScope.launch {
            runCatching { repo.get(vin) }
                .onSuccess {
                    mark = it.mark
                    model = it.model
                    color = it.color
                    complectation = it.complectation
                    year = it.yearCreate.toString()
                    loading = false
                }
                .onFailure { loading = false; error = it.localizedMessage }
        }
    }

    fun save(onDone: () -> Unit) {
        val yearInt = year.toIntOrNull()
        if (mark.isBlank() || model.isBlank() || yearInt == null) {
            error = "Заполните марку, модель и год"
            return
        }
        val request = CarRequest(
            complectation = complectation.ifBlank { "Базовая" },
            color = color.ifBlank { "—" },
            mark = mark,
            model = model,
            yearCreate = yearInt
        )
        loading = true
        error = null
        viewModelScope.launch {
            val op = editVin?.let { vin -> runCatching { repo.update(vin, request) } }
                ?: runCatching { repo.create(request) }
            op.onSuccess { loading = false; onDone() }
                .onFailure { loading = false; error = it.localizedMessage ?: "Ошибка сохранения" }
        }
    }
}
