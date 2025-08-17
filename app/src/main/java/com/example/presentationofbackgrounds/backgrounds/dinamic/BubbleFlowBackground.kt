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

/**
 * Плавно дрейфующие пузырьки на градиенте с адаптивной плотностью.
 * Количество пузырьков теперь зависит от физического размера экрана (в dp), а не от пикселей.
 */
@Composable
fun BubbleFlowBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams

    // Создаем состояние для времени
    var time by remember { mutableFloatStateOf(System.nanoTime() / 1_000_000_000f) }

    // Состояние для хранения размера Canvas в dp
    var canvasSizeDp by remember { mutableStateOf(IntSize.Zero) }

    // Состояние для хранения списка пузырьков
    var bubbles by remember { mutableStateOf<List<Bubble>>(emptyList()) }

    // Получаем плотность экрана
    val density = LocalDensity.current.density

    // Запускаем эффект для обновления времени
    LaunchedEffect(Unit) {
        while (true) {
            delay(32) // ~31 FPS
            time = System.nanoTime() / 1_000_000_000f
        }
    }

    // Обновляем список пузырьков при изменении размера
    LaunchedEffect(canvasSizeDp) {
        val bubbleCount = canvasSizeDp.width * canvasSizeDp.height / 7000

        bubbles = List(bubbleCount) { Bubble() }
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
                (b.y0 * size.height - time * b.speed) % (size.height * 2) + size.height * 1.5f

            drawCircle(
                color = b.color,
                radius = b.radius * density,
                center = Offset(b.x * size.width, visibleY)
            )
        }
    }
}

private data class Bubble(
    val x: Float = Random.nextFloat(),
    val y0: Float = Random.nextFloat() * 2,
    val speed: Float = (50..200).random().toFloat(),
    val radius: Float = (16..32).random().toFloat(),
    val color: Color = Color.White.copy(alpha = 0.15f)
)