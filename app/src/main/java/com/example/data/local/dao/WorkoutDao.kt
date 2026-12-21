package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entities.ExerciseEntity
import com.example.data.local.entities.WorkoutPlanEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    @Query("SELECT * FROM workout_plans ORDER BY isFeatured DESC, isDailyPick DESC, titleAr ASC")
    fun getAllPlans(): Flow<List<WorkoutPlanEntity>>

    @Query("SELECT * FROM workout_plans WHERE isFeatured = 1 ORDER BY durationMinutes ASC")
    fun getFeaturedPlans(): Flow<List<WorkoutPlanEntity>>

    @Query("SELECT * FROM workout_plans WHERE isDailyPick = 1 ORDER BY durationMinutes ASC")
    fun getDailyPicks(): Flow<List<WorkoutPlanEntity>>

    @Query("SELECT * FROM workout_plans WHERE category = :category ORDER BY difficulty ASC, durationMinutes ASC")
    fun getPlansByCategory(category: String): Flow<List<WorkoutPlanEntity>>

    @Query("SELECT * FROM workout_plans WHERE difficulty = :difficulty ORDER BY durationMinutes ASC")
    fun getPlansByDifficulty(difficulty: String): Flow<List<WorkoutPlanEntity>>

    @Query(
        "SELECT * FROM workout_plans " +
            "WHERE titleAr LIKE '%' || :query || '%' OR subtitleAr LIKE '%' || :query || '%' " +
            "ORDER BY isFeatured DESC, titleAr ASC",
    )
    fun searchPlans(query: String): Flow<List<WorkoutPlanEntity>>

    @Query("SELECT * FROM workout_plans WHERE id = :planId LIMIT 1")
    fun observePlanById(planId: String): Flow<WorkoutPlanEntity?>

    @Query("SELECT * FROM workout_plans WHERE id = :planId LIMIT 1")
    suspend fun getPlanById(planId: String): WorkoutPlanEntity?

    @Query("SELECT * FROM exercises WHERE planId = :planId ORDER BY orderIndex ASC")
    fun observeExercisesForPlan(planId: String): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE planId = :planId ORDER BY orderIndex ASC")
    suspend fun getExercisesForPlan(planId: String): List<ExerciseEntity>

    @Query("SELECT COUNT(*) FROM workout_plans")
    suspend fun countPlans(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlans(plans: List<WorkoutPlanEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercises(exercises: List<ExerciseEntity>)
}
