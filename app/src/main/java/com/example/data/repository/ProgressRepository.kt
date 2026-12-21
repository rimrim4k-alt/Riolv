package com.example.data.repository

import com.example.data.local.dao.WeightEntryDao
import com.example.data.local.dao.WorkoutLogDao
import com.example.data.local.entities.WeightEntryEntity
import com.example.data.local.entities.WorkoutLogEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProgressRepository(
    private val workoutLogDao: WorkoutLogDao,
    private val weightEntryDao: WeightEntryDao,
) {
    fun observeAllLogs(): Flow<List<WorkoutLogEntity>> = workoutLogDao.observeAllLogs()

    fun observeTotalWorkouts(): Flow<Int> = workoutLogDao.observeTotalWorkouts()

    fun observeTotalMinutes(): Flow<Int> =
        workoutLogDao.observeTotalDurationSeconds().map { it / 60 }

    fun observeTotalCalories(): Flow<Int> = workoutLogDao.observeTotalCalories()

    fun observeWeightEntries(): Flow<List<WeightEntryEntity>> =
        weightEntryDao.observeAllAscending()

    fun observeLatestWeight(): Flow<WeightEntryEntity?> =
        weightEntryDao.observeLatest()

    suspend fun recordCompletedWorkout(
        planId: String,
        planTitleAr: String,
        category: String,
        durationSeconds: Int,
        caloriesBurned: Int,
        exercisesCompleted: Int,
        completedAtEpochMillis: Long = System.currentTimeMillis(),
    ): Long {
        return workoutLogDao.insertLog(
            WorkoutLogEntity(
                planId = planId,
                planTitleAr = planTitleAr,
                category = category,
                completedAtEpochMillis = completedAtEpochMillis,
                durationSeconds = durationSeconds.coerceAtLeast(1),
                caloriesBurned = caloriesBurned.coerceAtLeast(0),
                exercisesCompleted = exercisesCompleted.coerceAtLeast(0),
            ),
        )
    }

    suspend fun logWeight(
        weightKg: Float,
        note: String = "",
        recordedAtEpochMillis: Long = System.currentTimeMillis(),
    ): Long {
        return weightEntryDao.insertEntry(
            WeightEntryEntity(
                weightKg = weightKg.coerceIn(30f, 250f),
                recordedAtEpochMillis = recordedAtEpochMillis,
                note = note.trim(),
            ),
        )
    }

    suspend fun deleteWeightEntry(id: Long) {
        weightEntryDao.deleteById(id)
    }

    suspend fun clearAllHistory() {
        workoutLogDao.clearAllLogs()
        weightEntryDao.clearAllEntries()
    }
}
