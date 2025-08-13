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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun StarfieldParallaxBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams
    // 3 слоя звёзд с разной плотностью и скоростью
    val layers = remember {
        listOf(
            StarLayer(20, 0.15f),   // медленные, крупные
            StarLayer(40, 0.30f),   // средние
            StarLayer(70, 0.50f)    // быстрые, мелкие
        )
    }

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
        // 1. градиентный фон
        drawRect(
            Brush.verticalGradient(
                colors = colors,
                startY = 0f,
                endY = size.height
            )
        )
        val width = size.width
        val height = size.height
        // 2. рисуем каждый слой, используя обновляемое состояние времени
        layers.forEach { layer ->
            val speedPx = layer.speedFactor * width * 0.05f  // px в секунду
            val offsetX = (time * speedPx) % width // Делим на 1000, чтобы получить секунды

            layer.stars.forEach { star ->
                val x = (star.x * width + offsetX) % width
                val y = star.y * height               // 0..1 → 0..height
                drawCircle(
                    color = star.color,
                    radius = star.radius,
                    center = Offset(x, y),
                    alpha = star.alpha
                )
            }
        }
    }
}

private data class Star(
    val x: Float = Random.nextFloat(),   // 0..1
    val y: Float = Random.nextFloat(),   // 0..1
    val radius: Float = Random.nextDouble(0.5, 2.5).toFloat(),
    val alpha: Float = Random.nextDouble(0.4, 1.0).toFloat(),
    val color: Color = Color.White
)

private class StarLayer(
    count: Int,
    val speedFactor: Float
) {
    val stars = List(count) { Star() }  // теперь каждая звезда уникальна
}
