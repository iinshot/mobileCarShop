package com.example.carshopapp.data.repository

import com.example.carshopapp.data.model.EntitySpec
import com.example.carshopapp.data.model.FieldType
import com.example.carshopapp.data.remote.ApiClient
import com.google.gson.JsonArray
import com.google.gson.JsonElement
import com.google.gson.JsonObject

class CrudRepository(private val apiClient: ApiClient) {

    private val api get() = apiClient.crudApi

    suspend fun list(spec: EntitySpec): List<Map<String, Any?>> {
        val obj = api.list(spec.path)
        // Ответы обёрнуты ключом ("companies", "workers", ...) — берём первый массив.
        val array = obj.entrySet()
            .firstOrNull { it.value.isJsonArray }
            ?.value?.asJsonArray ?: JsonArray()
        return array.mapNotNull { el ->
            if (el.isJsonObject) jsonObjectToMap(el.asJsonObject) else null
        }
    }

    suspend fun create(spec: EntitySpec, values: Map<String, String>) {
        api.create(spec.path, buildBody(spec, values))
    }

    suspend fun update(spec: EntitySpec, id: String, values: Map<String, String>) {
        api.update(spec.path + id, buildBody(spec, values))
    }

    suspend fun delete(spec: EntitySpec, id: String) {
        api.delete(spec.path + id)
    }

    private fun buildBody(spec: EntitySpec, values: Map<String, String>): Map<String, Any> {
        val body = mutableMapOf<String, Any>()
        for (field in spec.fields) {
            val raw = values[field.key]?.trim().orEmpty()
            body[field.key] = when (field.type) {
                FieldType.INT -> raw.toLongOrNull() ?: 0L
                FieldType.DECIMAL -> raw.toDoubleOrNull() ?: 0.0
                FieldType.TEXT -> raw
            }
        }
        return body
    }

    private fun jsonObjectToMap(obj: JsonObject): Map<String, Any?> {
        val map = mutableMapOf<String, Any?>()
        for ((key, value) in obj.entrySet()) {
            map[key] = jsonElementToAny(value)
        }
        return map
    }

    private fun jsonElementToAny(el: JsonElement): Any? = when {
        el.isJsonNull -> null
        el.isJsonPrimitive -> {
            val p = el.asJsonPrimitive
            when {
                p.isBoolean -> p.asBoolean
                p.isNumber -> p.asDouble
                else -> p.asString
            }
        }
        else -> el.toString()
    }
}
