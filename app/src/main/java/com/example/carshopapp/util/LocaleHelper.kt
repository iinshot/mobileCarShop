package com.example.carshopapp.util

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

object LocaleHelper {

    fun apply(language: String) {
        ServiceLocator.session.language = language
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language))
    }

    fun current(): String = ServiceLocator.session.language
}
