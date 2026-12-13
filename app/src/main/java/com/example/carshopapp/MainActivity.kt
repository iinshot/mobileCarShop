package com.example.carshopapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.example.carshopapp.ui.navigation.AppNavHost
import com.example.carshopapp.ui.navigation.Routes
import com.example.carshopapp.ui.theme.CarShopTheme
import com.example.carshopapp.util.LocaleHelper
import com.example.carshopapp.util.ServiceLocator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        log("onCreate()")

        val start = if (ServiceLocator.session.isAuthorized) Routes.HOME else Routes.LOGIN

        setContent {
            CarShopTheme {
                AppNavHost(
                    startDestination = start,
                    onLanguageChange = { lang ->
                        LocaleHelper.apply(lang)
                        recreate()
                    }
                )
            }
        }
    }

    override fun onStart() {
        super.onStart()
        log("onStart()")
    }

    override fun onResume() {
        super.onResume()
        log("onResume()")
    }

    override fun onPause() {
        log("onPause()")
        super.onPause()
    }

    override fun onStop() {
        log("onStop()")
        super.onStop()
    }

    override fun onRestart() {
        super.onRestart()
        log("onRestart()")
    }

    override fun onDestroy() {
        log("onDestroy()")
        super.onDestroy()
    }

    private fun log(state: String) {
        Log.d(TAG, state)
        Toast.makeText(this, state, Toast.LENGTH_SHORT).show()
    }

    companion object {
        private const val TAG = "CarShopLifecycle"
    }
}
