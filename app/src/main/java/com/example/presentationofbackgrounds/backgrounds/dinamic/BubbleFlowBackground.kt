package com.example.presentationofbackgrounds.backgrounds.dinamic

import android.util.Log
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
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

private const val MAX_RADIUS_BUBBLES = 32

/**
 * Плавно дрейфующие пузырьки на градиенте с адаптивной плотностью.
 * Количество пузырьков теперь зависит от физического размера экрана (в dp), а не от пикселей.
 */
@Composable
fun BubbleFlowBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams

    // Создаем состояние для времени
    var time by remember { mutableFloatStateOf(0f) }

    // Состояние для хранения списка пузырьков
    var bubbles by remember { mutableStateOf<List<Bubble>>(emptyList()) }

    // Получаем плотность экрана
    val density = LocalDensity.current.density

    // Отступ от краёв экрана
    val yOffset = MAX_RADIUS_BUBBLES * density

    // Запускаем эффект для обновления времени
    LaunchedEffect(Unit) {
        var oldTime = System.nanoTime() / 1_000_000_000f
        while (true) {
            delay(32) // ~31 FPS
            val newTime = System.nanoTime() / 1_000_000_000f
            time += newTime - oldTime
            Log.i("deltaTime", (newTime - oldTime).toString())
            oldTime = newTime
        }
    }

    Canvas(
        Modifier
            .fillMaxSize()
            .onSizeChanged { size ->
                // Конвертируем размеры из px в dp
                val widthDp = (size.width / density).toInt()
                val heightDp = (size.height / density).toInt()

                val bubbleCount = widthDp * heightDp / 10_000

                bubbles = List(bubbleCount) { Bubble() }
            }
    ) {
        // 1. Белый сверху → цвет внизу
        drawRect(
            Brush.verticalGradient(
                colors = colors.asReversed(),
                startY = 0f,
                endY = size.height
            )
        )

        // 2. Рисуем пузырьки
        bubbles.forEach { b ->
            // Движемся снизу вверх
            val visibleY =
                (time * b.speed - b.y0 * size.height) % (size.height + yOffset * 2) * (-1) + size.height + yOffset
            val horizontalOffset =
                sin(time * b.speed * 0.12f + b.phase) / b.radius / b.radius * 4000f
            val centerX = b.x * size.width + horizontalOffset

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        // Центр - самый прозрачный
                        Color.White.copy(alpha = b.alpha - 0.05f),
                        // Край - наименее прозрачный (имитация блика)
                        Color.White.copy(alpha = b.alpha + 0.05f)
                    ),
                    center = Offset(centerX, visibleY),
                    radius = b.radius * density
                ),
                center = Offset(centerX, visibleY),
                radius = b.radius * density
            )
        }
    }
}

private data class Bubble(
    val x: Float = Random.nextFloat(),
    val y0: Float = Random.nextFloat(),
    val radius: Float = Random.nextDouble(16.0, MAX_RADIUS_BUBBLES.toDouble()).toFloat(),
    val speed: Float = 1600 / (radius - 10),
    val alpha: Float = Random.nextDouble(0.1, 0.2).toFloat(),
    val phase: Float = Random.nextFloat() * 2 * Math.PI.toFloat()
)