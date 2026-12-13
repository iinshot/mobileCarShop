package com.example.carshopapp.data.remote

import com.example.carshopapp.data.local.SessionStore
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class ApiClient(session: SessionStore) {

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val httpClient = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(session))
        .addInterceptor(logging)
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(httpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val authApi: AuthApi = retrofit.create(AuthApi::class.java)
    val carApi: CarApi = retrofit.create(CarApi::class.java)
    val workerApi: WorkerApi = retrofit.create(WorkerApi::class.java)
    val catalogApi: CatalogApi = retrofit.create(CatalogApi::class.java)
    val crudApi: CrudApi = retrofit.create(CrudApi::class.java)

    companion object {
        // Адрес сервера = LAN-IP компьютера. Эмулятор И реальный телефон в ОДНОЙ сети
        // достают ПК по этому адресу напрямую — туннель adb reverse НЕ нужен и ничего не слетает.
        // Если IP компьютера сменится (другая сеть/Wi-Fi) — поменяйте строку ниже.
        //   Узнать IP:  Linux/Mac — `hostname -I`,  Windows — `ipconfig`.
        // Альтернатива (телефон по USB): "http://127.0.0.1:8000/" + `adb reverse tcp:8000 tcp:8000`.
        const val BASE_URL = "http://10.186.227.145:8000/"
    }
}
