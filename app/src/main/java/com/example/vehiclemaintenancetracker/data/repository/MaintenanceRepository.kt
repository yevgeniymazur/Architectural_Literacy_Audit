package com.example.vehiclemaintenancetracker.data.repository

import com.example.vehiclemaintenancetracker.data.local.MaintenanceRecord
import kotlinx.coroutines.flow.Flow

interface MaintenanceRepository {

    suspend fun insertRecord(
        record: MaintenanceRecord
    )

    fun getAllRecords():
            Flow<List<MaintenanceRecord>>
}