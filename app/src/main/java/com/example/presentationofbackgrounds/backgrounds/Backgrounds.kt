package com.example.presentationofbackgrounds.backgrounds

import androidx.compose.ui.graphics.Color
import com.example.presentationofbackgrounds.R
import com.example.presentationofbackgrounds.backgrounds.dinamic.BubbleFlowBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.SnakeCellsBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.SnowFallBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.StarfieldParallaxBackground
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import com.example.presentationofbackgrounds.wallpaperengine.renderers.BubbleRenderer
import com.example.presentationofbackgrounds.wallpaperengine.renderers.SnakeCellsRenderer
import com.example.presentationofbackgrounds.wallpaperengine.renderers.SnowFallRenderer
import com.example.presentationofbackgrounds.wallpaperengine.renderers.StarfieldRenderer

object Backgrounds {
    val all = listOf(
        Background(
            id = "bubble_dynamic",
            type = BackgroundType.DYNAMIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF3F51B5), Color(0xFF7986CB), Color(0xFFC5CAE9)),
                    name = R.string.bubble_ocean_name,
                    description = R.string.bubble_ocean_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF00796B), Color(0xFF26A69A), Color(0xFFB2DFDB)),
                    name = R.string.bubble_mint_name,
                    description = R.string.bubble_mint_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFBF360C), Color(0xFFFF7043), Color(0xFFFFCCBC)),
                    name = R.string.bubble_sunset_name,
                    description = R.string.bubble_sunset_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF4A148C), Color(0xFF9C27B0), Color(0xFFE1BEE7)),
                    name = R.string.bubble_nova_name,
                    description = R.string.bubble_nova_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF111111), // уголь
                        Color(0xFF424242), // графит
                        Color(0xFFAA00FF), // глубокый фиолет
                        Color(0xFFC0C0C0)  // серебристый акцент
                    ),
                    name = R.string.bubble_oil_name,
                    description = R.string.bubble_oil_desc
                ),
            ),
            renderer = object : WallpaperRendererFactory {
                override fun createRenderer(
                    width: Int,
                    height: Int,
                    density: Float,
                    colors: IntArray
                ): WallpaperRenderer {
                    return BubbleRenderer(width, height, density, colors)
                }
            },
            content = { variant ->
                BubbleFlowBackground(variant)
            }
        ),

        Background(
            id = "starfield_parallax",
            type = BackgroundType.DYNAMIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF000011), Color(0xFF0B0B2B)),
                    name = R.string.starfield_deep_space_name,
                    description = R.string.starfield_deep_space_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF1A0033), Color(0xFF4A148C)),
                    name = R.string.starfield_purple_void_name,
                    description = R.string.starfield_purple_void_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF001f3f), Color(0xFF0074D9)),
                    name = R.string.starfield_blue_nebula_name,
                    description = R.string.starfield_blue_nebula_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF003300), Color(0xFF006400)),
                    name = R.string.starfield_emerald_space_name,
                    description = R.string.starfield_emerald_space_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF330000), Color(0xFF8B0000)),
                    name = R.string.starfield_crimson_galaxy_name,
                    description = R.string.starfield_crimson_galaxy_desc
                )
            ),
            renderer = object : WallpaperRendererFactory {
                override fun createRenderer(
                    width: Int,
                    height: Int,
                    density: Float,
                    colors: IntArray
                ): WallpaperRenderer {
                    return StarfieldRenderer(width, height, density, colors)
                }
            },
            content = { variant ->
                StarfieldParallaxBackground(variant)
            }
        ),

        Background(
            id = "snake",
            type = BackgroundType.DYNAMIC,
            variants = listOf(
                // Вариант 1: Классическая змейка
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF00FF00), // snakeColor - ярко-зеленая змейка
                        Color(0xFF000000), // backgroundColor - черный фон
                        Color(0xFF333333)  // gridColor - темно-серая сетка
                    ),
                    name = R.string.snake_classic_name,
                    description = R.string.snake_classic_desc
                ),

                // Вариант 2: Океанские глубины
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF00B4D8), // snakeColor - ярко-голубая змейка
                        Color(0xFF03071E), // backgroundColor - почти черный фон
                        Color(0xFF1D3557)  // gridColor - темно-синяя сетка
                    ),
                    name = R.string.snake_ocean_name,
                    description = R.string.snake_ocean_desc
                ),

                // Вариант 3: Закатный оазис
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFFFF6B6B), // snakeColor - персиковая змейка
                        Color(0xFF4E4E50), // backgroundColor - темно-серый фон
                        Color(0xFFFF9F1C)  // gridColor - ярко-желтая сетка
                    ),
                    name = R.string.snake_sunset_name,
                    description = R.string.snake_sunset_desc
                ),

                // Вариант 4: Неоновый поток
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF00FFFF), // snakeColor - ярко-бирюзовая змейка
                        Color(0xFF1A1A2E), // backgroundColor - темно-синий фон
                        Color(0xFF4ECCA3)  // gridColor - аквамариновая сетка
                    ),
                    name = R.string.snake_neon_name,
                    description = R.string.snake_neon_desc
                ),

                // Вариант 5: Лесная тропа
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF2E8B57), // snakeColor - морская волна (зеленая)
                        Color(0xFF0D1B1E), // backgroundColor - почти черный фон
                        Color(0xFF556B2F)  // gridColor - темно-оливковая сетка
                    ),
                    name = R.string.snake_forest_name,
                    description = R.string.snake_forest_desc
                )
            ),
            renderer = object : WallpaperRendererFactory {
                override fun createRenderer(
                    width: Int,
                    height: Int,
                    density: Float,
                    colors: IntArray
                ): WallpaperRenderer {
                    return SnakeCellsRenderer(width, height, density, colors)
                }
            },
            content = { variant -> SnakeCellsBackground(variant) }
        ),

        Background(
            id = "snowfall",
            type = BackgroundType.DYNAMIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFFE6F7FF), // Верх
                        Color(0xFFB3E0FF), // Средина
                        Color(0xFF80C8FF)  // Низ
                    ),
                    name = R.string.snow_variant_1_name,
                    description = R.string.snow_variant_1_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF0A1128), // Верх
                        Color(0xFF1B263B), // Средина
                        Color(0xFF415A77)  // Низ
                    ),
                    name = R.string.snow_variant_2_name,
                    description = R.string.snow_variant_2_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFFFF9E80), // Верх
                        Color(0xFFFF6B6B), // Средина
                        Color(0xFF4ECDC4)  // Низ
                    ),
                    name = R.string.snow_variant_3_name,
                    description = R.string.snow_variant_3_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF0D1B2A), // Верх
                        Color(0xFF00B4D8), // Средина
                        Color(0xFF90E0EF)  // Низ
                    ),
                    name = R.string.snow_variant_4_name,
                    description = R.string.snow_variant_4_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFFA9A9A9), // Верх
                        Color(0xFFD3D3D3), // Средина
                        Color(0xFFFFFFFF)  // Низ
                    ),
                    name = R.string.snow_variant_5_name,
                    description = R.string.snow_variant_5_desc
                )
            ),
            renderer = object : WallpaperRendererFactory {
                override fun createRenderer(
                    width: Int,
                    height: Int,
                    density: Float,
                    colors: IntArray
                ): WallpaperRenderer {
                    return SnowFallRenderer(width, height, density, colors)
                }
            },
            content = { variant -> SnowFallBackground(variant) }
        )
    )
}