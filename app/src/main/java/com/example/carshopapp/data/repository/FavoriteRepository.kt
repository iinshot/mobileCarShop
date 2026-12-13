package com.example.carshopapp.data.repository

import com.example.carshopapp.data.local.FavoritesDbHelper
import com.example.carshopapp.data.model.Car
import com.example.carshopapp.data.model.FavoriteCar

class FavoriteRepository(private val dbHelper: FavoritesDbHelper) {

    fun getAll(): List<FavoriteCar> = dbHelper.getAll()

    fun isFavorite(vin: String): Boolean = dbHelper.isFavorite(vin)

    fun add(car: Car) = dbHelper.add(car)

    fun remove(vin: String) = dbHelper.remove(vin)

    fun toggle(car: Car): Boolean {
        return if (dbHelper.isFavorite(car.numberVin)) {
            dbHelper.remove(car.numberVin)
            false
        } else {
            dbHelper.add(car)
            true
        }
    }
}
