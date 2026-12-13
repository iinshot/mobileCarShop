package com.example.carshopapp.data.repository

import com.example.carshopapp.data.model.CatalogRow
import com.example.carshopapp.data.remote.ApiClient

class CatalogRepository(private val apiClient: ApiClient) {

    suspend fun load(section: String): List<CatalogRow> {
        val api = apiClient.catalogApi
        return when (section) {
            "clients" -> api.clients().clients.map {
                CatalogRow(
                    id = it.appNumber.toString(),
                    title = "Заявка №${it.appNumber}",
                    subtitle = "Бюджет: ${it.budget}, предпочтение: ${it.preferCar}"
                )
            }
            "companies" -> api.companies().companies.map {
                CatalogRow(
                    id = it.inn.toString(),
                    title = it.nameCompany,
                    subtitle = "ИНН: ${it.inn}",
                    address = it.address
                )
            }
            "directors" -> api.directors().directors.map {
                CatalogRow(
                    id = it.inn.toString(),
                    title = "${it.surname} ${it.firstname} ${it.lastname}",
                    subtitle = "Прибыль: ${it.profit}, ИНН: ${it.inn}"
                )
            }
            "drivers" -> api.drivers().drivers.map {
                CatalogRow(
                    id = it.workerId.toString(),
                    title = "Водитель #${it.workerId}",
                    subtitle = "Авто: ${it.carNumber}, перекусы: ${it.snacks}"
                )
            }
            "sellers" -> api.sellers().sellers.map {
                CatalogRow(
                    id = it.workerId.toString(),
                    title = "Продавец #${it.workerId}",
                    subtitle = "Тип: ${it.sellerType}"
                )
            }
            "accountants" -> api.accountants().accountants.map {
                CatalogRow(
                    id = it.workerId.toString(),
                    title = "Бухгалтер #${it.workerId}",
                    subtitle = "Квалификация: ${it.qual}, набор: ${it.kit}"
                )
            }
            "lifeguards" -> api.lifeguards().lifeguards.map {
                CatalogRow(
                    id = it.workerId.toString(),
                    title = "Охранник #${it.workerId}",
                    subtitle = "Форма: ${it.uniform}, зона: ${it.securityZone}"
                )
            }
            "admissions" -> api.admissions().admissions.map {
                CatalogRow(
                    id = it.idNumber.toString(),
                    title = "${it.mark} ${it.model}",
                    subtitle = "Поставка: ${it.admissionDate}, ${it.color}, ${it.yearCreate}"
                )
            }
            "expanses" -> api.expanses().expanses.map {
                CatalogRow(
                    id = it.idExpanse.toString(),
                    title = it.expanseName,
                    subtitle = "Тип: ${it.expanseType}, сумма: ${it.expanseSum}"
                )
            }
            else -> emptyList()
        }
    }
}
