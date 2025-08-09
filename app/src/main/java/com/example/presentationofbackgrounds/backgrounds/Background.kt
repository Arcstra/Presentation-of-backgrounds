package com.example.presentationofbackgrounds.backgrounds

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.example.presentationofbackgrounds.R

// 1) перечисление типов
enum class BackgroundType {
    STATIC,        // просто картинка / градиент
    DYNAMIC,       // бесконечная анимация
    INTERACTIVE,   // реагирует на жесты
    EXPERIMENTAL   // шейдеры, камера и т.д.
}

// 2) один вариант конкретного фона
data class BackgroundVariant(
    val colorParams: List<Color>,    // список цветов или пусто
    // val shapeParams: ShapeParams, // список строк-параметров (можно enum)
    @StringRes val name: Int = R.string.mono_static_name,               // "Лава"
    @StringRes val description: Int = R.string.mono_static_description, // "Плавящиеся круги..."
)

// 3) корневой объект «Фон»
data class Background(
    val id: String,                       // "lava_001"
    val type: BackgroundType,
    val variants: List<BackgroundVariant>,// все варианты
    // функция-строитель: получает на вход выбранный вариант
    // и возвращает @Composable экран-фон
    val content: @Composable (variant: BackgroundVariant, fps30: Boolean) -> Unit
)