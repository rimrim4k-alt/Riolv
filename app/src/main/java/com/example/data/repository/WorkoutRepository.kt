package com.example.data.repository

import com.example.data.local.AlMuharrikDatabase
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.dao.WorkoutDao
import com.example.data.local.entities.ExerciseEntity
import com.example.data.local.entities.WorkoutPlanEntity
import kotlinx.coroutines.flow.Flow

class WorkoutRepository(
    private val database: AlMuharrikDatabase,
    private val workoutDao: WorkoutDao = database.workoutDao(),
) {
    suspend fun ensureSeeded() {
        database.seedIfEmpty()
    }

    fun observeAllPlans(): Flow<List<WorkoutPlanEntity>> = workoutDao.getAllPlans()

    fun observeFeaturedPlans(): Flow<List<WorkoutPlanEntity>> = workoutDao.getFeaturedPlans()

    fun observeDailyPicks(): Flow<List<WorkoutPlanEntity>> = workoutDao.getDailyPicks()

    fun observePlansByCategory(category: FocusArea): Flow<List<WorkoutPlanEntity>> =
        workoutDao.getPlansByCategory(category.name)

    fun observePlansByDifficulty(difficulty: DifficultyLevel): Flow<List<WorkoutPlanEntity>> =
        workoutDao.getPlansByDifficulty(difficulty.name)

    fun searchPlans(query: String): Flow<List<WorkoutPlanEntity>> =
        workoutDao.searchPlans(query.trim())

    fun observePlanById(planId: String): Flow<WorkoutPlanEntity?> =
        workoutDao.observePlanById(planId)

    suspend fun getPlanById(planId: String): WorkoutPlanEntity? =
        workoutDao.getPlanById(planId)

    fun observeExercisesForPlan(planId: String): Flow<List<ExerciseEntity>> =
        workoutDao.observeExercisesForPlan(planId)

    suspend fun getExercisesForPlan(planId: String): List<ExerciseEntity> =
        workoutDao.getExercisesForPlan(planId)
}
