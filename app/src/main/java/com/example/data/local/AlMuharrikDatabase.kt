package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.local.dao.WeightEntryDao
import com.example.data.local.dao.WorkoutDao
import com.example.data.local.dao.WorkoutLogDao
import com.example.data.local.entities.ExerciseEntity
import com.example.data.local.entities.WeightEntryEntity
import com.example.data.local.entities.WorkoutLogEntity
import com.example.data.local.entities.WorkoutPlanEntity

@Database(
    entities = [
        WorkoutPlanEntity::class,
        ExerciseEntity::class,
        WorkoutLogEntity::class,
        WeightEntryEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class AlMuharrikDatabase : RoomDatabase() {
    abstract fun workoutDao(): WorkoutDao
    abstract fun workoutLogDao(): WorkoutLogDao
    abstract fun weightEntryDao(): WeightEntryDao

    suspend fun seedIfEmpty() {
        val dao = workoutDao()
        if (dao.countPlans() == 0) {
            dao.insertPlans(AlMuharrikSeedData.plans)
            dao.insertExercises(AlMuharrikSeedData.exercises)
        }
    }

    companion object {
        private const val DATABASE_NAME = "al_muharrik.db"

        @Volatile
        private var instance: AlMuharrikDatabase? = null

        fun getInstance(context: Context): AlMuharrikDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AlMuharrikDatabase::class.java,
                    DATABASE_NAME,
                ).build().also { instance = it }
            }
        }
    }
}
