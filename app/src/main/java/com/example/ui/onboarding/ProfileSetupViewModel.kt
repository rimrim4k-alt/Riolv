package com.example.ui.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.ActivityLevel
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.Gender
import com.example.data.local.UserProfilePreferences
import com.example.data.local.WorkoutGoal
import com.example.data.repository.ProgressRepository
import com.example.data.repository.UserPreferencesRepository
import com.example.domain.BmiResult
import com.example.domain.FitnessCalculators
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class SetupPhase {
    QUESTIONS,
    BUILDING_PLAN,
    PLAN_READY,
}

data class ProfileSetupUiState(
    val stepIndex: Int = 0,
    val totalSteps: Int = 9,
    val phase: SetupPhase = SetupPhase.QUESTIONS,
    val buildProgress: Float = 0f,
    val gender: Gender = Gender.MALE,
    val focusAreas: Set<FocusArea> = setOf(FocusArea.FULL_BODY),
    val age: Int = 27,
    val heightCm: Int = 175,
    val weightKg: Float = 74f,
    val activityLevel: ActivityLevel = ActivityLevel.LIGHT,
    val goal: WorkoutGoal = WorkoutGoal.STAY_FIT,
    val pushUpLevel: DifficultyLevel = DifficultyLevel.INTERMEDIATE,
    val weeklyTargetDays: Int = 4,
) {
    fun toPreferences(onboardingCompleted: Boolean): UserProfilePreferences =
        UserProfilePreferences(
            onboardingCompleted = onboardingCompleted,
            gender = gender,
            focusAreas = focusAreas.ifEmpty { setOf(FocusArea.FULL_BODY) },
            age = age,
            heightCm = heightCm,
            weightKg = weightKg,
            activityLevel = activityLevel,
            goal = goal,
            pushUpLevel = pushUpLevel,
            weeklyTargetDays = weeklyTargetDays,
        )

    val computedBmi: BmiResult
        get() = FitnessCalculators.calculateBmi(weightKg = weightKg, heightCm = heightCm)

    val computedDailyCalories: Int
        get() = FitnessCalculators.calculateDailyCaloriesTarget(toPreferences(onboardingCompleted = false))
}

class ProfileSetupViewModel(
    private val preferencesRepository: UserPreferencesRepository,
    private val progressRepository: ProgressRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileSetupUiState())
    val uiState: StateFlow<ProfileSetupUiState> = _uiState.asStateFlow()

    fun selectGender(gender: Gender) {
        _uiState.update { it.copy(gender = gender) }
    }

    fun toggleFocusArea(area: FocusArea) {
        _uiState.update { state ->
            val current = state.focusAreas.toMutableSet()
            if (current.contains(area) && current.size > 1) {
                current.remove(area)
            } else {
                current.add(area)
            }
            state.copy(focusAreas = current)
        }
    }

    fun updateAge(age: Int) {
        _uiState.update { it.copy(age = age.coerceIn(14, 85)) }
    }

    fun updateHeightCm(heightCm: Int) {
        _uiState.update { it.copy(heightCm = heightCm.coerceIn(130, 220)) }
    }

    fun updateWeightKg(weightKg: Float) {
        val clamped = ((weightKg * 10f).toInt() / 10f).coerceIn(35f, 180f)
        _uiState.update { it.copy(weightKg = clamped) }
    }

    fun selectActivityLevel(level: ActivityLevel) {
        _uiState.update { it.copy(activityLevel = level) }
    }

    fun selectGoal(goal: WorkoutGoal) {
        _uiState.update { it.copy(goal = goal) }
    }

    fun selectPushUpLevel(level: DifficultyLevel) {
        _uiState.update { it.copy(pushUpLevel = level) }
    }

    fun selectWeeklyTargetDays(days: Int) {
        _uiState.update { it.copy(weeklyTargetDays = days.coerceIn(1, 7)) }
    }

    fun nextStep() {
        val state = _uiState.value
        if (state.stepIndex < state.totalSteps - 1) {
            _uiState.update { it.copy(stepIndex = it.stepIndex + 1) }
        } else {
            buildPlan()
        }
    }

    fun previousStep(): Boolean {
        val state = _uiState.value
        if (state.phase == SetupPhase.PLAN_READY) {
            _uiState.update { it.copy(phase = SetupPhase.QUESTIONS) }
            return true
        }
        if (state.phase == SetupPhase.BUILDING_PLAN) {
            return true
        }
        if (state.stepIndex > 0) {
            _uiState.update { it.copy(stepIndex = it.stepIndex - 1) }
            return true
        }
        return false
    }

    private fun buildPlan() {
        _uiState.update { it.copy(phase = SetupPhase.BUILDING_PLAN, buildProgress = 0.08f) }
        viewModelScope.launch {
            val steps = listOf(0.25f, 0.48f, 0.72f, 0.90f, 1.0f)
            for (progress in steps) {
                delay(220L)
                _uiState.update { it.copy(buildProgress = progress) }
            }
            delay(180L)
            _uiState.update { it.copy(phase = SetupPhase.PLAN_READY) }
        }
    }

    fun persistAndFinish(onDone: () -> Unit) {
        val current = _uiState.value
        viewModelScope.launch {
            preferencesRepository.saveProfile(current.toPreferences(onboardingCompleted = true))
            progressRepository.logWeight(
                weightKg = current.weightKg,
                note = "الوزن الابتدائي",
            )
            onDone()
        }
    }
}
