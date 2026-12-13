package com.example.carshopapp.ui.screens.catalog

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshopapp.data.local.SessionStore
import com.example.carshopapp.data.model.EntitySpec
import com.example.carshopapp.data.model.EntitySpecs
import com.example.carshopapp.util.ServiceLocator
import com.example.carshopapp.util.UiState
import kotlinx.coroutines.launch

class EntityListViewModel : ViewModel() {

    private val repo = ServiceLocator.crudRepository
    private val session = ServiceLocator.session

    val rows = mutableStateListOf<Map<String, Any?>>()
    var state by mutableStateOf<UiState<Unit>>(UiState.Loading)
        private set

    lateinit var spec: EntitySpec
        private set

    val isAdmin: Boolean get() = session.role == SessionStore.ROLE_ADMIN

    fun init(section: String) {
        if (this::spec.isInitialized) return
        spec = EntitySpecs.of(section)
        // загрузка данных — через OnResume на экране (чтобы обновлялось после формы)
    }

    val isReady: Boolean get() = this::spec.isInitialized

    fun reload() {
        state = UiState.Loading
        viewModelScope.launch {
            runCatching { repo.list(spec) }
                .onSuccess {
                    rows.clear()
                    rows.addAll(it)
                    state = UiState.Success(Unit)
                }
                .onFailure { state = UiState.Error(it.localizedMessage ?: "error") }
        }
    }

    fun delete(id: String, onDone: () -> Unit) {
        viewModelScope.launch {
            runCatching { repo.delete(spec, id) }
                .onSuccess { reload(); onDone() }
        }
    }
}
