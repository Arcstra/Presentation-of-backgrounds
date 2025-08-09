package com.example.presentationofbackgrounds.backgrounds

import androidx.compose.ui.graphics.Color
import com.example.presentationofbackgrounds.R
import com.example.presentationofbackgrounds.backgrounds.dinamic.AuroraFlowBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.BubbleFlowBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.RotatingSpiralBackground
import com.example.presentationofbackgrounds.backgrounds.dinamic.StarfieldParallaxBackground
import com.example.presentationofbackgrounds.backgrounds.statics.ConcentricRingsBackground
import com.example.presentationofbackgrounds.backgrounds.statics.DiagonalGradientBackground
import com.example.presentationofbackgrounds.backgrounds.statics.GeometricMosaicBackground
import com.example.presentationofbackgrounds.backgrounds.statics.LowPolyMountainsBackground
import com.example.presentationofbackgrounds.backgrounds.statics.MonoBackground
import com.example.presentationofbackgrounds.backgrounds.statics.NebulaBackground
import com.example.presentationofbackgrounds.backgrounds.statics.VerticalGradientBackground

object Backgrounds {
    val all = listOf(
        Background(
            id = "mono_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF2ace27))
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFD911A0))
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF2847E0))
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFD3520D))
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF27CECE))
                ),
            ),
            content = { variant, _ ->
                MonoBackground(variant)
            }
        ),
        Background(
            id = "vertical_gradient_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB)),
                    name = R.string.vertical_1_gradient_static_name,
                    description = R.string.vertical_1_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFFF9A8B), Color(0xFFFF6B6B)),
                    name = R.string.vertical_2_gradient_static_name,
                    description = R.string.vertical_2_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF1B5E20), Color(0xFF4CAF50)),
                    name = R.string.vertical_3_gradient_static_name,
                    description = R.string.vertical_3_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF003f5c), Color(0xFF2f4b7c), Color(0xFF665191)),
                    name = R.string.vertical_4_gradient_static_name,
                    description = R.string.vertical_4_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF8B4513), Color(0xFFCD853F), Color(0xFFF5DEB3)),
                    name = R.string.vertical_5_gradient_static_name,
                    description = R.string.vertical_5_gradient_static_description
                ),
            ),
            content = { variant, _ ->
                VerticalGradientBackground(variant)
            }
        ),
        Background(
            id = "diagonal_gradient_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF003366), Color(0xFF0077b6)),
                    name = R.string.diagonal_1_gradient_static_name,
                    description = R.string.diagonal_1_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFff4e50), Color(0xFFfc913a)),
                    name = R.string.diagonal_2_gradient_static_name,
                    description = R.string.diagonal_2_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF2d5016), Color(0xFF8fbc8f)),
                    name = R.string.diagonal_3_gradient_static_name,
                    description = R.string.diagonal_3_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF0c1445), Color(0xFF3b82f6), Color(0xFF93c5fd)),
                    name = R.string.diagonal_4_gradient_static_name,
                    description = R.string.diagonal_4_gradient_static_description
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF8b4513), Color(0xFFffa500), Color(0xFFffe4b5)),
                    name = R.string.diagonal_5_gradient_static_name,
                    description = R.string.diagonal_5_gradient_static_description
                ),
            ),
            content = { variant, _ ->
                DiagonalGradientBackground(variant)
            }
        ),
        Background(
            id = "concentric_rings_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFFFEB3B), Color(0xFFFF9800), Color(0xFFE53935)),
                    name = R.string.rings_solar_flare_name,
                    description = R.string.rings_solar_flare_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFE3F2FD), Color(0xFF90CAF9), Color(0xFF1E88E5)),
                    name = R.string.rings_frozen_pulse_name,
                    description = R.string.rings_frozen_pulse_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF7E57C2), Color(0xFF512DA8), Color(0xFF311B92)),
                    name = R.string.rings_violet_eclipse_name,
                    description = R.string.rings_violet_eclipse_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFA7FFEB), Color(0xFF4DB6AC), Color(0xFF00695C)),
                    name = R.string.rings_mint_breeze_name,
                    description = R.string.rings_mint_breeze_desc
                )
            ),
            content = { variant, _ ->
                ConcentricRingsBackground(variant)
            }
        ),

        Background(
            id = "low_poly_mountains_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFFFCCBC), Color(0xFFFFAB91), Color(0xFFFF6E40),
                        Color(0xFFCFD8DC), Color(0xFFB0BEC5), Color(0xFF455A64)),
                    name = R.string.mountains_alpine_dawn_name,
                    description = R.string.mountains_alpine_dawn_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF80DEEA), Color(0xFF4DD0E1), Color(0xFF0097A7),
                        Color(0xFFFFB74D), Color(0xFFFF9800), Color(0xFFE65100)),
                    name = R.string.mountains_desert_mirage_name,
                    description = R.string.mountains_desert_mirage_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF263238), Color(0xFF37474F), Color(0xFF455A64),
                        Color(0xFF90A4AE), Color(0xFF607D8B), Color(0xFF37474F)),
                    name = R.string.mountains_arctic_night_name,
                    description = R.string.mountains_arctic_night_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFF8BBD9), Color(0xFFF48FB1), Color(0xFFAD1457),
                        Color(0xFFCE93D8), Color(0xFFAB47BC), Color(0xFF6A1B9A)),
                    name = R.string.mountains_cherry_blossom_name,
                    description = R.string.mountains_cherry_blossom_desc
                )
            ),
            content = { variant, _ ->
                LowPolyMountainsBackground(variant)
            }
        ),

        Background(
            id = "geometric_mosaic_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF00E5FF), Color(0xFF1DE9B6), Color(0xFF00B0FF), Color(0xFF6200EA)),
                    name = R.string.mosaic_cyber_grid_name,
                    description = R.string.mosaic_cyber_grid_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFFF4081), Color(0xFFE040FB), Color(0xFF7C4DFF), Color(0xFF536DFE)),
                    name = R.string.mosaic_candy_rush_name,
                    description = R.string.mosaic_candy_rush_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFA5D6A7), Color(0xFF66BB6A), Color(0xFF388E3C), Color(0xFF1B5E20)),
                    name = R.string.mosaic_forest_tiles_name,
                    description = R.string.mosaic_forest_tiles_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFFAFAFA), Color(0xFFE0E0E0), Color(0xFF9E9E9E), Color(0xFF424242)),
                    name = R.string.mosaic_monochrome_concrete_name,
                    description = R.string.mosaic_monochrome_concrete_desc
                )
            ),
            content = { variant, _ ->
                GeometricMosaicBackground(variant)
            }
        ),

        Background(
            id = "nebula_static",
            type = BackgroundType.STATIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF311B92), Color(0xFF512DA8), Color(0xFF7E57C2), Color(0xFFB39DDB), Color(0xFFD1C4E9)),
                    name = R.string.nebula_orion_dream_name,
                    description = R.string.nebula_orion_dream_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFB71C1C), Color(0xFFD32F2F), Color(0xFFE57373), Color(0xFFFFCDD2), Color(0xFFFFEBEE)),
                    name = R.string.nebula_inferno_name,
                    description = R.string.nebula_inferno_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF004D40), Color(0xFF00695C), Color(0xFF00796B), Color(0xFF26A69A), Color(0xFF4DB6AC)),
                    name = R.string.nebula_emerald_void_name,
                    description = R.string.nebula_emerald_void_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFFCE4EC), Color(0xFFF8BBD9), Color(0xFFF06292), Color(0xFFEC407A), Color(0xFFE91E63)),
                    name = R.string.nebula_cotton_candy_name,
                    description = R.string.nebula_cotton_candy_desc
                )
            ),
            content = { variant, _ ->
                NebulaBackground(variant)
            }
        ),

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
            content = { variant, fps30 ->
                BubbleFlowBackground(variant, fps30)
            }
        ),

        Background(
            id = "spiral_dynamic",
            type = BackgroundType.DYNAMIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(Color(0xFFBF360C), Color(0xFFFF7043), Color(0xFFFFCCBC)),
                    name = R.string.spiral_inferno_name,
                    description = R.string.spiral_inferno_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF4A148C), Color(0xFF9C27B0), Color(0xFFE1BEE7)),
                    name = R.string.spiral_nebula_name,
                    description = R.string.spiral_nebula_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF01579B), Color(0xFF0288D1), Color(0xFFB3E5FC)),
                    name = R.string.spiral_ice_name,
                    description = R.string.spiral_ice_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(Color(0xFF1B5E20), Color(0xFF4CAF50), Color(0xFFA5D6A7)),
                    name = R.string.spiral_forest_name,
                    description = R.string.spiral_forest_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF4A0000), // кровавый бордо
                        Color(0xFFE53935), // насыщенный красный
                        Color(0xFFFF7043)  // пылающий оранжевый
                    ),
                    name = R.string.spiral_blood_moon_name,
                    description = R.string.spiral_blood_moon_desc
                ),
            ),
            content = { variant, fps30 ->
                RotatingSpiralBackground(variant, fps30)
            }
        ),

        Background(
            id = "aurora_dynamic",
            type = BackgroundType.DYNAMIC,
            variants = listOf(
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF00E676), Color(0xFF1DE9B6), Color(0xFF00BCD4)
                    ),
                    name = R.string.aurora_emerald_dance_name,
                    description = R.string.aurora_emerald_dance_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFFE91E63), Color(0xFFFF4081), Color(0xFFFF8A80)
                    ),
                    name = R.string.aurora_rosy_glow_name,
                    description = R.string.aurora_rosy_glow_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF7C4DFF), Color(0xFF536DFE), Color(0xFF448AFF)
                    ),
                    name = R.string.aurora_violet_stream_name,
                    description = R.string.aurora_violet_stream_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFFFF9800), Color(0xFFFFEB3B), Color(0xFF4CAF50)
                    ),
                    name = R.string.aurora_firefly_name,
                    description = R.string.aurora_firefly_desc
                ),
                BackgroundVariant(
                    colorParams = listOf(
                        Color(0xFF00E5FF),   // яркий бирюзовый
                        Color(0xFF1DE9B6),   // мятный аквамарин
                        Color(0xFFFFD54F),   // мягкий золотой
                        Color(0xFFFFB74D)    // тёплый персик
                    ),
                    name = R.string.aurora_dawn_name,
                    description = R.string.aurora_dawn_desc
                ),
            ),
            content = { variant, fps30 ->
                AuroraFlowBackground(variant, fps30)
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
            content = { variant, fps30 ->
                StarfieldParallaxBackground(variant, fps30)
            }
        ),


    )
}