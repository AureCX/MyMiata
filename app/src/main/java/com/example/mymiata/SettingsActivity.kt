package com.example.mymiata

import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat


class SettingsActivity: AppCompatActivity() {

    private lateinit var settingsChoices: AppSettings
    private lateinit var modelStorage: ModelStorage

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        settingsChoices = AppSettings(this)
        modelStorage = ModelStorage(this)
        setContentView(R.layout.activity_settings)
        val volumeBar = findViewById<SeekBar>(R.id.volumeBar)
        val modelSwitch = findViewById<SwitchCompat>(R.id.modelSwitch)
        val saveButton = findViewById<Button>(R.id.saveButton)
        val resetButton = findViewById<Button>(R.id.resetButton)
        val volumeLevelView: TextView = findViewById(R.id.volumeLevelView)
        val downloadButton = findViewById<Button>(R.id.downloadButton)
        var volume: Int = settingsChoices.appVolume
        volumeBar.progress = volume
        volumeLevelView.text = getString(R.string.volume_level, volume)
        volumeBar.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(seek: SeekBar?, progress: Int, fromUser: Boolean) {
                    volume = volumeBar.progress
                    volumeLevelView.text = getString(R.string.volume_level, volume)
                }
                override fun onStartTrackingTouch(seek: SeekBar?) {
                }
                override fun onStopTrackingTouch(seek: SeekBar?) {
                    volume = volumeBar.progress
                    volumeLevelView.text = getString(R.string.volume_level, volume)
                }
            })
        if (settingsChoices.modelType == "3D")
            modelSwitch.isChecked = true
        saveButton.setOnClickListener {
            Toast.makeText(this, "Preferences successfully saved." , Toast.LENGTH_SHORT).show()
            settingsChoices.save(checkModelType(modelSwitch.isChecked), volume)
            finish()
        }
        resetButton.setOnClickListener {
            Toast.makeText(this, "Preferences successfully reset." , Toast.LENGTH_SHORT).show()
            settingsChoices.clear()
            modelSwitch.isChecked = settingsChoices.modelType == "3D"
        }
        refreshDownloadButton(modelStorage.state)
        downloadButton.setOnClickListener {
            if (modelStorage.isInstalled) {
                modelStorage.delete()
            } else {
                modelStorage.startDownload()
            }
        }
    }

    override fun onResume() {
        super.onResume()
    }

    private fun checkModelType(mode: Boolean): String {
        return if (mode)
            "3D"
        else
            "2D"
    }

    fun refreshDownloadButton(isDownloaded: ModelStorage.ModelState) {
        val downloadButtonText = findViewById<Button>(R.id.downloadButton)
        if (isDownloaded == ModelStorage.ModelState.NOT_INSTALLED) {
            downloadButtonText.text = getString(R.string.download_model)
        } else if (isDownloaded == ModelStorage.ModelState.INSTALLED) {
            downloadButtonText.text = getString(R.string.uninstall_model)
        }
    }
}
