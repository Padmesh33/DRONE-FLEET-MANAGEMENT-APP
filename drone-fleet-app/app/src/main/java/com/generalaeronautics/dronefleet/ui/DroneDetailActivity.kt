package com.generalaeronautics.dronefleet.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.generalaeronautics.dronefleet.R
import com.generalaeronautics.dronefleet.databinding.ActivityDroneDetailBinding
import com.generalaeronautics.dronefleet.model.BatteryStatus
import com.generalaeronautics.dronefleet.model.Drone

class DroneDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDroneDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDroneDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        displayDroneDetails()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun displayDroneDetails() {
        val droneId = intent.getStringExtra("drone_id") ?: "N/A"
        val droneName = intent.getStringExtra("drone_name") ?: "N/A"
        val battery = intent.getIntExtra("battery", 0)
        val status = intent.getStringExtra("status") ?: "N/A"
        val location = intent.getStringExtra("location") ?: "N/A"
        val altitude = intent.getDoubleExtra("altitude", 0.0)
        val speed = intent.getDoubleExtra("speed", 0.0)
        val lastUpdated = intent.getStringExtra("last_updated") ?: "N/A"

        binding.apply {
            tvDroneId.text = "Drone ID: $droneId"
            tvDroneName.text = droneName
            tvStatus.text = "Status: $status"
            tvLocation.text = "Location: $location"
            tvAltitude.text = "Altitude: ${String.format("%.1f", altitude)} m"
            tvSpeed.text = "Speed: ${String.format("%.1f", speed)} km/h"
            tvLastUpdated.text = "Last Updated: $lastUpdated"

            // Battery details
            tvBatteryPercentage.text = "$battery%"
            pbBatteryDetail.progress = battery

            // Determine battery status
            val batteryStatus = when {
                battery > 50 -> BatteryStatus.HEALTHY
                battery in 20..50 -> BatteryStatus.WARNING
                else -> BatteryStatus.CRITICAL
            }

            val (statusText, color) = when (batteryStatus) {
                BatteryStatus.HEALTHY -> "Healthy" to R.color.battery_healthy
                BatteryStatus.WARNING -> "Warning" to R.color.battery_warning
                BatteryStatus.CRITICAL -> "Critical" to R.color.battery_critical
            }

            tvBatteryStatus.text = "Battery Status: $statusText"
            tvBatteryStatus.setTextColor(ContextCompat.getColor(this@DroneDetailActivity, color))
            pbBatteryDetail.progressDrawable.setTint(ContextCompat.getColor(this@DroneDetailActivity, color))
        }
    }
}
