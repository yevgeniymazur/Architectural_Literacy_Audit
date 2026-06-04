package com.example.vehiclemaintenancetracker.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MaintenanceDao {

    @Insert
    suspend fun insertRecord(
        record: MaintenanceRecord
    )

    @Query("SELECT * FROM maintenance_records")
    fun getAllRecords():
            Flow<List<MaintenanceRecord>>
}