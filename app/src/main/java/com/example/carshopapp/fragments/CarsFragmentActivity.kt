package com.example.carshopapp.fragments

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.example.carshopapp.R

// ЛР6: Activity, построенная на фрагментах (два фрагмента в одном экране).
// ЛР5: возвращает результат (VIN для редактирования) вызвавшей Activity.
class CarsFragmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cars_fragment)

        val vin = intent.getStringExtra(EXTRA_VIN) ?: ""

        // Панель с кнопкой «назад»
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.title = getString(R.string.details)
        toolbar.setNavigationOnClickListener { finish() }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container_info, CarDetailFragment.newInstance(vin))
                .replace(R.id.container_actions, CarActionsFragment.newInstance(vin))
                .commit()
        }
    }

    fun requestEdit(vin: String) {
        val data = Intent().putExtra(RESULT_EDIT_VIN, vin)
        setResult(RESULT_OK, data)
        finish()
    }

    companion object {
        const val EXTRA_VIN = "extra_vin"
        const val RESULT_EDIT_VIN = "result_edit_vin"
    }
}
