package com.example.ui.home

import com.example.data.local.FocusArea
import com.example.data.local.UserProfilePreferences
import com.example.data.local.entities.WorkoutLogEntity
import com.example.data.local.entities.WorkoutPlanEntity
import com.example.domain.FitnessCalculators

data class FocusAreaSummary(
    val area: FocusArea,
    val plansCount: Int,
)

data class HomeUiState(
    val userName: String = "بطل المحرك",
    val goalLabelAr: String = "الحفاظ على اللياقة",
    val streakDays: Int = 0,
    val featuredPlans: List<WorkoutPlanEntity> = emptyList(),
    val dailyPicks: List<WorkoutPlanEntity> = emptyList(),
    val focusSummaries: List<FocusAreaSummary> = emptyList(),
)

fun buildHomeUiState(
    profile: UserProfilePreferences,
    allPlans: List<WorkoutPlanEntity>,
    logs: List<WorkoutLogEntity>,
): HomeUiState {
    val prioritizedFeatured = allPlans
        .sortedByDescending { plan ->
            val areaMatch = profile.focusAreas.any { it.name == plan.category }
            (if (areaMatch) 2 else 0) + (if (plan.isFeatured) 1 else 0)
        }
        .take(5)

    val daily = allPlans.filter { it.isDailyPick }.ifEmpty { allPlans.take(3) }

    val summaries = FocusArea.entries.map { area ->
        FocusAreaSummary(
            area = area,
            plansCount = allPlans.count { it.category == area.name },
        )
    }

    return HomeUiState(
        userName = profile.userName,
        goalLabelAr = profile.goal.labelAr,
        streakDays = FitnessCalculators.computeCurrentStreakDays(logs),
        featuredPlans = prioritizedFeatured,
        dailyPicks = daily,
        focusSummaries = summaries,
    )
}
