package com.example.presentationofbackgrounds.wallpaperengine.renderers

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.RadialGradient
import android.graphics.Shader
import android.util.Log
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import kotlin.math.sin
import kotlin.random.Random

private const val MAX_RADIUS_BUBBLES = 32

/**
 * Рендерер для динамического фона "Пузырьки" (BubbleFlowBackground)
 * Теперь соответствует улучшенной Composable версии с радиальными градиентами и естественным движением
 */
class BubbleRenderer(
    private var width: Int,
    private var height: Int,
    private val density: Float, // Коэффициент плотности экрана
    private val gradientColors: IntArray
) : WallpaperRenderer {
    // Конвертируем размеры в dp (density-independent pixels)
    private var widthDp = width / density
    private var heightDp = height / density

    // Отступ от краёв экрана
    private val yOffset = MAX_RADIUS_BUBBLES * density

    // Текущее время в секундах для анимации
    private var time = 0f
    private var oldTime = System.nanoTime() / 1_000_000_000f

    // Пузырьки (их количество теперь зависит от физического размера экрана)
    private val bubbles = MutableList(
        calculateBubbleCount()
    ) { createBubble() }

    override fun updateTime() {
        val newTime = System.nanoTime() / 1_000_000_000f
        time += newTime - oldTime
        Log.d("deltaTime", (newTime - oldTime).toString())
        oldTime = newTime
    }

    override fun draw(canvas: Canvas) {
        // 1. Рисуем градиентный фон (цвет сверху → белый внизу)
        drawGradientBackground(canvas)

        // 2. Рисуем каждый пузырек
        bubbles.forEach { bubble ->
            // Движемся снизу вверх
            val visibleY =
                (time * bubble.speed - bubble.y0 * height) % (height + yOffset * 2) * (-1) + height + yOffset

            // Горизонтальный сдвиг с использованием синуса (как в Composable версии)
            val horizontalOffset =
                sin(time * bubble.speed * 0.12f + bubble.phase) / bubble.radius / bubble.radius * 4000f
            val centerX = bubble.x * width + horizontalOffset

            // Рисуем пузырек с радиальным градиентом
            drawBubbleWithGradient(canvas, bubble, centerX, visibleY)
        }
    }

    private fun drawBubbleWithGradient(
        canvas: Canvas,
        bubble: Bubble,
        centerX: Float,
        centerY: Float
    ) {
        // Создаем радиальный градиент для пузырька
        val radiusPx = bubble.radius * density

        // Создаем цвета с правильной прозрачностью
        val colors = intArrayOf(
            Color.argb(
                ((bubble.alpha - 0.05f) * 255).toInt(),
                255, 255, 255
            ),
            Color.argb(
                ((bubble.alpha + 0.05f) * 255).toInt(),
                255, 255, 255
            )
        )

        // Позиции цветов в градиенте (0.0 - центр, 1.0 - край)
        val stops = floatArrayOf(0.0f, 1.0f)

        val radialGradient = RadialGradient(
            centerX,
            centerY,
            radiusPx,
            colors,
            stops,
            Shader.TileMode.CLAMP
        )

        val paint = Paint().apply {
            isAntiAlias = true
            shader = radialGradient
        }

        canvas.drawCircle(centerX, centerY, radiusPx, paint)
    }

    private fun drawGradientBackground(canvas: Canvas) {
        // Создаем вертикальный градиент (цвет сверху → белый внизу)
        // Обратите внимание: в Compose используется colors.asReversed(), поэтому здесь тоже переворачиваем
        val reversedColors = IntArray(gradientColors.size)
        for (i in gradientColors.indices) {
            reversedColors[i] = gradientColors[gradientColors.size - 1 - i]
        }
        val gradient = LinearGradient(
            0f, 0f, 0f, height.toFloat(),
            reversedColors,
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
        // Обновляем размеры в dp
        this.width = width
        this.height = height
        this.widthDp = width / density
        this.heightDp = height / density
        // Пересчитываем количество пузырьков только если изменение значительное
        val newBubbleCount = calculateBubbleCount()
        // Добавляем новые пузырьки, если их стало больше
        if (newBubbleCount > bubbles.size) {
            repeat(newBubbleCount - bubbles.size) {
                bubbles.add(createBubble())
            }
        }
        // Удаляем лишние пузырьки, если их стало меньше
        else if (newBubbleCount < bubbles.size) {
            bubbles.subList(newBubbleCount, bubbles.size).clear()
        }
        // Восстанавливаем время
        this.time = currentTime
    }

    override fun onVisibilityChanged(visible: Boolean) {
        // Можно добавить специфическую логику при изменении видимости
    }

    override fun onDestroy() {
        // Освобождаем ресурсы, если необходимо
    }

    /**
     * Рассчитывает количество пузырьков на основе физического размера экрана (в dp)
     * Использует эмпирическую константу 7000, подобранную для оптимальной плотности
     */
    private fun calculateBubbleCount(): Int {
        val bubbleCount = (widthDp * heightDp / 10_000).toInt()
        return bubbleCount
    }

    // Вспомогательные классы
    private data class Bubble(
        var x: Float,
        var y0: Float,
        val speed: Float,
        val radius: Float,
        val alpha: Float,
        val phase: Float
    )

    private fun createBubble(): Bubble {
        val radius = Random.nextDouble(16.0, MAX_RADIUS_BUBBLES.toDouble()).toFloat()
        val speed = 1600 / (radius - 10) // Соответствует улучшенной версии Composable
        return Bubble(
            x = Random.nextFloat(),
            y0 = Random.nextFloat(),
            speed = speed,
            radius = radius,
            alpha = Random.nextDouble(0.1, 0.2).toFloat(),
            phase = Random.nextFloat() * 2 * Math.PI.toFloat()
        )
    }
}