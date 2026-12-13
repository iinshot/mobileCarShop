package com.example.carshopapp.data.model

import com.example.carshopapp.R

enum class FieldType { TEXT, INT, DECIMAL }

data class FieldSpec(
    val key: String,
    val labelRes: Int,
    val type: FieldType = FieldType.TEXT
)

data class EntitySpec(
    val section: String,
    val titleRes: Int,
    val path: String,           // относительный путь REST, напр. "companies/"
    val idKey: String,          // имя поля первичного ключа
    val fields: List<FieldSpec>,
    val rowTitle: (Map<String, Any?>) -> String,
    val rowSubtitle: (Map<String, Any?>) -> String
) {
    fun idOf(row: Map<String, Any?>): String = asText(row[idKey])
}

private fun asText(v: Any?): String = when (v) {
    null -> ""
    is Double -> if (v % 1.0 == 0.0) v.toLong().toString() else v.toString()
    else -> v.toString()
}

private fun s(row: Map<String, Any?>, key: String) = asText(row[key])

object EntitySpecs {

    val bySection: Map<String, EntitySpec> = listOf(
        EntitySpec(
            section = "workers", titleRes = R.string.workers, path = "workers/", idKey = "worker_id",
            fields = listOf(
                FieldSpec("surname", R.string.field_surname),
                FieldSpec("firstname", R.string.field_firstname),
                FieldSpec("lastname", R.string.field_lastname),
                FieldSpec("phone_number", R.string.field_phone, FieldType.INT),
                FieldSpec("address", R.string.field_address),
                FieldSpec("salary", R.string.field_salary, FieldType.INT),
                FieldSpec("post", R.string.field_post),
                FieldSpec("experience", R.string.field_experience, FieldType.INT)
            ),
            rowTitle = { "${s(it, "surname")} ${s(it, "firstname")} ${s(it, "lastname")}" },
            rowSubtitle = { "${s(it, "post")} • ${s(it, "salary")}" }
        ),
        EntitySpec(
            section = "clients", titleRes = R.string.clients, path = "clients/", idKey = "app_number",
            fields = listOf(
                FieldSpec("budget", R.string.field_budget, FieldType.DECIMAL),
                FieldSpec("current_car", R.string.field_current_car),
                FieldSpec("prefer_car", R.string.field_prefer_car)
            ),
            rowTitle = { "Заявка №${s(it, "app_number")}" },
            rowSubtitle = { "${s(it, "budget")} • ${s(it, "prefer_car")}" }
        ),
        EntitySpec(
            section = "companies", titleRes = R.string.companies, path = "companies/", idKey = "inn",
            fields = listOf(
                FieldSpec("name_company", R.string.field_name_company),
                FieldSpec("address", R.string.field_address)
            ),
            rowTitle = { s(it, "name_company") },
            rowSubtitle = { "ИНН: ${s(it, "inn")} • ${s(it, "address")}" }
        ),
        EntitySpec(
            section = "directors", titleRes = R.string.directors, path = "directors/", idKey = "inn",
            fields = listOf(
                FieldSpec("surname", R.string.field_surname),
                FieldSpec("firstname", R.string.field_firstname),
                FieldSpec("lastname", R.string.field_lastname),
                FieldSpec("profit", R.string.field_profit, FieldType.DECIMAL)
            ),
            rowTitle = { "${s(it, "surname")} ${s(it, "firstname")} ${s(it, "lastname")}" },
            rowSubtitle = { "ИНН: ${s(it, "inn")} • ${s(it, "profit")}" }
        ),
        EntitySpec(
            section = "admissions", titleRes = R.string.admissions, path = "admissions/", idKey = "id_number",
            fields = listOf(
                FieldSpec("admission_date", R.string.field_admission_date),
                FieldSpec("mark", R.string.field_mark),
                FieldSpec("model", R.string.field_model),
                FieldSpec("color", R.string.field_color),
                FieldSpec("complectation", R.string.field_complectation),
                FieldSpec("year_create", R.string.field_year, FieldType.INT)
            ),
            rowTitle = { "${s(it, "mark")} ${s(it, "model")}" },
            rowSubtitle = { "${s(it, "admission_date")} • ${s(it, "color")} • ${s(it, "year_create")}" }
        ),
        EntitySpec(
            section = "expanses", titleRes = R.string.expanses, path = "expanses/", idKey = "id_expanse",
            fields = listOf(
                FieldSpec("expanse_name", R.string.field_expanse_name),
                FieldSpec("expanse_type", R.string.field_expanse_type),
                FieldSpec("expanse_sum", R.string.field_expanse_sum, FieldType.DECIMAL)
            ),
            rowTitle = { s(it, "expanse_name") },
            rowSubtitle = { "${s(it, "expanse_type")} • ${s(it, "expanse_sum")}" }
        ),
        EntitySpec(
            section = "sellers", titleRes = R.string.sellers, path = "sellers/", idKey = "worker_id",
            fields = listOf(FieldSpec("seller_type", R.string.field_seller_type)),
            rowTitle = { "Продавец #${s(it, "worker_id")}" },
            rowSubtitle = { s(it, "seller_type") }
        ),
        EntitySpec(
            section = "drivers", titleRes = R.string.drivers, path = "drivers/", idKey = "worker_id",
            fields = listOf(
                FieldSpec("car_number", R.string.field_car_number),
                FieldSpec("snacks", R.string.field_snacks)
            ),
            rowTitle = { "Водитель #${s(it, "worker_id")}" },
            rowSubtitle = { "${s(it, "car_number")} • ${s(it, "snacks")}" }
        ),
        EntitySpec(
            section = "accountants", titleRes = R.string.accountants, path = "accountants/", idKey = "worker_id",
            fields = listOf(
                FieldSpec("qual", R.string.field_qual, FieldType.INT),
                FieldSpec("kit", R.string.field_kit)
            ),
            rowTitle = { "Бухгалтер #${s(it, "worker_id")}" },
            rowSubtitle = { "${s(it, "qual")} • ${s(it, "kit")}" }
        ),
        EntitySpec(
            section = "lifeguards", titleRes = R.string.lifeguards, path = "lifeguards/", idKey = "worker_id",
            fields = listOf(
                FieldSpec("uniform", R.string.field_uniform),
                FieldSpec("kit", R.string.field_kit),
                FieldSpec("security_zone", R.string.field_security_zone)
            ),
            rowTitle = { "Охранник #${s(it, "worker_id")}" },
            rowSubtitle = { "${s(it, "uniform")} • ${s(it, "security_zone")}" }
        )
    ).associateBy { it.section }

    fun of(section: String): EntitySpec = bySection.getValue(section)
}
