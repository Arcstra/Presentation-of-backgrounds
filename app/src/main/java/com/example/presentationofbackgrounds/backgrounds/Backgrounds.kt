package com.example.presentationofbackgrounds.backgrounds

import androidx.compose.ui.graphics.Color
import com.example.presentationofbackgrounds.R
import com.example.presentationofbackgrounds.backgrounds.dinamic.BubbleFlowBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.StarfieldParallaxBackground
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import com.example.presentationofbackgrounds.wallpaperengine.renderers.BubbleRenderer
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


        )
}