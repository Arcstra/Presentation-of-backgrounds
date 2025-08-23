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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay
import kotlin.math.sin
import kotlin.random.Random

private const val DELTA_TIME = 0.032f
private const val MAX_RADIUS_FLAKE = 5.5

@Composable
fun SnowFallBackground(variant: BackgroundVariant) {
    val colors = variant.colorParams

    var time by remember { mutableFloatStateOf(0f) }

    // Снежинки
    var snowflakes by remember { mutableStateOf<List<Snowflake>>(emptyList()) }

    // Запускаем эффект для обновления времени
    LaunchedEffect(Unit) {
        while (true) {
            delay(32) // ~31 FPS
            time += DELTA_TIME
            val updatedSnowflakes = snowflakes.map { flake ->
                // 1. Нелинейное изменение Y:
                //    - Основное падение + колебания скорости из-за турбулентности
                val speedVariation = sin(
                    time * 1.2f + flake.windOffset * 2.5f
                ) * 40f * (0.8.dp / flake.radius)  // Мелкие сильнее колеблются

                // X колеблется с помощью синусоид (упрощённая замена шума Перлина)
                val windEffect =
                    sin(time * 0.4f + flake.windOffset) * 56f + // Основное колебание
                            sin(time * 1.6f + flake.windOffset * 2) * 24f // Дополнительное "дрожание"

                flake.copy(
                    x = windEffect * (4.dp / flake.radius),
                    y = flake.y + (flake.speed + speedVariation) * DELTA_TIME
                )
            }
            snowflakes = updatedSnowflakes
        }
    }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .onSizeChanged { size ->
                snowflakes = List(size.width * size.height / 10_000) { Snowflake() }
            }
    ) {
        // Фон
        drawRect(
            Brush.verticalGradient(colors)
        )

        val yOffset = MAX_RADIUS_FLAKE.dp.toPx()
        // Снежинки
        snowflakes.forEach { flake ->
            drawCircle(
                flake.color,
                radius = flake.radius.toPx(),
                center = Offset(
                    flake.x0 * size.width + flake.x,
                    (flake.y - flake.y0 * size.height) % (size.height + yOffset * 2) - yOffset
                )
            )
        }
    }
}

private data class Snowflake(
    val x0: Float = Random.nextFloat(),
    var x: Float = 0f,
    val y0: Float = Random.nextFloat(),
    var y: Float = 0f,
    val speed: Float = Random.nextDouble(24.0, 60.0).toFloat(),
    val windOffset: Float = Random.nextFloat() * 3f,
    val radius: Dp = Random.nextDouble(2.0, MAX_RADIUS_FLAKE).dp,
    val color: Color = Color(
        Random.nextDouble(0.95, 1.0).toFloat(),
        Random.nextDouble(0.95, 1.0).toFloat(),
        Random.nextDouble(0.95, 1.0).toFloat(),
        Random.nextDouble(0.5, 1.0).toFloat()
    )
)