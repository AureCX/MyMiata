package com.example.mymiata

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SettingsValues (context: Context){
    private val prefs: SharedPreferences =
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    val modelType: String? get() = prefs.getString(MODEL_TYPE, "2D")
    val appVolume: String? get() = prefs.getString(APP_VOLUME, "100")

    fun save(modelType: String, appVolume: String) {
        prefs.edit {
            putString(MODEL_TYPE, modelType)
            putString(APP_VOLUME, appVolume)
        }
    }

    fun clear() {
        prefs.edit { clear() }
    }

    private companion object {
        const val FILE_NAME = "MyMiataSettings"
        const val MODEL_TYPE = "2D"
        const val APP_VOLUME = "100"
    }
}