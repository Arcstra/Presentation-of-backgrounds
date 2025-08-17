package com.example.presentationofbackgrounds.wallpaperengine

import android.graphics.Canvas

/**
 * Базовый интерфейс для всех типов рендереров обоев
 * Позволяет создавать разные типы обоев с единой структурой
 */
interface WallpaperRenderer {
    /**
     * Обновляет внутреннее состояние анимации (время и т.д.)
     * Вызывается перед каждым кадром
     */
    fun updateTime()

    /**
     * Основной метод рисования
     * @param canvas Canvas, на котором нужно нарисовать обои
     */
    fun draw(canvas: Canvas)

    /**
     * Вызывается при изменении размеров поверхности
     * @param width Новая ширина
     * @param height Новая высота
     */
    fun onSurfaceChanged(width: Int, height: Int)

    /**
     * Вызывается при изменении видимости обоев
     * @param visible Видны ли обои в данный момент
     */
    fun onVisibilityChanged(visible: Boolean)

    /**
     * Освобождает ресурсы при уничтожении
     */
    fun onDestroy()
}