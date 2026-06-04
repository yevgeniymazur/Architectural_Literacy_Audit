package com.example.vehiclemaintenancetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vehiclemaintenancetracker.data.local.MaintenanceRecord
import com.example.vehiclemaintenancetracker.data.repository.MaintenanceRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MaintenanceViewModel(
    private val repository: MaintenanceRepository
) : ViewModel() {

    val records =
        repository.getAllRecords().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insertRecord(
        record: MaintenanceRecord
    ) {

        viewModelScope.launch {

            repository.insertRecord(record)
        }
    }
}