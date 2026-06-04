package com.example.vehiclemaintenancetracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.vehiclemaintenancetracker.data.repository.MaintenanceRepository

class MaintenanceViewModelFactory(
    private val repository: MaintenanceRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                MaintenanceViewModel::class.java
            )
        ) {

            @Suppress("UNCHECKED_CAST")
            return MaintenanceViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class"
        )
    }
}