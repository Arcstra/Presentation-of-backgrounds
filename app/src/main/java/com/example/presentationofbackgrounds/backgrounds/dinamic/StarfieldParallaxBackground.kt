package com.example.presentationofbackgrounds.backgrounds.dinamic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun StarfieldParallaxBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams

    // Создаем состояние для времени
    var time by remember { mutableFloatStateOf(System.nanoTime() / 1_000_000_000f) }

    // Состояние для хранения размера Canvas в dp
    var canvasSizeDp by remember { mutableStateOf(IntSize.Zero) }

    // Состояние для хранения слоев звезд
    var layers by remember { mutableStateOf<List<StarLayer>>(emptyList()) }

    // Получаем плотность экрана
    val density = LocalDensity.current.density

    // Запускаем эффект для обновления времени
    LaunchedEffect(Unit) {
        while (true) {
            delay(32) // ~31 FPS
            time = System.nanoTime() / 1_000_000_000f
        }
    }

    // Обновляем слои при изменении размера
    LaunchedEffect(canvasSizeDp) {
        if (canvasSizeDp != IntSize.Zero) {
            val totalStars = canvasSizeDp.width * canvasSizeDp.height / 8000

            // Распределяем звезды между слоями пропорционально
            val layer1Count = (totalStars * 0.4f).toInt()
            val layer2Count = (totalStars * 0.8f).toInt()
            val layer3Count = (totalStars * 1.2f).toInt()

            layers = listOf(
                StarLayer(layer1Count, 0.15f),
                StarLayer(layer2Count, 0.30f),
                StarLayer(layer3Count, 0.50f)
            )
        }
    }

    Canvas(
        Modifier
            .fillMaxSize()
            .onSizeChanged { size ->
                // Конвертируем размеры из px в dp
                val widthDp = (size.width / density).toInt()
                val heightDp = (size.height / density).toInt()
                canvasSizeDp = IntSize(widthDp, heightDp)
            }
    ) {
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
            // Скорость теперь в dp в секунду, конвертируем в px
            val speedPx = layer.speedFactor * width * 0.05f
            val offsetX = (time * speedPx) % width

            layer.stars.forEach { star ->
                // Позиции хранятся в dp, конвертируем в px для рисования
                val x = (star.x * width + offsetX) % width
                val y = star.y * height

                drawCircle(
                    color = star.color,
                    radius = star.radius * density,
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
    val radius: Float = Random.nextDouble(1.0, 2.0).toFloat(),
    val alpha: Float = Random.nextDouble(0.4, 1.0).toFloat(),
    val color: Color = Color.White
)

private class StarLayer(
    count: Int,
    val speedFactor: Float
) {
    val stars = List(count) { Star() }  // теперь каждая звезда уникальна
}