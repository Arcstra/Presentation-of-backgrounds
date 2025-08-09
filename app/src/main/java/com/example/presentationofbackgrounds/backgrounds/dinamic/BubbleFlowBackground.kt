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

/**
 * Плавно дрейфующие пузырьки на градиенте.
 */
@Composable
fun BubbleFlowBackground(
    variant: BackgroundVariant,
    fps30: Boolean = false
) {
    val colors = variant.colorParams
    val frame = rememberFrameTime(fps30)
    val bubbles = remember { List(16) { Bubble() } }

    Canvas(Modifier.fillMaxSize()) {
        // 1. Белый сверху → цвет внизу
        drawRect(
            Brush.verticalGradient(
                colors = colors.asReversed(),
                startY = 0f,
                endY = size.height
            )
        )

        val t = frame / 1_000_000_000f
        bubbles.forEach { b ->
            // 2. Движемся снизу вверх
            val y = (b.y0 - t * b.speed) % size.height
            val visibleY = if (y < 0) y + size.height else y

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
    val radius: Float = (20..64).random().toFloat(),
    val color: Color = Color.White.copy(alpha = 0.15f)
)