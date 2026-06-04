package com.example.vehiclemaintenancetracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.vehiclemaintenancetracker.data.local.MaintenanceDatabase
import com.example.vehiclemaintenancetracker.data.local.MaintenanceRecord
import com.example.vehiclemaintenancetracker.data.repository.MaintenanceRepositoryImpl
import com.example.vehiclemaintenancetracker.ui.theme.VehicleMaintenanceTrackerTheme
import com.example.vehiclemaintenancetracker.viewmodel.MaintenanceViewModel
import com.example.vehiclemaintenancetracker.viewmodel.MaintenanceViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            MaintenanceDatabase::class.java,
            "maintenance_db"
        ).build()

        val repository =
            MaintenanceRepositoryImpl(
                database.maintenanceDao()
            )

        val factory =
            MaintenanceViewModelFactory(repository)

        setContent {

            VehicleMaintenanceTrackerTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    val viewModel: MaintenanceViewModel =
                        viewModel(factory = factory)

                    val records by
                    viewModel.records.collectAsState()

                    var showDialog by remember {
                        mutableStateOf(false)
                    }

                    var expanded by remember {
                        mutableStateOf(false)
                    }

                    var vehicle by remember {
                        mutableStateOf("")
                    }

                    var selectedService by remember {
                        mutableStateOf("Oil Change")
                    }

                    var customDescription by remember {
                        mutableStateOf("")
                    }

                    var date by remember {
                        mutableStateOf("")
                    }

                    var price by remember {
                        mutableStateOf("")
                    }

                    val serviceOptions = listOf(
                        "Oil Change",
                        "Brake Service",
                        "Tire Rotation",
                        "Tire Replacement",
                        "Other"
                    )

                    Scaffold(

                        floatingActionButton = {

                            FloatingActionButton(
                                onClick = {
                                    showDialog = true
                                }
                            ) {

                                Text("+")
                            }
                        }

                    ) { padding ->

                        LazyColumn(
                            modifier = Modifier
                                .padding(padding)
                                .fillMaxSize()
                                .padding(16.dp)
                        ) {

                            items(
                                records,
                                key = { it.id }
                            ) { record ->

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 12.dp)
                                ) {

                                    Column(
                                        modifier = Modifier
                                            .padding(16.dp)
                                    ) {

                                        Text(
                                            text = record.vehicle,
                                            style =
                                                MaterialTheme.typography.titleMedium
                                        )

                                        Spacer(
                                            modifier =
                                                Modifier.height(4.dp)
                                        )

                                        Text(
                                            text =
                                                "Service: ${record.serviceType}"
                                        )

                                        Text(
                                            text =
                                                "Description: ${record.description}"
                                        )

                                        Text(
                                            text =
                                                "Date: ${record.date}"
                                        )

                                        Text(
                                            text =
                                                "Price: $${record.price}"
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (showDialog) {

                        AlertDialog(

                            onDismissRequest = {
                                showDialog = false
                            },

                            title = {
                                Text("Add Maintenance Record")
                            },

                            text = {

                                Column {

                                    OutlinedTextField(
                                        value = vehicle,

                                        onValueChange = {
                                            vehicle = it
                                        },

                                        label = {
                                            Text("Vehicle")
                                        }
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(8.dp)
                                    )

                                    Button(
                                        onClick = {
                                            expanded = true
                                        }
                                    ) {

                                        Text(selectedService)
                                    }

                                    DropdownMenu(
                                        expanded = expanded,

                                        onDismissRequest = {
                                            expanded = false
                                        }
                                    ) {

                                        serviceOptions.forEach { service ->

                                            DropdownMenuItem(
                                                text = {
                                                    Text(service)
                                                },

                                                onClick = {
                                                    selectedService =
                                                        service

                                                    expanded = false
                                                }
                                            )
                                        }
                                    }

                                    if (selectedService == "Other") {

                                        Spacer(
                                            modifier =
                                                Modifier.height(8.dp)
                                        )

                                        OutlinedTextField(
                                            value =
                                                customDescription,

                                            onValueChange = {
                                                customDescription = it
                                            },

                                            label = {
                                                Text("Description")
                                            }
                                        )
                                    }

                                    Spacer(
                                        modifier =
                                            Modifier.height(8.dp)
                                    )

                                    OutlinedTextField(
                                        value = date,

                                        onValueChange = {
                                            date = it
                                        },

                                        label = {
                                            Text("Date")
                                        }
                                    )

                                    Spacer(
                                        modifier =
                                            Modifier.height(8.dp)
                                    )

                                    OutlinedTextField(
                                        value = price,

                                        onValueChange = {
                                            price = it
                                        },

                                        label = {
                                            Text("Price")
                                        }
                                    )
                                }
                            },

                            confirmButton = {

                                Button(
                                    onClick = {

                                        viewModel.insertRecord(

                                            MaintenanceRecord(

                                                vehicle = vehicle,

                                                serviceType =
                                                    selectedService,

                                                description =
                                                    if (
                                                        selectedService
                                                        == "Other"
                                                    )
                                                        customDescription
                                                    else
                                                        selectedService,

                                                date = date,

                                                price =
                                                    price.toDoubleOrNull()
                                                        ?: 0.0
                                            )
                                        )

                                        showDialog = false

                                        vehicle = ""
                                        customDescription = ""
                                        date = ""
                                        price = ""
                                    }
                                ) {

                                    Text("Save")
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

