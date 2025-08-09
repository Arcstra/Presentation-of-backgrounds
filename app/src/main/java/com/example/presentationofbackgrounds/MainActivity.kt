package com.example.presentationofbackgrounds

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.presentationofbackgrounds.ui.AppNavHost
import com.example.presentationofbackgrounds.ui.theme.PresentationOfBackgroundsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PresentationOfBackgroundsTheme {
                AppNavHost()
            }
        }
    }
}