package com.example.ui.discover

import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.entities.WorkoutPlanEntity
import com.example.ui.components.parseFocusArea

val PopularSearchQueries = listOf("HIIT", "يوغا", "بطن", "صدر", "أكتاف", "أرجل")

fun filterWorkoutPlans(
    plans: List<WorkoutPlanEntity>,
    query: String,
    selectedDifficulty: DifficultyLevel?,
    selectedCategory: FocusArea?,
): List<WorkoutPlanEntity> {
    val trimmed = query.trim()
    return plans.filter { plan ->
        val matchesDifficulty = selectedDifficulty == null || plan.difficulty == selectedDifficulty.name
        val matchesCategory = selectedCategory == null || plan.category == selectedCategory.name
        val areaLabel = parseFocusArea(plan.category).labelAr
        val matchesQuery = trimmed.isEmpty() ||
            plan.titleAr.contains(trimmed, ignoreCase = true) ||
            plan.subtitleAr.contains(trimmed, ignoreCase = true) ||
            areaLabel.contains(trimmed, ignoreCase = true)
        matchesDifficulty && matchesCategory && matchesQuery
    }
}
