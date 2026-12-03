package com.example.mymiata

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SettingsValues (context: Context){
    private val prefs: SharedPreferences =
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    val modelType: String get() = prefs.getString(MODEL_TYPE, DEFAULT_MODEL_TYPE) ?: DEFAULT_MODEL_TYPE
    val appVolume: Int get() = prefs.getInt(APP_VOLUME, 0)

    fun save(modelType: String, appVolume: Int) {
        prefs.edit {
            putString(MODEL_TYPE, modelType)
            putInt(APP_VOLUME, appVolume)
        }
    }

    fun clear() {
        prefs.edit { clear() }
    }

    private companion object {
        const val FILE_NAME = "MyMiataSettings"
        const val DEFAULT_MODEL_TYPE = "2D"
        const val MODEL_TYPE = "model_type"
        const val APP_VOLUME = "app_volume"
    }
}
