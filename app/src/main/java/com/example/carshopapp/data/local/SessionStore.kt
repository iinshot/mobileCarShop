package com.example.carshopapp.data.local

import android.content.Context
import android.content.SharedPreferences

class SessionStore(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var token: String?
        get() = prefs.getString(KEY_TOKEN, null)
        set(value) = prefs.edit().putString(KEY_TOKEN, value).apply()

    var role: String
        get() = prefs.getString(KEY_ROLE, ROLE_GUEST) ?: ROLE_GUEST
        set(value) = prefs.edit().putString(KEY_ROLE, value).apply()

    var username: String?
        get() = prefs.getString(KEY_USERNAME, null)
        set(value) = prefs.edit().putString(KEY_USERNAME, value).apply()

    var language: String
        get() = prefs.getString(KEY_LANG, "ru") ?: "ru"
        set(value) = prefs.edit().putString(KEY_LANG, value).apply()

    val isAuthorized: Boolean
        get() = !token.isNullOrBlank()

    fun clear() {
        prefs.edit()
            .remove(KEY_TOKEN)
            .remove(KEY_ROLE)
            .remove(KEY_USERNAME)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "car_shop_session"
        private const val KEY_TOKEN = "token"
        private const val KEY_ROLE = "role"
        private const val KEY_USERNAME = "username"
        private const val KEY_LANG = "lang"

        const val ROLE_GUEST = "guest"
        const val ROLE_USER = "user"
        const val ROLE_ADMIN = "admin"
    }
}
