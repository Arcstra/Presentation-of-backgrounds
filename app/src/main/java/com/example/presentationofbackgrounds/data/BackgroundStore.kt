package com.example.presentationofbackgrounds.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.wheelDataStore: DataStore<Preferences> by preferencesDataStore(name = "background")

class BackgroundStore(private val context: Context) {

    private val dataStore = context.wheelDataStore

    private object Keys {
        val SELECTED = stringPreferencesKey("selected_bg")
    }

    // --- читаем Flow<SelectedBackground?> ---
    val selectedBackground: Flow<SelectedBackground?> =
        dataStore.data.map { prefs ->
            prefs[Keys.SELECTED]?.split(':')?.let { parts ->
                if (parts.size == 2) SelectedBackground(parts[0], parts[1].toIntOrNull() ?: 0)
                else null
            }
        }

    // --- сохраняем ---
    suspend fun saveBackground(selected: SelectedBackground) {
        dataStore.edit { prefs ->
            prefs[Keys.SELECTED] = "${selected.bgId}:${selected.variantIndex}"
        }
    }

    // --- удаляем ---
    suspend fun clear() {
        dataStore.edit { it.remove(Keys.SELECTED) }
    }
}