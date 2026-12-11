package com.example.mymiata

import android.content.Context
import android.content.SharedPreferences
import android.net.Uri
import java.io.File

class ModelStorage (context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
    private val appContext = context.applicationContext

    private val externalDir: File? = context.getExternalFilesDir(null)
    private val modelsDir: File? = externalDir?.let { File(it, MODELS_FOLDER) }
    private val modelFile: File? = modelsDir?.let { File(it, MODEL_NAME) }
    val partFile: File? = modelsDir?.let { File(it, MODEL_PART_FILE) }

    val isInstalled: Boolean get() = modelFile?.exists() ?: false
    val state: ModelState get() = if (modelFile?.exists() == true) { ModelState.INSTALLED } else { ModelState.NOT_INSTALLED }
    val modelUri: String? get() = modelFile?.let { Uri.fromFile(modelFile).toString() }

    fun delete() {
        modelFile?.delete()
        partFile?.delete()
    }

    fun startDownload() {

    }

    fun checkDownload() {

    }

    private companion object {
        const val FILE_NAME = "MyMiata3DModel"
        const val MODELS_FOLDER = "models"
        const val MODEL_NAME = "mx5na.glb"
        const val MODEL_PART_FILE = "mx5na.glb.part"
    }
    enum class ModelState { NOT_INSTALLED, DOWNLOADING, INSTALLED }
}
