package com.example.mymiata

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.core.net.toUri
import androidx.core.view.isVisible
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MainActivity : AppCompatActivity() {

    private lateinit var mapView: MapView
    private lateinit var userPrefs: UserPrefs
    private lateinit var carImage: ImageView
    private lateinit var carModelContainer: FrameLayout
    private lateinit var carModelView: ComposeView
    private lateinit var licensePlateButton: Button
    private lateinit var irRemoteButton: Button
    private var isModelShown = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        userPrefs = UserPrefs(this)
        if (!userPrefs.isLoggedIn) {
            openLogin()
            return
        }

        setContentView(R.layout.activity_main)
        val welcomeTextView: TextView = findViewById(R.id.welcomeTextView)
        val licensePlateTextView: TextView = findViewById(R.id.licensePlateTextView)
        val carModelButton: Button = findViewById(R.id.carModelTextView)
        val bubbleMenu: View = findViewById(R.id.bubbleMenu)
        val mainBubbleMenu: View = findViewById(R.id.mainBubbleMenu)
        val logoutButton: Button = findViewById(R.id.logoutButton)
        val dialButton: Button = findViewById(R.id.button_dial)
        val settingsButton: Button = findViewById(R.id.settingsButton)
        licensePlateButton = findViewById(R.id.license_plate_button)
        irRemoteButton = findViewById(R.id.irRemoteButton)
        mapView = findViewById(R.id.mapView)
        carImage = findViewById(R.id.carImageView)
        carModelContainer = findViewById(R.id.carModelContainer)
        carModelView = findViewById(R.id.carModelView)

        welcomeTextView.text = getString(R.string.welcome_username, userPrefs.username)
        licensePlateTextView.text = userPrefs.licensePlate

        irRemoteButton.setOnClickListener {
            startActivity(Intent(this, IRRemoteActivity::class.java))
        }
        carModelButton.setOnClickListener { mainBubbleMenu.toggleVisibility() }
        licensePlateButton.setOnClickListener { bubbleMenu.toggleVisibility() }
        logoutButton.setOnClickListener { logout() }
        dialButton.setOnClickListener { openPhoneDialer(userPrefs.emergencyNumber) }
        settingsButton.setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
            mainBubbleMenu.toggleVisibility()
        }

        // MapView requires every lifecycle callback to be forwarded (see overrides below).
        mapView.onCreate(savedInstanceState?.getBundle(MAP_VIEW_STATE_KEY))
        mapView.getMapAsync { googleMap ->
            // TODO: replace with the car's real location once a data source exists.
            val carLocation = LatLng(-34.0, 151.0)
            googleMap.addMarker(
                MarkerOptions().position(carLocation).title(getString(R.string.car_location))
            )
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(carLocation, 15f))
        }
    }

    private val mapReady get() = ::mapView.isInitialized

    override fun onStart() {
        super.onStart()
        if (mapReady) mapView.onStart()
    }

    override fun onResume() {
        super.onResume()
        if (mapReady) mapView.onResume()
        val show3D = AppSettings(this).modelType == "3D"
        val modelURI = ModelStorage(this).modelUri
        carImage.isVisible = !show3D
        licensePlateButton.isVisible = !show3D
        irRemoteButton.isVisible = !show3D
        carModelContainer.isVisible = show3D
        if (show3D && !isModelShown && modelURI != null) {
                carModelView.setContent {
                    CarViewer(modelURI, Modifier.fillMaxSize())
                }
            isModelShown = true
        } else if ((!show3D && isModelShown) || modelURI == null) {
            carModelView.disposeComposition()
            isModelShown = false
        }
    }

    override fun onPause() {
        if (mapReady) mapView.onPause()
        super.onPause()
    }

    override fun onStop() {
        if (mapReady) mapView.onStop()
        super.onStop()
    }

    override fun onDestroy() {
        if (mapReady) mapView.onDestroy()
        super.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        if (mapReady) mapView.onLowMemory()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        if (mapReady) {
            val mapState = Bundle()
            mapView.onSaveInstanceState(mapState)
            outState.putBundle(MAP_VIEW_STATE_KEY, mapState)
        }
    }

    private fun logout() {
        userPrefs.clear()
        Toast.makeText(this, R.string.logged_out, Toast.LENGTH_SHORT).show()
        openLogin()
    }

    private fun openLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }

    private fun openPhoneDialer(phoneNumber: String?) {
        if (phoneNumber.isNullOrEmpty()) {
            Toast.makeText(this, R.string.phone_number_unavailable, Toast.LENGTH_SHORT).show()
            return
        }
        try {
            startActivity(Intent(Intent.ACTION_DIAL, "tel:${Uri.encode(phoneNumber)}".toUri()))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.no_dialer, Toast.LENGTH_SHORT).show()
        }
    }

    private fun View.toggleVisibility() {
        isVisible = !isVisible
    }

    private companion object {
        const val MAP_VIEW_STATE_KEY = "map_view_state"
    }
}

