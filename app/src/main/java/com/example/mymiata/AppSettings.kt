package com.example.mymiata

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.ContextCompat
import androidx.core.content.edit
import com.example.mymiata.AppSettings.Companion.APP_VOLUME
import com.example.mymiata.AppSettings.Companion.MODEL_TYPE

class AppSettings (context: Context){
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

class ModelInfo (context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)

    val downloadPath: String get() = prefs.getString(MODEL_PATH, DEFAULT_MODEL_PATH) ?: DEFAULT_MODEL_PATH
    val isInstalled: Boolean get() = prefs.getBoolean(IS_INSTALLED, false)

    fun save(modelPath: String, isInstalled: Boolean) {
        prefs.edit {
            putString(MODEL_PATH, modelPath)
            putBoolean(IS_INSTALLED, isInstalled)
        }
    }

    fun delete() {

    }

    private companion object {
        const val FILE_NAME = "MyMiata3DModel"
        const val MODEL_PATH = "Path"
        const val DEFAULT_MODEL_PATH = "default_path"
        const val IS_INSTALLED = "is_installed"
    }
}