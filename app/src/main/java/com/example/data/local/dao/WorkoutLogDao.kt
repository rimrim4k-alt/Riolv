package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entities.WorkoutLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutLogDao {
    @Query("SELECT * FROM workout_logs ORDER BY completedAtEpochMillis DESC")
    fun observeAllLogs(): Flow<List<WorkoutLogEntity>>

    @Query(
        "SELECT * FROM workout_logs " +
            "WHERE completedAtEpochMillis >= :startMillis AND completedAtEpochMillis < :endMillis " +
            "ORDER BY completedAtEpochMillis DESC",
    )
    fun observeLogsBetween(startMillis: Long, endMillis: Long): Flow<List<WorkoutLogEntity>>

    @Query("SELECT COUNT(*) FROM workout_logs")
    fun observeTotalWorkouts(): Flow<Int>

    @Query("SELECT COALESCE(SUM(durationSeconds), 0) FROM workout_logs")
    fun observeTotalDurationSeconds(): Flow<Int>

    @Query("SELECT COALESCE(SUM(caloriesBurned), 0) FROM workout_logs")
    fun observeTotalCalories(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: WorkoutLogEntity): Long

    @Query("DELETE FROM workout_logs")
    suspend fun clearAllLogs()
}
