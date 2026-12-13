package com.example.carshopapp

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.example.carshopapp.util.ServiceLocator

class CarShopApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        ServiceLocator.init(this)
        val lang = ServiceLocator.session.language
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(lang))
    }
}
