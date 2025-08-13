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
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay

@Composable
fun RotatingSpiralBackground(
    variant: BackgroundVariant
) {
    val colors = variant.colorParams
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
        drawRect(Brush.radialGradient(colors))
        rotate(degrees = time * 5f) {
            drawRect(
                brush = Brush.sweepGradient(colors),
                topLeft = Offset.Zero,
                size = size
            )
        }
    }
}