package com.generalaeronautics.dronefleet.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.generalaeronautics.dronefleet.model.Drone

@Database(entities = [Drone::class], version = 1, exportSchema = false)
abstract class DroneDatabase : RoomDatabase() {
    abstract fun droneDao(): DroneDao

    companion object {
        @Volatile
        private var INSTANCE: DroneDatabase? = null

        fun getDatabase(context: Context): DroneDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DroneDatabase::class.java,
                    "drone_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
