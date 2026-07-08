package com.thyroidtracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thyroidtracker.data.models.*
import com.thyroidtracker.data.repository.DataRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*

class MainViewModel(
    private val repository: DataRepository = DataRepository()
) : ViewModel() {

    // State for UI
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    // Timer state
    private val _timerState = MutableStateFlow(GoldenHourState())
    val timerState: StateFlow<GoldenHourState> = _timerState.asStateFlow()

    // Timer job for countdown
    private var timerJob: kotlinx.coroutines.Job? = null

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            // Load foods
            repository.getAllFoods().collect { foods ->
                _uiState.update { it.copy(foods = foods) }
            }
        }

        viewModelScope.launch {
            // Load medications
            repository.getMedications().collect { medications ->
                _uiState.update { it.copy(medications = medications) }
            }
        }

        viewModelScope.launch {
            // Load settings
            repository.getUserSettings().collect { settings ->
                _uiState.update { it.copy(settings = settings) }
            }
        }
    }

    // User takes the pill
    fun logPillTaken() {
        viewModelScope.launch {
            val now = Date()
            val settings = _uiState.value.settings ?: UserSettings()
            val duration = settings.goldenHourDuration

            // Create log
            val log = PillLog(
                timestamp = now,
                isTaken = true,
                goldenHourStart = now,
                goldenHourEnd = Date(now.time + duration * 60 * 1000)
            )

            // Save to repository
            repository.savePillLog(log)

            // Start golden hour timer
            startGoldenHour(duration)

            // Update UI
            _uiState.update {
                it.copy(
                    lastPillTaken = now,
                    isPillTakenToday = true
                )
            }
        }
    }

    // Start the golden hour countdown
    private fun startGoldenHour(durationMinutes: Int) {
        // Cancel any existing timer
        timerJob?.cancel()

        var remainingSeconds = durationMinutes * 60

        // Update state
        _timerState.update {
            it.copy(
                isActive = true,
                remainingSeconds = remainingSeconds,
                isComplete = false
            )
        }

        // Start countdown
        timerJob = viewModelScope.launch {
            while (remainingSeconds > 0) {
                delay(1000) // Wait 1 second
                remainingSeconds--
                _timerState.update {
                    it.copy(remainingSeconds = remainingSeconds)
                }
            }

            // Timer complete
            _timerState.update {
                it.copy(
                    isActive = false,
                    isComplete = true
                )
            }

            // Show notification (in real app)
            println("🎉 Golden hour complete! You can now eat!")
        }
    }

    // Cancel the timer
    fun cancelTimer() {
        timerJob?.cancel()
        timerJob = null
        _timerState.update { GoldenHourState() }
    }

    // Update settings
    fun updateSettings(settings: UserSettings) {
        viewModelScope.launch {
            repository.updateSettings(settings)
            _uiState.update { it.copy(settings = settings) }
        }
    }

    // Reset for new day (for testing)
    fun resetDay() {
        _uiState.update {
            it.copy(
                isPillTakenToday = false,
                lastPillTaken = null
            )
        }
        cancelTimer()
    }

}

// UI State
data class MainUiState(
    val foods: List<FoodItem> = emptyList(),
    val medications: List<MedicationInteraction> = emptyList(),
    val settings: UserSettings? = null,
    val lastPillTaken: Date? = null,
    val isPillTakenToday: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)