package com.example.presentationofbackgrounds.wallpaperengine.renderers

import android.graphics.Canvas
import android.graphics.Paint
import androidx.compose.ui.geometry.Offset
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperRenderer
import kotlin.math.abs

/**
 * Рендерер для динамического фона "Змеиные клетки" (Snake Cells Background)
 * Реализует интерфейс WallpaperRenderer и работает с Android Canvas API
 * Аналогичен по структуре StarfieldRenderer, но реализует логику змеи на сетке
 */
class SnakeCellsRenderer(
    private var width: Int,
    private var height: Int,
    private val density: Float, // Коэффициент плотности экрана
    private val colors: IntArray // [snakeColor, backgroundColor, gridColor]
) : WallpaperRenderer {
    // Цвета
    private val snakeColor = colors[0]
    private val backgroundColor = colors[1]
    private val gridColor = colors[2]

    // Размеры клеток в dp
    private val cellSizeDp = 64f
    private val strokeWidthDp = 4f

    // Конвертируем в px
    private val cellSizePx = cellSizeDp * density
    private val strokeWidthPx = strokeWidthDp * density

    // Текущее время для анимации
    private var lastSnakeUpdateTime = System.currentTimeMillis()

    // Змейка и сетка
    private val snake = ArrayDeque<Pair<Int, Int>>()
    private var gridSize = Pair(1, 1)

    // Смещение сетки
    private var offsetGrid = Offset(0f, 0f)

    // Направления движения (вниз, вверх, вправо, влево)
    private val directions = listOf(Pair(0, 1), Pair(0, -1), Pair(1, 0), Pair(-1, 0))

    // Целевые точки для анимации
    private var startPoint = Pair(0, 0)
    private var midPoint = Pair(0, 0)
    private var endPoint = Pair(0, 0)

    // Состояние анимации
    private var animationState =
        0 // 0 - инициализация, 1 - к midPoint, 2 - к endPoint, 3 - уменьшение

    override fun updateTime() {
        // Обновляем змейку с частотой ~15 FPS (каждые 66 мс)
        if (System.currentTimeMillis() - lastSnakeUpdateTime > 66) {
            updateSnake()
            lastSnakeUpdateTime = System.currentTimeMillis()
        }
    }

    override fun draw(canvas: Canvas) {
        // 1. Рисуем фон
        drawBackground(canvas)

        // 2. Рисуем сетку
        drawGrid(canvas)

        // 3. Рисуем змейку
        drawSnake(canvas)
    }

    private fun drawBackground(canvas: Canvas) {
        val paint = Paint().apply {
            isAntiAlias = true
            color = gridColor
        }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), paint)
    }

    private fun drawGrid(canvas: Canvas) {
        val paint = Paint().apply {
            isAntiAlias = true
            color = backgroundColor
            strokeWidth = strokeWidthPx
        }

        for (i in 0..width step (cellSizePx + strokeWidthPx).toInt()) {
            canvas.drawLine(
                i - strokeWidthPx / 2 - offsetGrid.x,
                0f,
                i - strokeWidthPx / 2 - offsetGrid.x,
                height.toFloat(),
                paint
            )
        }
        for (i in 0..height step (cellSizePx + strokeWidthPx).toInt()) {
            canvas.drawLine(
                0f,
                i - strokeWidthPx / 2 - offsetGrid.y,
                width.toFloat(),
                i - strokeWidthPx / 2 - offsetGrid.y,
                paint
            )
        }
    }

    private fun drawSnake(canvas: Canvas) {
        val paint = Paint().apply {
            isAntiAlias = true
            color = snakeColor
        }

        snake.forEach { (x, y) ->
            val left = (cellSizePx + strokeWidthPx) * x - strokeWidthPx - offsetGrid.x
            val top = (cellSizePx + strokeWidthPx) * y - strokeWidthPx - offsetGrid.y
            canvas.drawRect(
                left,
                top,
                left + cellSizePx + strokeWidthPx * 2,
                top + cellSizePx + strokeWidthPx * 2,
                paint
            )
        }
    }

    override fun onSurfaceChanged(width: Int, height: Int) {
        this.width = width
        this.height = height

        var widthSize = (width / (cellSizePx + strokeWidthPx)).toInt()
        if (widthSize * (cellSizePx + strokeWidthPx).toInt() < width)
            widthSize++

        var heightSize = (height / (cellSizePx + strokeWidthPx)).toInt()
        if (heightSize * (cellSizePx + strokeWidthPx).toInt() < height)
            heightSize++

        gridSize = Pair(widthSize, heightSize)
        offsetGrid = Offset(
            ((cellSizePx + strokeWidthPx) * widthSize - width) / 2,
            ((cellSizePx + strokeWidthPx) * heightSize - height) / 2
        )

        animationState = 0
    }

    override fun onVisibilityChanged(visible: Boolean) {
        // Можно добавить специфическую логику при изменении видимости
    }

    override fun onDestroy() {
        // Освобождаем ресурсы, если необходимо
    }

    private fun generateNewPath() {
        val points = (0..3).shuffled().take(2)

        startPoint = Pair(
            if (points[0] < 2) (0..<gridSize.first).random() else (gridSize.first - 1) * (points[0] - 2),
            if (points[0] < 2) (gridSize.second - 1) * points[0] else (0..<gridSize.second).random()
        )
        endPoint = Pair(
            if (points[1] < 2) (0..<gridSize.first).random() else (gridSize.first - 1) * (points[1] - 2),
            if (points[1] < 2) (gridSize.second - 1) * points[1] else (0..<gridSize.second).random()
        )
        midPoint = Pair(
            (minOf(startPoint.first, endPoint.first)..maxOf(
                startPoint.first,
                endPoint.first
            )).random(),
            (minOf(startPoint.second, endPoint.second)..maxOf(
                startPoint.second,
                endPoint.second
            )).random()
        )

        // Очищаем змейку и добавляем начальные точки
        snake.clear()
        repeat(3) {
            snake.add(startPoint)
        }

        animationState = 1 // Переходим к движению к midPoint
    }

    private fun updateSnake() {
        when (animationState) {
            0 -> {
                generateNewPath()
            }

            1 -> { // Движение к midPoint
                if (snake.first() == midPoint) {
                    animationState = 2 // Переходим к движению к endPoint
                } else {
                    var bestCells = mutableListOf(snake.first() + directions[3])
                    directions.take(3).forEach {
                        if (len(snake.first() + it, midPoint) < len(bestCells[0], midPoint)) {
                            bestCells = mutableListOf(snake.first() + it)
                        } else if (len(snake.first() + it, midPoint) == len(
                                bestCells[0],
                                midPoint
                            )
                        ) {
                            bestCells.add(snake.first() + it)
                        }
                    }

                    snake.addFirst(bestCells.random())
                    snake.removeLast()
                }
            }

            2 -> { // Движение к endPoint
                if (snake.first() == endPoint) {
                    animationState = 3 // Переходим к уменьшению змейки
                } else {
                    var bestCells = mutableListOf(snake.first() + directions[3])
                    directions.take(3).forEach {
                        if (len(snake.first() + it, endPoint) < len(bestCells[0], endPoint)) {
                            bestCells = mutableListOf(snake.first() + it)
                        } else if (len(snake.first() + it, endPoint) == len(
                                bestCells[0],
                                endPoint
                            )
                        ) {
                            bestCells.add(snake.first() + it)
                        }
                    }

                    snake.addFirst(bestCells.random())
                    snake.removeLast()
                }
            }

            3 -> { // Уменьшение змейки
                if (snake.isEmpty()) {
                    animationState = 0 // Начинаем новую анимацию
                    // generateNewPath()
                } else {
                    snake.removeLast()
                }
            }
        }
    }

    // Вспомогательные функции
    private fun len(a: Pair<Int, Int>, b: Pair<Int, Int>): Int {
        return abs(a.first - b.first) + abs(a.second - b.second)
    }

    private operator fun Pair<Int, Int>.plus(other: Pair<Int, Int>): Pair<Int, Int> {
        return Pair(this.first + other.first, this.second + other.second)
    }
}