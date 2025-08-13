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

/**
 * Плавно дрейфующие пузырьки на градиенте.
 */
@Composable
fun BubbleFlowBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams
    val bubbles = remember { List(48) { Bubble() } }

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
        // 1. Белый сверху → цвет внизу
        drawRect(
            Brush.verticalGradient(
                colors = colors.asReversed(),
                startY = 0f,
                endY = size.height
            )
        )

        bubbles.forEach { b ->
            // 2. Движемся снизу вверх
            val visibleY = (b.y0 - time * b.speed) % (size.height * 2) + size.height * 1.5f

            drawCircle(
                color = b.color,
                radius = b.radius,
                center = Offset(b.x, visibleY)
            )
        }
    }
}

private data class Bubble(
    val x: Float = (0..1000).random().toFloat(),
    val y0: Float = (0..2000).random().toFloat(),
    val speed: Float = (50..200).random().toFloat(),
    val radius: Float = (28..64).random().toFloat(),
    val color: Color = Color.White.copy(alpha = 0.15f)
)