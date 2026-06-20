package com.generalaeronautics.dronefleet.db

import androidx.room.*
import com.generalaeronautics.dronefleet.model.Drone
import kotlinx.coroutines.flow.Flow

@Dao
interface DroneDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(drones: List<Drone>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDrone(drone: Drone)

    @Delete
    suspend fun delete(drone: Drone)

    @Query("SELECT * FROM drones")
    fun getAllDrones(): Flow<List<Drone>>

    @Query("SELECT * FROM drones WHERE droneId = :droneId")
    suspend fun getDroneById(droneId: String): Drone?

    @Query("SELECT * FROM drones WHERE droneName LIKE '%' || :query || '%' OR droneId LIKE '%' || :query || '%' OR location LIKE '%' || :query || '%'")
    fun searchDrones(query: String): Flow<List<Drone>>

    @Query("DELETE FROM drones")
    suspend fun deleteAllDrones()
}
