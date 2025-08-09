package com.example.presentationofbackgrounds.backgrounds.statics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant

@Composable
fun ConcentricRingsBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams.take(3)

    Canvas(Modifier.fillMaxSize()) {
        val r = size.minDimension / 2
        val rings = 40
        val step = (r * 0.92f) / rings
        for (i in 0..rings) {
            drawCircle(
                color = colors[i % colors.size].copy(alpha = 1f - i * 0.023f),
                radius = r - i * step,
                style = Stroke(width = 2.dp.toPx())
            )
        }
        drawCircle(
            Brush.radialGradient(
                0.0f to Color.Transparent,
                0.4f to Color.Black.copy(alpha = 0.18f),
                1.0f to Color.Transparent
            ),
            radius = r * 0.55f
        )
    }
}