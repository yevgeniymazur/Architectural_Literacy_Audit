package com.example.vehiclemaintenancetracker.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [MaintenanceRecord::class],
    version = 1
)
abstract class MaintenanceDatabase : RoomDatabase() {

    abstract fun maintenanceDao(): MaintenanceDao
}