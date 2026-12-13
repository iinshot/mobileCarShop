package com.example.carshopapp.ui.navigation

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val CONFIRM = "confirm/{email}"
    const val HOME = "home"
    const val CARS = "cars"
    const val CAR_FORM = "car_form?vin={vin}"
    const val WORKERS = "workers"
    const val CATALOG = "catalog/{section}"
    const val ENTITY_FORM = "entity_form/{section}?id={id}"
    const val FAVORITES = "favorites"

    fun confirm(email: String) = "confirm/$email"
    fun carForm(vin: String? = null) = if (vin == null) "car_form" else "car_form?vin=$vin"
    fun catalog(section: String) = "catalog/$section"
    fun entityForm(section: String, id: String? = null) =
        if (id == null) "entity_form/$section" else "entity_form/$section?id=$id"
}
