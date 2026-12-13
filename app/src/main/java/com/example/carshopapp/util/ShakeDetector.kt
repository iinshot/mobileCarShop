package com.example.carshopapp.util

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlin.math.sqrt

// Считает модуль ускорения в единицах g; если превышает порог — это «тряска».
class ShakeDetector(private val onShake: () -> Unit) : SensorEventListener {

    private var lastShakeMs = 0L

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type != Sensor.TYPE_ACCELEROMETER) return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        // ускорение относительно g (в покое gForce ≈ 1.0)
        val gForce = sqrt(x * x + y * y + z * z) / SensorManager.GRAVITY_EARTH

        if (gForce > SHAKE_THRESHOLD_G) {
            val now = System.currentTimeMillis()
            if (now - lastShakeMs > SHAKE_COOLDOWN_MS) {
                lastShakeMs = now
                onShake()
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) { /* не используется */ }

    companion object {
        private const val SHAKE_THRESHOLD_G = 2.7f   // сила встряхивания
        private const val SHAKE_COOLDOWN_MS = 1000L  // не чаще раза в секунду
    }
}
