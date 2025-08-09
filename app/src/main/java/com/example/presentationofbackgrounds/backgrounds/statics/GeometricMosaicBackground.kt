package com.example.presentationofbackgrounds.backgrounds.statics

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlin.random.Random

@Composable
fun GeometricMosaicBackground(variant: BackgroundVariant) {
    val palette = variant.colorParams
    val stableSeed = variant.colorParams.hashCode()
    val rnd = remember(stableSeed) { Random(stableSeed) }

    val cell = 60.dp
    val cellPx = with(LocalDensity.current) { cell.toPx() }

    val configuration = LocalConfiguration.current
    val grid = remember(stableSeed) {
        List((configuration.screenWidthDp / cell.value).toInt() + 2) { x ->
            List((configuration.screenHeightDp / cell.value).toInt() + 2) { y ->
                Triple(
                    palette.random(rnd),
                    listOf(0f, 45f, 90f).random(rnd),
                    Offset(x * cellPx, y * cellPx)
                )
            }
        }
    }

    Canvas(Modifier.fillMaxSize()) {
        // базовая сетка
        grid.forEach { col ->
            col.forEach { (color, _, topLeft) ->
                drawRect(
                    color = color.copy(alpha = .12f),
                    topLeft = topLeft,
                    size = Size(cellPx, cellPx)
                )
            }
        }
        // повёрнутые квадраты поверх
        grid.forEach { col ->
            col.forEach { (color, angle, topLeft) ->
                rotate(angle, pivot = topLeft + Offset(cellPx / 2, cellPx / 2)) {
                    drawRect(
                        color = color,
                        topLeft = topLeft + Offset(cellPx * .1f, cellPx * .1f),
                        size = Size(cellPx * .8f, cellPx * .8f)
                    )
                }
            }
        }
    }
}