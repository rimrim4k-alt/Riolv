package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_plans")
data class WorkoutPlanEntity(
    @PrimaryKey val id: String,
    val titleAr: String,
    val subtitleAr: String,
    val category: String,
    val difficulty: String,
    val durationMinutes: Int,
    val estimatedCalories: Int,
    val exerciseCount: Int,
    val isFeatured: Boolean = false,
    val isDailyPick: Boolean = false,
    val accentKey: String = "blue",
)
