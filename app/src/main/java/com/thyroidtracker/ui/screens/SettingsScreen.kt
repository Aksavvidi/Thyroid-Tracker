package com.thyroidtracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.*
import com.thyroidtracker.data.models.UserSettings
import com.thyroidtracker.viewmodel.MainViewModel
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun SettingsScreen(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var showTimePicker by remember { mutableStateOf(false) }
    var showDurationPicker by remember { mutableStateOf(false) }

    val settings = uiState.settings ?: UserSettings()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Settings",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Reminder Time
        item {
            SettingsItem(
                title = "Reminder Time",
                description = "When to remind you to take your pill",
                value = settings.reminderTime,
                onClick = { showTimePicker = true }
            )
        }

        // Golden Hour Duration
        item {
            SettingsItem(
                title = "Golden Hour Duration",
                description = "How long to wait before eating",
                value = "${settings.goldenHourDuration} minutes",
                onClick = { showDurationPicker = true }
            )
        }

        // Notifications Toggle
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Notifications",
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "Enable daily reminders",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Switch(
                        checked = settings.notificationsEnabled,
                        onCheckedChange = {
                            val newSettings = settings.copy(notificationsEnabled = it)
                            viewModel.updateSettings(newSettings)
                        }
                    )
                }
            }
        }

        // Reset/Data Management
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "⚠️ Data Management",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { viewModel.resetDay() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Reset Today's Data")
                    }
                }
            }
        }
    }

    // Time Picker Dialog
    if (showTimePicker) {
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = { Text("Select Reminder Time") },
            text = {
                // Simple time selection - you can implement a proper time picker
                Column {
                    Text("Current time: ${settings.reminderTime}")
                    Spacer(modifier = Modifier.height(8.dp))
                    // For simplicity, just showing info
                    Text("Use system clock to set time", fontSize = 12.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("OK")
                }
            }
        )
    }

    // Duration Picker Dialog
    if (showDurationPicker) {
        AlertDialog(
            onDismissRequest = { showDurationPicker = false },
            title = { Text("Select Golden Hour Duration") },
            text = {
                Column {
                    Text("Current: ${settings.goldenHourDuration} minutes")
                    Spacer(modifier = Modifier.height(8.dp))

                    // Quick options
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(30, 45, 60).forEach { duration ->
                            Button(
                                onClick = {
                                    val newSettings = settings.copy(goldenHourDuration = duration)
                                    viewModel.updateSettings(newSettings)
                                    showDurationPicker = false
                                },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("$duration")
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showDurationPicker = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsItem(
    title: String,
    description: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = title,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = value,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}