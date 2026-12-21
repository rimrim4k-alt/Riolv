package com.example.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "exercises",
    foreignKeys = [
        ForeignKey(
            entity = WorkoutPlanEntity::class,
            parentColumns = ["id"],
            childColumns = ["planId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index(value = ["planId"])],
)
data class ExerciseEntity(
    @PrimaryKey val id: String,
    val planId: String,
    val orderIndex: Int,
    val titleAr: String,
    val instructionsAr: String,
    val muscleGroup: String,
    val type: String,
    val targetValue: Int,
    val restSeconds: Int,
    val caloriesEstimate: Int,
    val poseKey: String,
)
