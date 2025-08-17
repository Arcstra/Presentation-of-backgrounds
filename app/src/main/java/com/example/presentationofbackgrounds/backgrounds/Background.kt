package com.example.presentationofbackgrounds.backgrounds

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 1) перечисление типов
enum class BackgroundType {
    DYNAMIC,       // бесконечная анимация
    INTERACTIVE,   // реагирует на жесты
    EXPERIMENTAL   // шейдеры, камера и т.д.
}

// 2) один вариант конкретного фона
data class BackgroundVariant(
    val colorParams: List<Color>,    // список цветов или пусто
    // val shapeParams: ShapeParams, // список строк-параметров (можно enum)
    @StringRes val name: Int,               // "Лава"
    @StringRes val description: Int, // "Плавящиеся круги..."
)

// 3) корневой объект «Фон»
data class Background(
    val id: String,                       // "lava_001"
    val type: BackgroundType,
    val variants: List<BackgroundVariant>,// все варианты
    val renderer: WallpaperRendererFactory,
    // функция-строитель: получает на вход выбранный вариант
    // и возвращает @Composable экран-фон
    val content: @Composable (variant: BackgroundVariant) -> Unit
)