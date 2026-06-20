package com.generalaeronautics.dronefleet.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "drones")
data class Drone(
    @PrimaryKey
    @SerializedName("droneId")
    val droneId: String,
    
    @SerializedName("droneName")
    val droneName: String,
    
    @SerializedName("battery")
    val battery: Int,
    
    @SerializedName("status")
    val status: String,
    
    @SerializedName("location")
    val location: String,
    
    val altitude: Double = 0.0,
    val speed: Double = 0.0,
    val lastUpdated: String = ""
) {
    enum class Status {
        FLYING, IDLE, CHARGING
    }

    fun getBatteryStatus(): BatteryStatus {
        return when {
            battery > 50 -> BatteryStatus.HEALTHY
            battery in 20..50 -> BatteryStatus.WARNING
            else -> BatteryStatus.CRITICAL
        }
    }
}

enum class BatteryStatus {
    HEALTHY, WARNING, CRITICAL
}
