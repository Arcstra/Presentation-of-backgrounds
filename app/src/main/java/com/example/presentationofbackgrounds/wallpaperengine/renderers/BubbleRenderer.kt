package com.example.presentationofbackgrounds.wallpaperengine.renderers

import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import kotlin.random.Random

/**
 * Рендерер для динамического фона "Пузырьки" (BubbleFlowBackground)
 * Теперь учитывает плотность экрана для одинаковой плотности элементов на всех устройствах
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

    // Текущее время в секундах для анимации
    private var time = System.nanoTime() / 1_000_000_000f

    // Пузырьки (их количество теперь зависит от физического размера экрана)
    private val bubbles = MutableList(
        calculateBubbleCount()
    ) { createBubble() }

    override fun updateTime() {
        time = System.nanoTime() / 1_000_000_000f
    }

    override fun draw(canvas: Canvas) {
        // 1. Рисуем градиентный фон (белый сверху → цвет внизу)
        drawGradientBackground(canvas)

        // 2. Рисуем каждый пузырек
        bubbles.forEach { bubble ->
            // Движемся снизу вверх
            val visibleYDp =
                (bubble.y0 * height - time * bubble.speed) % (height * 2) + height * 1.5f

            val paint = Paint().apply {
                isAntiAlias = true
                color = bubble.color.toInt()
                alpha = (bubble.alpha * 256).toInt()
            }

            // Радиус тоже в dp, конвертируем в px
            val radiusPx = bubble.radius * density

            canvas.drawCircle(bubble.x * width, visibleYDp, radiusPx, paint)
        }
    }

    private fun drawGradientBackground(canvas: Canvas) {
        // Создаем вертикальный градиент (сверху цвет → белый внизу)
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
        val bubbleCount = (widthDp * heightDp / 7000).toInt()
        return bubbleCount
    }

    // Вспомогательные классы
    private data class Bubble(
        var x: Float,
        var y0: Float,
        val speed: Float,
        val radius: Float,
        val color: Long,
        val alpha: Float
    )

    private fun createBubble(): Bubble {
        return Bubble(
            x = Random.nextFloat(),
            y0 = Random.nextFloat() * 2,
            speed = (50..200).random().toFloat(),
            radius = (16..32).random().toFloat(), // 16..32 dp
            color = 0xFFFFFFFF, // Белый
            alpha = 0.15f
        )
    }
}