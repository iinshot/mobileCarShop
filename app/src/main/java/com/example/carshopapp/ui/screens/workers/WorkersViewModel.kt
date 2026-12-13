package com.example.carshopapp.ui.screens.workers

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshopapp.data.model.Worker
import com.example.carshopapp.util.ServiceLocator
import com.example.carshopapp.util.UiState
import kotlinx.coroutines.launch

class WorkersViewModel : ViewModel() {

    private val repo = ServiceLocator.workerRepository

    val workers = mutableStateListOf<Worker>()
    var state by mutableStateOf<UiState<Unit>>(UiState.Loading)
        private set

    init {
        reload()
    }

    fun reload() {
        state = UiState.Loading
        viewModelScope.launch {
            runCatching { repo.getAll() }
                .onSuccess {
                    workers.clear()
                    workers.addAll(it)
                    state = UiState.Success(Unit)
                }
                .onFailure { state = UiState.Error(it.localizedMessage ?: "error") }
        }
    }
}
