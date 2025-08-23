package com.example.presentationofbackgrounds.wallpaperengine.renderers

import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import kotlin.math.sin
import kotlin.random.Random

private const val MAX_RADIUS_FLAKE = 5.5


/**
 * Рендерер для динамического фона "Падающие снежинки" (SnowfallBackground)
 * Реализует анимацию множества круглых снежинок, плавно падающих по плавной траектории
 */
class SnowFallRenderer(
    private var width: Int,
    private var height: Int,
    private val density: Float, // Коэффициент плотности экрана
    private val gradientColors: IntArray
) : WallpaperRenderer {
    // Текущее время в секундах для анимации
    private var time = System.nanoTime() / 1_000_000_000f
    private var deltaTime = 0.032f

    // Список снежинок
    private var snowflakes = mutableListOf<Snowflake>()

    // Отступ
    private val yOffset = MAX_RADIUS_FLAKE.toFloat() * density

    override fun updateTime() {
        val newTime = System.nanoTime() / 1_000_000_000f
        deltaTime = newTime - time
        time = newTime
    }

    override fun draw(canvas: Canvas) {
        // 1. Рисуем градиентный фон
        drawGradientBackground(canvas)

        // 2. Рисуем снежинки
        val paint = Paint().apply {
            isAntiAlias = true
        }

        updateSnowflakes()
        snowflakes.forEach { flake ->
            // Рисуем снежинку
            paint.color = flake.color
            paint.alpha = (flake.alpha * 255).toInt()
            canvas.drawCircle(
                flake.x0 * width + flake.x,
                (flake.y - flake.y0 * height) % (height + yOffset * 2) - yOffset,
                flake.radius * density,
                paint
            )
        }
    }

    private fun updateSnowflakes() {
        snowflakes = snowflakes.map { flake ->
            // 1. Нелинейное изменение Y:
            //    - Основное падение + колебания скорости из-за турбулентности
            val speedVariation = sin(
                time * 1.2f + flake.windOffset * 2.5f
            ) * 40f * (0.8f / flake.radius)  // Мелкие сильнее колеблются

            // X колеблется с помощью синусоид (упрощённая замена шума Перлина)
            val windEffect =
                sin(time * 0.4f + flake.windOffset) * 56f + // Основное колебание
                        sin(time * 1.6f + flake.windOffset * 2) * 24f // Дополнительное "дрожание"

            flake.copy(
                x = windEffect * (4f / flake.radius),
                y = flake.y + (flake.speed + speedVariation) * deltaTime
            )
        }.toMutableList()
    }

    private fun drawGradientBackground(canvas: Canvas) {
        // Создаем вертикальный градиент
        val gradient = LinearGradient(
            0f, 0f, 0f, height.toFloat(),
            gradientColors,
            null,
            Shader.TileMode.CLAMP
        )
        val paint = Paint().apply {
            isAntiAlias = true
        }
        paint.shader = gradient
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)
    }

    override fun onSurfaceChanged(width: Int, height: Int) {
        // Сохраняем текущее время
        val currentTime = this.time
        this.width = width
        this.height = height

        // Пересоздаем снежинки в соответствии с новым размером
        createSnowflakes(width, height)

        // Восстанавливаем время
        this.time = currentTime
    }

    private fun createSnowflakes(width: Int, height: Int) {
        snowflakes.clear()

        // Рассчитываем количество снежинок на основе площади экрана
        val totalSnowflakes = width * height / 10000

        repeat(totalSnowflakes) {
            snowflakes.add(Snowflake())
        }
    }

    override fun onVisibilityChanged(visible: Boolean) {
        // Можно добавить специфическую логику при изменении видимости
    }

    override fun onDestroy() {
        snowflakes.clear()
    }

    // Внутренние классы
    private data class Snowflake(
        val x0: Float = Random.nextFloat(),
        var x: Float = 0f,
        val y0: Float = Random.nextFloat(),
        var y: Float = 0f,
        val speed: Float = Random.nextDouble(24.0, 60.0).toFloat(),
        val windOffset: Float = Random.nextFloat() * 3f,
        val radius: Float = Random.nextDouble(2.0, MAX_RADIUS_FLAKE).toFloat(),
        val color: Int = Color(
            Random.nextDouble(0.95, 1.0).toFloat(),
            Random.nextDouble(0.95, 1.0).toFloat(),
            Random.nextDouble(0.95, 1.0).toFloat()
        ).toArgb(),
        val alpha: Float = Random.nextDouble(0.5, 1.0).toFloat()
    )
}