package com.example.presentationofbackgrounds.backgrounds.statics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant

@Composable
fun VerticalGradientBackground(variant: BackgroundVariant) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(variant.colorParams)
            )
    )
}