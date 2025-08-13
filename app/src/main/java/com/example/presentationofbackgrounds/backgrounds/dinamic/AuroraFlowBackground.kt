package com.example.presentationofbackgrounds.backgrounds.dinamic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun AuroraFlowBackground(
    variant: BackgroundVariant
) {
    val colors = variant.colorParams
    val layers = remember { List(8) { AuroraLayer() } }

    // Создаем состояние для времени, которое будет обновляться
    var time by remember { mutableFloatStateOf(System.nanoTime() / 1_000_000_000f) }

    // Запускаем эффект, который будет обновлять состояние времени
    LaunchedEffect(Unit) { // Unit означает, что эффект запускается один раз
        while (true) {
            delay(32) // Примерно 60 FPS, можно регулировать
            time = System.nanoTime() / 1_000_000_000f
        }
    }

    Canvas(Modifier.fillMaxSize()) {
        // ночной фон
        drawRect(Color(0xFF0B0B10))

        val h = size.height
        val w = size.width

        layers.forEach { layer ->
            // 1. высота полосы
            val bandHeight = layer.heightPx
            // 2. скорость (px/sec)
            val speed = layer.speedPxSec
            // 3. текущая Y-координата верхней границы полосы
            //    прибавляем h, чтобы избежать отрицательного остатка
            val y = ((layer.startY + time * speed) % (h + bandHeight)) - bandHeight

            // рисуем полосу
            val brush = Brush.horizontalGradient(
                colors = colors,
                startX = 0f,
                endX = w,
                tileMode = TileMode.Mirror
            )
            drawRect(
                brush = brush,
                topLeft = Offset(0f, y),
                size = Size(w, bandHeight),
                alpha = layer.alpha
            )
        }
    }
}

private data class AuroraLayer(
    val startY: Float,      // стартовая позиция
    val speedPxSec: Float,  // скорость (px в секунду)
    val heightPx: Float,    // толщина полосы
    val alpha: Float
) {
    constructor() : this(
        startY = Random.nextFloat() * 2000f,     // чтобы полосы стартовали вразброс
        speedPxSec = Random.nextDouble(100.0, 250.0).toFloat(),
        heightPx = Random.nextDouble(60.0, 140.0).toFloat(),
        alpha = Random.nextDouble(0.3, 0.7).toFloat()
    )
}