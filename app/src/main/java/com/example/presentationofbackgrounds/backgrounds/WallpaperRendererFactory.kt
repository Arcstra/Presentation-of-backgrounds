package com.example.presentationofbackgrounds.backgrounds

import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer

/**
 * Фабрика для создания рендерера обоев
 */
interface WallpaperRendererFactory {
    /**
     * Создает рендерер с указанными параметрами
     * @param width Ширина области рисования
     * @param height Высота области рисования
     * @param colors Цвета градиента в формате ARGB
     * @return Готовый рендерер
     */
    fun createRenderer(width: Int, height: Int, density: Float, colors: IntArray): WallpaperRenderer
}