package com.example.presentationofbackgrounds.backgrounds.dinamic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import com.example.presentationofbackgrounds.backgrounds.rememberFrameTime
import kotlin.random.Random

@Composable
fun StarfieldParallaxBackground(
    variant: BackgroundVariant,
    fps30: Boolean = false
) {
    val colors = variant.colorParams
    val frame = rememberFrameTime(fps30)
    // 3 слоя звёзд с разной плотностью и скоростью
    val layers = remember {
        listOf(
            StarLayer(20, 0.15f),   // медленные, крупные
            StarLayer(40, 0.30f),   // средние
            StarLayer(70, 0.50f)    // быстрые, мелкие
        )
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

        val t = frame / 1_000_000_000f
        val width = size.width
        val height = size.height

        // 2. рисуем каждый слой
        layers.forEach { layer ->
            val speedPx = layer.speedFactor * width * 0.05f  // px в секунду
            val offsetX = (t * speedPx) % width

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