package com.thyroidtracker.data.models

import java.util.Date

// Simple data class for tracking pill intake
data class PillLog(
    val id: Int = 0,
    val timestamp: Date = Date(),
    val isTaken: Boolean = false,
    val goldenHourStart: Date? = null,
    val goldenHourEnd: Date? = null
)

// User settings
data class UserSettings(
    val reminderTime: String = "07:00", // Format: "HH:mm"
    val goldenHourDuration: Int = 45, // Minutes (30-60)
    val notificationsEnabled: Boolean = true
)

// Food categories with colors
enum class FoodCategory {
    AVOID_FIRST_HOUR,  // Red - Don't eat for 60 min
    WAIT_FOUR_HOURS,   // Yellow - Wait 4 hours
    SAFE_AFTER_HOUR    // Green - Safe after 60 min
}

// Food item
data class FoodItem(
    val id: Int,
    val name: String,
    val category: FoodCategory,
    val waitTime: Int, // Minutes to wait
    val description: String = ""
)

// Medication that interacts with thyroid medication
data class MedicationInteraction(
    val id: Int,
    val name: String,
    val waitTimeMinutes: Int = 240, // 4 hours default
    val description: String,
    val isActive: Boolean = true
)

// Timer state
data class GoldenHourState(
    val isActive: Boolean = false,
    val remainingSeconds: Int = 0,
    val isComplete: Boolean = false
)