package com.example.presentationofbackgrounds.backgrounds.dinamic

import android.annotation.SuppressLint
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant
import kotlinx.coroutines.delay
import kotlin.math.abs

// Время (fps)
private const val SNAKE_FRAME_TIME = 66L

@SuppressLint("MutableCollectionMutableState")
@Composable
fun SnakeCellsBackground(variant: BackgroundVariant) {
    // Получаем цвета из variant
    val colors = variant.colorParams

    val snakeColor = colors[0]
    val backgroundColor = colors[1]
    val gridColor = colors[2]

    // Размеры клеток
    val cellSize = 64.dp
    val strokeWidth = 4.dp

    // Получаем плотность экрана
    val density = LocalDensity.current.density

    // Змейка
    var snake by remember { mutableStateOf<ArrayDeque<Pair<Int, Int>>>(ArrayDeque()) }
    var gridSize by remember { mutableStateOf(IntSize.Zero) }
    var offsetGrid by remember { mutableStateOf(Offset.Zero) }

    LaunchedEffect(Unit) {
        while (true) {
            val points = (0..3).shuffled().take(2)

            val start = Pair(
                if (points[0] < 2) (0..<gridSize.width).random() else (gridSize.width - 1) * (points[0] - 2),
                if (points[0] < 2) (gridSize.height - 1) * points[0] else (0..<gridSize.height).random()
            )
            val end = Pair(
                if (points[1] < 2) (0..<gridSize.width).random() else (gridSize.width - 1) * (points[1] - 2),
                if (points[1] < 2) (gridSize.height - 1) * points[1] else (0..<gridSize.height).random()
            )
            val mid = Pair(
                (minOf(start.first, end.first)..maxOf(start.first, end.first)).random(),
                (minOf(start.second, end.second)..maxOf(start.second, end.second)).random()
            )

            repeat(3) {
                snake.add(start)
            }

            val dir = listOf(Pair(0, 1), Pair(0, -1), Pair(1, 0), Pair(-1, 0))

            while (snake.first() != mid) {
                delay(SNAKE_FRAME_TIME)
                var bestCells = mutableListOf(snake.first() + dir[3])
                dir.take(3).forEach {
                    if (len(snake.first() + it, mid) < len(bestCells[0], mid)) {
                        bestCells = mutableListOf(snake.first() + it)
                    } else if (len(snake.first() + it, mid) == len(bestCells[0], mid)) {
                        bestCells.add(snake.first() + it)
                    }
                }

                val newSnake = ArrayDeque(snake)
                newSnake.addFirst(bestCells.random())
                newSnake.removeLast()
                snake = newSnake
            }

            while (snake.first() != end) {
                delay(SNAKE_FRAME_TIME)
                var bestCells = mutableListOf(snake.first() + dir[3])
                dir.take(3).forEach {
                    if (len(snake.first() + it, end) < len(bestCells[0], end)) {
                        bestCells = mutableListOf(snake.first() + it)
                    } else if (len(snake.first() + it, end) == len(bestCells[0], end)) {
                        bestCells.add(snake.first() + it)
                    }
                }

                val newSnake = ArrayDeque(snake)
                newSnake.addFirst(bestCells.random())
                newSnake.removeLast()
                snake = newSnake
            }

            while (snake.isNotEmpty()) {
                delay(SNAKE_FRAME_TIME)
                val newSnake = ArrayDeque(snake)
                newSnake.removeLast()
                snake = newSnake
            }
        }
    }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .onSizeChanged { size ->
                val widthDp = (size.width / density).toInt()
                var widthSize = widthDp / (cellSize + strokeWidth).value.toInt()
                if (widthSize * (cellSize + strokeWidth).value.toInt() < widthDp)
                    widthSize++

                val heightDp = (size.height / density).toInt()
                var heightSize = heightDp / (cellSize + strokeWidth).value.toInt()
                if (heightSize * (cellSize + strokeWidth).value.toInt() < heightDp)
                    heightSize++

                gridSize = IntSize(widthSize, heightSize)
                offsetGrid = Offset(
                    (((cellSize + strokeWidth) * widthSize - widthDp.dp) / 2).value * density,
                    (((cellSize + strokeWidth) * heightSize - heightDp.dp) / 2).value * density
                )
            }
    ) {
        // Фон
        drawRect(gridColor)

        // Полоски, образующие клетки
        val sizeDp = size.toDpSize()
        for (i in 0..sizeDp.width.value.toInt() step (cellSize + strokeWidth).value.toInt()) {
            drawLine(
                backgroundColor,
                start = Offset(i.dp.toPx() - strokeWidth.toPx() / 2 - offsetGrid.x, 0f),
                end = Offset(i.dp.toPx() - strokeWidth.toPx() / 2 - offsetGrid.x, size.height),
                strokeWidth = strokeWidth.toPx()
            )
        }
        for (i in 0..sizeDp.height.value.toInt() step (cellSize + strokeWidth).value.toInt()) {
            drawLine(
                backgroundColor,
                start = Offset(0f, i.dp.toPx() - strokeWidth.toPx() / 2 - offsetGrid.y),
                end = Offset(size.width, i.dp.toPx() - strokeWidth.toPx() / 2 - offsetGrid.y),
                strokeWidth = strokeWidth.toPx()
            )
        }

        // Змейка
        snake.forEach { (x, y) ->
            drawRect(
                snakeColor,
                topLeft = Offset(
                    ((cellSize + strokeWidth) * x).toPx() - strokeWidth.toPx(),
                    ((cellSize + strokeWidth) * y).toPx() - strokeWidth.toPx()
                ) - offsetGrid,
                size = Size(
                    (cellSize + strokeWidth * 2).toPx(),
                    (cellSize + strokeWidth * 2).toPx()
                )
            )
        }
    }
}

private fun len(a: Pair<Int, Int>, b: Pair<Int, Int>): Int {
    return abs(a.first - b.first) + abs(a.second - b.second)
}

operator fun Pair<Int, Int>.plus(other: Pair<Int, Int>): Pair<Int, Int> {
    return Pair(this.first + other.first, this.second + other.second)
}