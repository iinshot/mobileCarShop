package com.example.carshopapp.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color

// Картинка автомобиля рисуется локально (Canvas) и окрашивается в цвет машины.
// Не зависит от сети — отображается всегда (внешние фото в сети заблокированы).
@Composable
fun CarImage(
    mark: String,
    model: String,
    color: String,
    modifier: Modifier = Modifier
) {
    val body = carColor(color)
    val wheel = Color(0xFF263238)
    val window = Color(0x66FFFFFF)

    Box(modifier = modifier.background(Color(0xFFE8EBF2))) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            // корпус
            drawRoundRect(
                color = body,
                topLeft = Offset(w * 0.08f, h * 0.46f),
                size = Size(w * 0.84f, h * 0.26f),
                cornerRadius = CornerRadius(h * 0.10f, h * 0.10f)
            )
            // кабина
            drawRoundRect(
                color = body,
                topLeft = Offset(w * 0.28f, h * 0.30f),
                size = Size(w * 0.44f, h * 0.22f),
                cornerRadius = CornerRadius(h * 0.08f, h * 0.08f)
            )
            // стёкла
            drawRoundRect(
                color = window,
                topLeft = Offset(w * 0.32f, h * 0.34f),
                size = Size(w * 0.36f, h * 0.12f),
                cornerRadius = CornerRadius(h * 0.04f, h * 0.04f)
            )
            // колёса
            val r = h * 0.10f
            drawCircle(wheel, radius = r, center = Offset(w * 0.30f, h * 0.73f))
            drawCircle(wheel, radius = r, center = Offset(w * 0.70f, h * 0.73f))
            drawCircle(Color(0xFFB0BEC5), radius = r * 0.45f, center = Offset(w * 0.30f, h * 0.73f))
            drawCircle(Color(0xFFB0BEC5), radius = r * 0.45f, center = Offset(w * 0.70f, h * 0.73f))
            // фара
            drawCircle(Color(0xFFFFF59D), radius = h * 0.03f, center = Offset(w * 0.88f, h * 0.56f))
        }
    }
}

private fun carColor(name: String): Color {
    val n = name.lowercase()
    return when {
        "чёрн" in n || "черн" in n || "black" in n -> Color(0xFF2B2B2B)
        "бел" in n || "white" in n -> Color(0xFFDADDE3)
        "серебр" in n || "silver" in n -> Color(0xFFBFC6CC)
        "сер" in n || "gray" in n || "grey" in n -> Color(0xFF8A9199)
        "син" in n || "голуб" in n || "blue" in n -> Color(0xFF1565C0)
        "красн" in n || "red" in n -> Color(0xFFC62828)
        "зел" in n || "green" in n -> Color(0xFF2E7D32)
        "жёлт" in n || "желт" in n || "yellow" in n -> Color(0xFFF9A825)
        "оранж" in n || "orange" in n -> Color(0xFFEF6C00)
        else -> Color(0xFF0D47A1)
    }
}
