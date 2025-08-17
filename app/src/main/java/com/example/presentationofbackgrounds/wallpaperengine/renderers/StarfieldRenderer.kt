package com.example.presentationofbackgrounds.wallpaperengine.renderers

import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import kotlin.random.Random

/**
 * Рендерер для динамического фона "Звездное поле" (StarfieldParallaxBackground)
 * Теперь учитывает плотность экрана для одинаковой плотности элементов на всех устройствах
 */
class StarfieldRenderer(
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

    // Три слоя звёзд с разной плотностью и скоростью
    private val layers = createLayers()

    override fun updateTime() {
        time = System.nanoTime() / 1_000_000_000f
    }

    override fun draw(canvas: Canvas) {
        // 1. Рисуем градиентный фон
        drawGradientBackground(canvas)

        // 2. Рисуем каждый слой
        layers.forEach { layer ->
            // Скорость теперь в dp в секунду
            val speedDp = layer.speedFactor * width * 0.05f
            val offsetDp = (time * speedDp) % width

            layer.stars.forEach { star ->
                val xPx = (star.x * width + offsetDp) % width
                val yPx = star.y * height

                val paint = Paint().apply {
                    isAntiAlias = true
                    color = star.color.toInt()
                    alpha = (star.alpha * 255).toInt()
                }

                // Конвертируем из dp в px для рисования
                val radiusPx = star.radius * density

                canvas.drawCircle(xPx, yPx, radiusPx, paint)
            }
        }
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

        // Обновляем размеры в dp
        this.width = width
        this.height = height
        this.widthDp = width / density
        this.heightDp = height / density

        val totalStars = widthDp * heightDp / 8000

        repeat(3) { layer ->
            val layerCount = (totalStars * (0.4f + 0.4f * layer)).toInt()

            // Добавляем новые звезды, если их стало больше
            if (layerCount > layers[layer].stars.size) {
                repeat(layerCount - layers[layer].stars.size) {
                    layers[layer].stars.add(StarItem().star)
                }
            }
            // Удаляем лишние звезды, если их стало меньше
            else if (layerCount < layers[layer].stars.size) {
                layers[layer].stars.subList(layerCount, layers[layer].stars.size).clear()
            }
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
     * Создает слои звезд с количеством, зависящим от физического размера экрана (в dp)
     */
    private fun createLayers(): MutableList<StarLayer> {
        // Рассчитываем общее количество звезд на основе площади экрана в dp
        val totalStars = widthDp * heightDp / 8000

        // Распределяем звезды между слоями пропорционально
        val layer1Count = (totalStars * 0.4f).toInt()
        val layer2Count = (totalStars * 0.8f).toInt()
        val layer3Count = (totalStars * 1.2f).toInt()

        return mutableListOf(
            StarLayer(layer1Count, 0.15f),
            StarLayer(layer2Count, 0.30f),
            StarLayer(layer3Count, 0.50f)
        )
    }

    // Внутренние классы
    private data class Star(
        var x: Float,
        var y: Float,
        val radius: Float,
        val alpha: Float,
        val color: Long
    )

    private inner class StarLayer(
        count: Int,
        val speedFactor: Float
    ) {
        val stars = MutableList(count) {
            StarItem().star
        }
    }

    private inner class StarItem {
        val star = Star(
            x = Random.nextFloat(),
            y = Random.nextFloat(),
            radius = Random.nextDouble(1.0, 2.0).toFloat(), // 1.0..2.0 dp
            alpha = Random.nextDouble(0.4, 1.0).toFloat(),
            color = 0xFFFFFFFF // White
        )
    }
}