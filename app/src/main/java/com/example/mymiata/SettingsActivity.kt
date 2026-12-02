package com.example.mymiata

import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat


class SettingsActivity: AppCompatActivity() {

    private lateinit var settingsChoices: SettingsValues
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        settingsChoices = SettingsValues(this)
        setContentView(R.layout.activity_settings)
        val volumeBar = findViewById<SeekBar>(R.id.volumeBar)
        val modelswitch = findViewById<SwitchCompat>(R.id.switch3d)
        val saveButton = findViewById<Button>(R.id.savebutton)
        val resetButton = findViewById<Button>(R.id.resetbutton)
        var volume: Int = 0
        var is3D: Boolean = settingsChoices.modelType != "2D"
        volumeBar.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(p0: SeekBar?, p1: Int, p2: Boolean) {
                    TODO("Not yet implemented")
                    //++volume
                }
                override fun onStartTrackingTouch(p0: SeekBar?) {
                    TODO("Not yet implemented")
                }
                override fun onStopTrackingTouch(p0: SeekBar?) {
                    val output = "Progress is: " + volumeBar.progress + "%"
                    Toast.makeText(this@SettingsActivity, output , Toast.LENGTH_SHORT).show()
                    volume = volumeBar.progress
                }
            })
        if (settingsChoices.modelType == "3D")
            modelswitch.setChecked(true)
        modelswitch.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                is3D = true
                modelswitch.setChecked(true)
                Toast.makeText(this, "3D model activated." , Toast.LENGTH_SHORT).show()
            } else {
                is3D = false
                modelswitch.setChecked(false)
                Toast.makeText(this, "3D model deactivated." , Toast.LENGTH_SHORT).show()
            }
        }
        saveButton.setOnClickListener {
            Toast.makeText(this, "Preferences successfully saved." , Toast.LENGTH_SHORT).show()
            SettingsValues(this).save(checkModelType(is3D), volume.toString())
            finish()
        }
        resetButton.setOnClickListener {
            Toast.makeText(this, "Preferences successfully reset." , Toast.LENGTH_SHORT).show()
            SettingsValues(this).clear()
            is3D = settingsChoices.modelType != "2D"
            modelswitch.setChecked(is3D)
        }
    }

    private fun checkModelType(mode: Boolean): String {
        return if (mode)
            "3D"
        else
            "2D"
    }
}