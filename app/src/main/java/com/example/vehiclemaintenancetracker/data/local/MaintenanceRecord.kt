package com.example.vehiclemaintenancetracker.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "maintenance_records")
data class MaintenanceRecord(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val vehicle: String,

    val serviceType: String,

    val description: String,

    val date: String,

    val price: Double
)