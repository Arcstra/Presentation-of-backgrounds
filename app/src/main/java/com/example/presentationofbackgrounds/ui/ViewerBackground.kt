package com.example.presentationofbackgrounds.ui

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBackIosNew
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.presentationofbackgrounds.backgrounds.Backgrounds
import com.example.presentationofbackgrounds.viewmodels.ViewerViewModel
import com.example.presentationofbackgrounds.wallpaperengine.WallpaperSettingsActivity
import kotlinx.coroutines.delay

@SuppressLint("ResourceType")
@Composable
fun ViewerBackground(
    viewModel: ViewerViewModel,
    toBack: () -> Unit
) {
    val context = LocalContext.current
    val all = Backgrounds.all
    val bgIndex by viewModel.bgIndex.collectAsState()
    val variants by viewModel.variants.collectAsState()

    // Состояние видимости UI
    var time by remember { mutableLongStateOf(System.nanoTime()) }
    val alpha = remember { Animatable(1f) }

    fun setLiveWallpaper(context: Context, index: Int, variant: Int) {
        // Сохраните выбранный фон перед переходом
        val prefs = context.getSharedPreferences("wallpaper_settings", Context.MODE_PRIVATE)
        prefs.edit().putInt("wallpaper_index", index).putInt("variant", variant).apply()

        val intent = Intent(context, WallpaperSettingsActivity::class.java)
        context.startActivity(intent)
    }

    LaunchedEffect(time) {
        delay(3000)
        alpha.animateTo(0f, animationSpec = tween(2000))
    }

    Box(
        Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        time = System.nanoTime()
                        // если сейчас исчезает — обращаем анимацию
                        if (alpha.isRunning) {
                            alpha.stop()
                            alpha.animateTo(
                                1f,
                                animationSpec = tween(durationMillis = ((1f - alpha.value) * 200).toInt())
                            )
                        } else {
                            alpha.animateTo(1f, animationSpec = tween(durationMillis = 200))
                        }
                    }
                )
            }
    ) {
        // --- фон ---
        all[bgIndex].content(all[bgIndex].variants[variants[bgIndex]])

        // --- весь UI, который должен скрываться ---
        Box(
            Modifier
                .fillMaxSize()
                .alpha(alpha.value)
        ) {
            // ↓↓↓ ваш Scaffold с кнопкой «назад» и текстами ↓↓↓
            Scaffold(
                containerColor = Color.Unspecified
            ) { innerPadding ->
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    // Название
                    Column(
                        Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(modifier = Modifier.weight(1f))
                        Box(
                            Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.DarkGray.copy(alpha = 0.55f))
                                .padding(12.dp)
                        ) {
                            Text(
                                stringResource(all[bgIndex].variants[variants[bgIndex]].name),
                                color = Color.White,
                                style = MaterialTheme.typography.displaySmall
                            )
                        }
                        Box(modifier = Modifier.weight(8f))
                    }

                    // Описание
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            Modifier
                                .widthIn(max = 440.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.DarkGray.copy(alpha = 0.55f))
                                .padding(8.dp)
                        ) {
                            Text(
                                stringResource(all[bgIndex].variants[variants[bgIndex]].description),
                                color = Color.White,
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .padding(
                                        end = 32.dp,
                                        bottom = 16.dp
                                    )
                                    .fillMaxWidth(),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                IconButton(
                                    onClick = {
                                        setLiveWallpaper(context, bgIndex, variants[bgIndex])
                                    },
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(CircleShape)
                                        .background(Color.DarkGray.copy(alpha = 0.5f))
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Wallpaper,
                                        contentDescription = null,
                                        modifier = Modifier.size(28.dp),
                                        tint = Color.White
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier
                                    .padding(
                                        start = 64.dp,
                                        end = 32.dp,
                                        bottom = 32.dp
                                    )
                                    .fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Кнопка назад
                                IconButton(
                                    onClick = toBack,
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(CircleShape)
                                        .background(Color.DarkGray.copy(alpha = 0.5f))
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ArrowBackIosNew,
                                        contentDescription = null,
                                        modifier = Modifier.size(28.dp),
                                        tint = Color.White
                                    )
                                }

                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color.DarkGray.copy(alpha = 0.5f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    HorizontalWheelPicker(
                                        modifier = Modifier.padding(8.dp),
                                        pages = all[bgIndex].variants.map { it.colorParams[0] },
                                        startPage = variants[bgIndex],
                                        onPageSelected = {
                                            viewModel.setVariant(bgIndex, it)
                                        },
                                        minDotRadius = 24.dp,
                                        maxDotRadius = 32.dp,
                                        componentWidth = 160.dp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}