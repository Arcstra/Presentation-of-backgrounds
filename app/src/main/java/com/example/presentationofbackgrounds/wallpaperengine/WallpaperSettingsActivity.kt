package com.example.presentationofbackgrounds.wallpaperengine

import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class WallpaperSettingsActivity : AppCompatActivity() {

    companion object {
        private const val PREFS_NAME = "wallpaper_settings"
        private const val PREF_WALLPAPER_INDEX = "wallpaper_index"
        private const val PREF_VARIANT = "variant"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Немедленно запускаем системный диалог выбора обоев
        setAsWallpaper()

        // Закрываем активити, так как она нужна только для запуска выбора обоев
        finish()
    }

    private fun setAsWallpaper() {
        val intent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
            putExtra(
                WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                ComponentName(this@WallpaperSettingsActivity, WallpaperService::class.java)
            )
        }
        startActivity(intent)
    }
}