package com.example.vehiclemaintenancetracker.data.repository

import com.example.vehiclemaintenancetracker.data.local.MaintenanceDao
import com.example.vehiclemaintenancetracker.data.local.MaintenanceRecord
import kotlinx.coroutines.flow.Flow

class MaintenanceRepositoryImpl(
    private val dao: MaintenanceDao
) : MaintenanceRepository {

    override suspend fun insertRecord(
        record: MaintenanceRecord
    ) {
        dao.insertRecord(record)
    }

    override fun getAllRecords():
            Flow<List<MaintenanceRecord>> {

        return dao.getAllRecords()
    }
}