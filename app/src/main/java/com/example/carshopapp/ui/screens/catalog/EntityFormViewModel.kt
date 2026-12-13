package com.example.carshopapp.ui.screens.catalog

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.carshopapp.data.model.EntitySpec
import com.example.carshopapp.data.model.EntitySpecs
import com.example.carshopapp.util.ServiceLocator
import kotlinx.coroutines.launch

class EntityFormViewModel : ViewModel() {

    private val repo = ServiceLocator.crudRepository

    lateinit var spec: EntitySpec
        private set
    private var editId: String? = null

    val values = mutableStateMapOf<String, String>()
    var loading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)

    val isEdit: Boolean get() = editId != null

    fun load(section: String, id: String?) {
        if (this::spec.isInitialized) return
        spec = EntitySpecs.of(section)
        editId = id
        spec.fields.forEach { if (values[it.key] == null) values[it.key] = "" }
        if (id != null) {
            loading = true
            viewModelScope.launch {
                runCatching { repo.list(spec).firstOrNull { spec.idOf(it) == id } }
                    .onSuccess { row ->
                        row?.let { r -> spec.fields.forEach { values[it.key] = asText(r[it.key]) } }
                        loading = false
                    }
                    .onFailure { loading = false; error = it.localizedMessage }
            }
        }
    }

    fun set(key: String, value: String) { values[key] = value }

    fun save(onDone: () -> Unit) {
        loading = true
        error = null
        viewModelScope.launch {
            val op = editId?.let { id -> runCatching { repo.update(spec, id, values) } }
                ?: runCatching { repo.create(spec, values) }
            op.onSuccess { loading = false; onDone() }
                .onFailure { loading = false; error = it.localizedMessage ?: "Ошибка сохранения" }
        }
    }

    private fun asText(v: Any?): String = when (v) {
        null -> ""
        is Double -> if (v % 1.0 == 0.0) v.toLong().toString() else v.toString()
        else -> v.toString()
    }
}
