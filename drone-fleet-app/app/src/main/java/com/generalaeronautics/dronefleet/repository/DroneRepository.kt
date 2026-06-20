package com.generalaeronautics.dronefleet.repository

import com.generalaeronautics.dronefleet.db.DroneDao
import com.generalaeronautics.dronefleet.model.Drone
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class DroneRepository(private val droneDao: DroneDao) {

    fun getAllDrones(): Flow<List<Drone>> = droneDao.getAllDrones()

    fun getDroneById(droneId: String): Flow<Drone?> = flow {
        emit(droneDao.getDroneById(droneId))
    }

    fun searchDrones(query: String): Flow<List<Drone>> = droneDao.searchDrones(query)

    suspend fun insertDrone(drone: Drone) {
        droneDao.insertDrone(drone)
    }

    suspend fun insertAllDrones(drones: List<Drone>) {
        droneDao.insertAll(drones)
    }

    suspend fun deleteDrone(drone: Drone) {
        droneDao.delete(drone)
    }

    fun getInitialDroneList(): Flow<List<Drone>> = flow {
        // Return mock data
        val mockDrones = listOf(
            Drone(
                droneId = "GA-001",
                droneName = "Survey Drone",
                battery = 85,
                status = "Flying",
                location = "Mysore",
                altitude = 1500.0,
                speed = 45.5,
                lastUpdated = "2024-06-20 09:30 AM"
            ),
            Drone(
                droneId = "GA-002",
                droneName = "Spray Drone",
                battery = 42,
                status = "Idle",
                location = "Mandya",
                altitude = 0.0,
                speed = 0.0,
                lastUpdated = "2024-06-20 08:15 AM"
            ),
            Drone(
                droneId = "GA-003",
                droneName = "Mapping Drone",
                battery = 18,
                status = "Charging",
                location = "Bangalore",
                altitude = 0.0,
                speed = 0.0,
                lastUpdated = "2024-06-20 07:45 AM"
            ),
            Drone(
                droneId = "GA-004",
                droneName = "Inspection Drone",
                battery = 67,
                status = "Flying",
                location = "Tumkur",
                altitude = 2000.0,
                speed = 52.3,
                lastUpdated = "2024-06-20 09:20 AM"
            ),
            Drone(
                droneId = "GA-005",
                droneName = "Agriculture Drone",
                battery = 95,
                status = "Idle",
                location = "Hassan",
                altitude = 0.0,
                speed = 0.0,
                lastUpdated = "2024-06-20 09:40 AM"
            )
        )
        // Insert into database
        insertAllDrones(mockDrones)
        emit(mockDrones)
    }
}
