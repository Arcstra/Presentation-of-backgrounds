package com.example.presentationofbackgrounds.backgrounds.statics

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.presentationofbackgrounds.backgrounds.BackgroundVariant

@Composable
fun MonoBackground(variant: BackgroundVariant) {
    Box(
        modifier = Modifier.fillMaxSize().background(color = variant.colorParams[0])
    )
}