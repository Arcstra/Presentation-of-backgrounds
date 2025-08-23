package com.example.presentationofbackgrounds.wallpaperengine

import android.content.Context
import android.graphics.Canvas
import android.service.wallpaper.WallpaperService
import android.view.SurfaceHolder
import androidx.compose.ui.graphics.toArgb
import com.example.presentationofbackgrounds.backgrounds.Background
import com.example.presentationofbackgrounds.backgrounds.Backgrounds

class WallpaperService : WallpaperService() {

    companion object {
        private const val PREFS_NAME = "wallpaper_settings"
        private const val PREF_WALLPAPER_INDEX = "wallpaper_index"
        private const val PREF_VARIANT = "variant"
    }

    override fun onCreateEngine(): Engine {
        return UniversalWallpaperEngine()
    }

    inner class UniversalWallpaperEngine : Engine() {

        // Флаг для управления анимацией
        private var animationRunning = false

        // Поток для анимации
        private lateinit var drawThread: Thread

        // Текущий рендерер
        private var renderer: WallpaperRenderer? = null

        // Размеры экрана
        private var width = 0
        private var height = 0
        private var density = 0f

        // Текущий фон и вариант
        private var currentBackground: Background = Backgrounds.all[0]
        private var currentVariantIndex = 0

        override fun onCreate(surfaceHolder: SurfaceHolder) {
            super.onCreate(surfaceHolder)
            setTouchEventsEnabled(true)

            // Загружаем настройки при создании
            loadSettings()
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)
            renderer?.onVisibilityChanged(visible)

            if (visible) {
                loadSettings()
                createRenderer()
                renderer?.onSurfaceChanged(width, height)
                startAnimation()
            } else {
                stopAnimation()
            }
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            this.width = width
            this.height = height

            // Получаем плотность экрана
            density = resources.displayMetrics.density

            // Обновляем рендерер при изменении размеров
            createRenderer()
            renderer?.onSurfaceChanged(width, height)
        }

        override fun onDestroy() {
            super.onDestroy()
            stopAnimation()
            renderer?.onDestroy()
            renderer = null
        }

        private fun startAnimation() {
            if (animationRunning) return

            animationRunning = true
            drawThread = Thread {
                while (animationRunning) {
                    // Обновляем время (~60 FPS)
                    Thread.sleep(32)

                    // Обновляем состояние анимации
                    renderer?.updateTime()

                    // Рисуем
                    draw()
                }
            }
            drawThread.start()
        }

        private fun stopAnimation() {
            if (!animationRunning) return

            animationRunning = false
            try {
                drawThread.join()
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }

        private fun draw() {
            val holder = surfaceHolder
            var canvas: Canvas? = null

            try {
                canvas = holder.lockCanvas()
                if (canvas != null && renderer != null) {
                    renderer?.draw(canvas)
                }
            } finally {
                if (canvas != null) {
                    holder.unlockCanvasAndPost(canvas)
                }
            }
        }

        private fun loadSettings() {
            val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val wallpaperIndex = prefs.getInt(PREF_WALLPAPER_INDEX, 0)
            currentVariantIndex = prefs.getInt(PREF_VARIANT, 0)

            // Находим соответствующий фон в Backgrounds.all
            currentBackground = Backgrounds.all[wallpaperIndex]
        }

        private fun createRenderer() {
            // Создаем рендерер на основе типа фона
            renderer = currentBackground.renderer.createRenderer(
                width,
                height,
                density,
                currentBackground.variants[currentVariantIndex].colorParams.map { it.toArgb() }
                    .toIntArray()
            )
        }
    }
}