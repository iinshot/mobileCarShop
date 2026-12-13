package com.example.carshopapp.util

import android.content.Context
import com.example.carshopapp.data.local.FavoritesDbHelper
import com.example.carshopapp.data.local.SessionStore
import com.example.carshopapp.data.remote.ApiClient
import com.example.carshopapp.data.repository.AuthRepository
import com.example.carshopapp.data.repository.CarRepository
import com.example.carshopapp.data.repository.CatalogRepository
import com.example.carshopapp.data.repository.CrudRepository
import com.example.carshopapp.data.repository.FavoriteRepository
import com.example.carshopapp.data.repository.WorkerRepository

object ServiceLocator {

    lateinit var session: SessionStore
        private set
    lateinit var apiClient: ApiClient
        private set
    lateinit var authRepository: AuthRepository
        private set
    lateinit var carRepository: CarRepository
        private set
    lateinit var workerRepository: WorkerRepository
        private set
    lateinit var catalogRepository: CatalogRepository
        private set
    lateinit var crudRepository: CrudRepository
        private set
    lateinit var favoriteRepository: FavoriteRepository
        private set

    fun init(context: Context) {
        val appContext = context.applicationContext
        session = SessionStore(appContext)
        apiClient = ApiClient(session)
        authRepository = AuthRepository(apiClient, session)
        carRepository = CarRepository(apiClient)
        workerRepository = WorkerRepository(apiClient)
        catalogRepository = CatalogRepository(apiClient)
        crudRepository = CrudRepository(apiClient)
        favoriteRepository = FavoriteRepository(FavoritesDbHelper(appContext))
    }
}
