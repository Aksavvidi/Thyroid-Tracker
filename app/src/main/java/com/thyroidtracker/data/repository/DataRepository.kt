package com.thyroidtracker.data.repository

import com.thyroidtracker.data.models.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.util.*

// Simple repository with mock data (we'll connect to database later)
class DataRepository {

    // Get today's pill log
    suspend fun getTodayLog(): PillLog? {
        // For now, return null (no pill taken yet)
        // In real app, this would come from database
        return null
    }

    // Save pill log
    suspend fun savePillLog(log: PillLog) {
        // In real app, save to database
        println("Pill logged at: ${log.timestamp}")
    }

    // Get all food items
    fun getAllFoods(): Flow<List<FoodItem>> = flow {
        emit(getMockFoods())
    }

    // Get all medication interactions
    fun getMedications(): Flow<List<MedicationInteraction>> = flow {
        emit(getMockMedications())
    }

    // Get user settings
    fun getUserSettings(): Flow<UserSettings> = flow {
        emit(UserSettings())
    }

    // Update user settings
    suspend fun updateSettings(settings: UserSettings) {
        // In real app, save to preferences
        println("Settings updated: $settings")
    }

    // Mock data for demonstration
    private fun getMockFoods(): List<FoodItem> {
        return listOf(
            // 🔴 AVOID FIRST HOUR
            FoodItem(1, "Coffee", FoodCategory.AVOID_FIRST_HOUR, 60, "Wait at least 60 minutes"),
            FoodItem(2, "Tea", FoodCategory.AVOID_FIRST_HOUR, 60, "Wait at least 60 minutes"),
            FoodItem(3, "Milk", FoodCategory.AVOID_FIRST_HOUR, 60, "Wait at least 60 minutes"),
            FoodItem(4, "Yogurt", FoodCategory.AVOID_FIRST_HOUR, 60, "Wait at least 60 minutes"),

            // 🟡 WAIT 4 HOURS
            FoodItem(5, "High-fiber Cereal", FoodCategory.WAIT_FOUR_HOURS, 240, "May reduce absorption"),
            FoodItem(6, "Tofu", FoodCategory.WAIT_FOUR_HOURS, 240, "Soy products limit absorption"),
            FoodItem(7, "Soy Milk", FoodCategory.WAIT_FOUR_HOURS, 240, "Soy products limit absorption"),
            FoodItem(8, "Walnuts", FoodCategory.WAIT_FOUR_HOURS, 240, "High fiber content"),

            // 🟢 SAFE AFTER HOUR
            FoodItem(9, "Eggs", FoodCategory.SAFE_AFTER_HOUR, 60, "Excellent protein source"),
            FoodItem(10, "Chicken", FoodCategory.SAFE_AFTER_HOUR, 60, "Lean protein"),
            FoodItem(11, "Fish", FoodCategory.SAFE_AFTER_HOUR, 60, "Omega-3 rich"),
            FoodItem(12, "Fruit (except grapefruit)", FoodCategory.SAFE_AFTER_HOUR, 60, "Natural sugars")
        )
    }

    private fun getMockMedications(): List<MedicationInteraction> {
        return listOf(
            MedicationInteraction(1, "Iron Supplements", 240, "Binds to thyroid hormone"),
            MedicationInteraction(2, "Calcium Carbonate", 240, "Reduces absorption"),
            MedicationInteraction(3, "Antacids", 240, "Neutralizes stomach acid"),
            MedicationInteraction(4, "Multivitamins", 240, "Contains iron/calcium")
        )
    }
}