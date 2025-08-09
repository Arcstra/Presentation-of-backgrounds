package com.example.presentationofbackgrounds.ui

import android.util.Log
import androidx.compose.animation.core.*
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

/**
 * Горизонтальное «бесконечное» колесо.
 *
 * @param pageCount      фактическое количество страниц.
 * @param startPage      стартовая страница.
 * @param visibleDots    сколько точек видно сразу.
 * @param onPageSelected колбэк после окончания анимации.
 */
@Composable
fun HorizontalWheelPicker(
    modifier: Modifier = Modifier,
    pages: List<Color>,
    startPage: Int = 0,
    visibleDots: Int = 5,
    minDotRadius: Dp = 20.dp,     // <-- размер у краёв
    maxDotRadius: Dp = 24.dp,    // <-- размер в центре
    componentWidth: Dp = 120.dp,
    enabled: Boolean = true,
    onPageSelected: (Int) -> Unit = {}
) {
    require(pages.isNotEmpty())
    require(visibleDots > 1)

    Log.d("WheelPicker", startPage.toString())

    val pageCount = pages.size
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current

    // ---------- радиус дуги ----------
    val angleStep = PI / (visibleDots - 1)
    val componentPx = with(density) { componentWidth.toPx() }
    val radius = (componentPx / 2) / sin(angleStep * (visibleDots - 1) / 2).toFloat()

    // ---------- расстояние по дуге ----------
    val cellPx = (radius * 2 * PI / pageCount).toFloat()
    val periodPx = pageCount * cellPx

    // ---------- анимационный offset ----------
    val offsetPx = remember { Animatable(startPage * cellPx) }
    fun shortestPath(current: Float, target: Float): Float {
        val diff = target - current
        val half = periodPx / 2
        return when {
            diff >  half -> diff - periodPx
            diff < -half -> diff + periodPx
            else         -> diff
        }
    }

    // ---------- перерисовка ----------
    Box(
        modifier
            .height(maxDotRadius)
            .width(componentWidth)
            .pointerInput(Unit) {

                if (!enabled) return@pointerInput

                detectDragGestures(
                    onDragEnd = {
                        val closest = ((offsetPx.value / cellPx).roundToInt() + pageCount * 10000) % pageCount
                        scope.launch {
                            offsetPx.animateTo(
                                offsetPx.value + shortestPath(offsetPx.value, closest * cellPx),
                                spring(stiffness = Spring.StiffnessMediumLow)
                            )
                            onPageSelected(closest)
                        }
                    }
                ) { change, dragAmount ->
                    change.consume()
                    scope.launch { offsetPx.snapTo(offsetPx.value - dragAmount.x) }
                }
            }
            .drawWithContent {
                val centerX = size.width / 2
                val centerY = size.height / 2
                val selected = offsetPx.value / cellPx

                for (pageIndex in 0 until pageCount) {
                    val delta = (pageIndex - selected + pageCount * 1000) % pageCount
                    val wrapped = when {
                        delta > pageCount / 2f -> delta - pageCount
                        delta < -pageCount / 2f -> delta + pageCount
                        else -> delta
                    }

                    val angle = (wrapped * PI / visibleDots).toFloat()
                    if (abs(angle) > PI / 2) continue

                    // радиус точки
                    val fraction = abs(angle) / (PI.toFloat() / 2)
                    val dotPx = lerp(maxDotRadius.toPx(), minDotRadius.toPx(), fraction)

                    // степень сжатия по X: 1 → круг, <1 → сплющен
                    val scaleX = lerp(1f, 0.3f, fraction)
                    val scaleY = lerp(1f, 0.8f, fraction)

                    // корректные размеры овала
                    val width  = dotPx * scaleX
                    val height = dotPx * scaleY
                    val dotSize = Size(width, height)

                    val x = centerX + radius * sin(angle)
                    val y = centerY
                    val alpha = cos(angle).coerceAtLeast(0f)

                    drawOval(
                        color = pages[pageIndex].copy(alpha = alpha),
                        topLeft = Offset(x - width / 2, y - height / 2),
                        size = dotSize
                    )
                }
            }
    )
}