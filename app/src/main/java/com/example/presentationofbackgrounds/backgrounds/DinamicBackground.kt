package com.example.presentationofbackgrounds.backgrounds

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

/**
 * Возвращает Flow-совместимое время, обновляемое либо каждый кадр (~60 fps),
 * либо раз в 33 мс (~30 fps), в зависимости от [fps30].
 */
@Composable
fun rememberFrameTime(fps30: Boolean = true): Long {
    var time by remember { mutableLongStateOf(0L) }
    val scope = rememberCoroutineScope()
    val lifecycle = androidx.lifecycle.compose.LocalLifecycleOwner.current.lifecycle

    LaunchedEffect(fps30) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            scope.launch {
                while (isActive) {
                    time = System.nanoTime()
                    if (fps30) delay(33) else delay(16)
                }
            }
        }
    }
    return time
}