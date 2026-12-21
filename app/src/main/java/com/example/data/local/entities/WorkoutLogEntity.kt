package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_logs")
data class WorkoutLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val planId: String,
    val planTitleAr: String,
    val category: String,
    val completedAtEpochMillis: Long,
    val durationSeconds: Int,
    val caloriesBurned: Int,
    val exercisesCompleted: Int,
)
