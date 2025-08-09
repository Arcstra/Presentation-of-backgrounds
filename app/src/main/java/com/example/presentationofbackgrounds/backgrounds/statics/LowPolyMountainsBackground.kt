package com.example.presentationofbackgrounds.backgrounds.statics

import android.graphics.PointF
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlin.random.Random

@Composable
fun LowPolyMountainsBackground(variant: BackgroundVariant) {
    val skyColors = variant.colorParams.take(3)
    val landColors = variant.colorParams.drop(3).take(3)
    val seed = variant.colorParams.hashCode()

    // --- НОВОЕ: Относительные параметры ---
    val relativeBaseLine = 0.5f // Базовая линия на 60% от высоты Canvas
    val maxRelativeHeight = 250f // Максимальная высота гор как доля от высоты Canvas
    // ---------------------------------------

    // Точки хранятся как нормализованные координаты (0‥1)
    // Но теперь y будет представлять смещение от базовой линии вниз
    val peaks = remember(seed) {
        val rnd = Random(seed)
        List(8) { i ->
            PointF(
                i / 7f, // x нормализованная (0..1)
                // y теперь представляет долю от maxRelativeHeight
                rnd.nextFloat() * maxRelativeHeight
            )
        }
    }
    Canvas(Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val absoluteBaseLineY = h * relativeBaseLine // Абсолютная Y-координата базовой линии

        // 1. небо
        drawRect(Brush.verticalGradient(skyColors))
        // 2. горы
        for (i in 0 until peaks.size - 1) {
            val color = landColors[i % landColors.size]
            val p1 = peaks[i]
            val p2 = peaks[i + 1]
            drawPath(
                path = Path().apply {
                    moveTo(p1.x * w, h) // Нижняя точка слева
                    // Верхняя точка слева: базовая линия минус высота
                    lineTo(p1.x * w, absoluteBaseLineY - p1.y)
                    // Верхняя точка справа: базовая линия минус высота
                    lineTo(p2.x * w, absoluteBaseLineY - p2.y)
                    lineTo(p2.x * w, h) // Нижняя точка справа
                    close()
                },
                brush = Brush.linearGradient(
                    colors = listOf(color, color.copy(alpha = .4f)),
                    // Градиент от вершины горы до нижней границы
                    start = Offset(0f, absoluteBaseLineY - p1.y),
                    end = Offset(0f, h)
                )
            )
        }
    }
}