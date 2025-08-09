package com.example.presentationofbackgrounds.backgrounds.statics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Paint
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlin.random.Random

@Composable
fun NebulaBackground(variant: BackgroundVariant) {
    val palette = variant.colorParams
    val stableSeed = variant.colorParams.hashCode()
    val noise = remember(stableSeed) { FloatArray(512) { Random(stableSeed).nextFloat() } }

    Canvas(Modifier.fillMaxSize()) {
        val w = size.width.toInt()
        val h = size.height.toInt()
        val img = ImageBitmap(w, h)
        val c = Canvas(img)
        val paint = Paint()

        for (y in 0 until h step 2) {
            for (x in 0 until w step 2) {
                val nx = (x * 0.004f).toInt().coerceIn(0, noise.lastIndex)
                val ny = (y * 0.004f).toInt().coerceIn(0, noise.lastIndex)
                val v = noise[nx] * noise[ny] * 0.5f + 0.5f
                val idx = ((v * (palette.size - 1))).toInt()
                paint.color = palette[idx.coerceIn(0, palette.lastIndex)]
                c.drawRect(x.toFloat(), y.toFloat(), x + 2f, y + 2f, paint)
            }
        }
        drawImage(img)
        // виньетка
        drawRect(
            Brush.radialGradient(
                0.0f to Color.Transparent,
                0.7f to Color.Transparent,
                1.0f to Color.Black.copy(alpha = 0.55f)
            )
        )
    }
}