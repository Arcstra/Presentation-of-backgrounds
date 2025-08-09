package com.example.presentationofbackgrounds.backgrounds.dinamic

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import com.example.presentationofbackgrounds.backgrounds.rememberFrameTime

@Composable
fun RotatingSpiralBackground(
    variant: BackgroundVariant,
    fps30: Boolean = false
) {
    val colors = variant.colorParams
    val frame = rememberFrameTime(fps30)   // <- используем параметр
    Canvas(Modifier.fillMaxSize()) {
        drawRect(Brush.radialGradient(colors))
        val t = frame / 1_000_000_000f
        rotate(degrees = t * 5) {
            drawRect(
                brush = Brush.sweepGradient(colors),
                topLeft = Offset.Zero,
                size = size
            )
        }
    }
}