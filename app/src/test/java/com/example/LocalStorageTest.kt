package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AlMuharrikDatabase
import com.example.data.local.AlMuharrikSeedData
import com.example.data.local.AppFeature
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.Phase1FreeEntitlements
import com.example.data.local.entities.WeightEntryEntity
import com.example.data.local.entities.WorkoutLogEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class LocalStorageTest {

    private lateinit var db: AlMuharrikDatabase

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AlMuharrikDatabase::class.java)
            .allowMainThreadQueries()
            .build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun seedIsIdempotentAndMatchesExerciseCounts() = runTest {
        db.seedIfEmpty()
        db.seedIfEmpty()

        val plans = db.workoutDao().getAllPlans().first()
        assertEquals(AlMuharrikSeedData.plans.size, plans.size)
        plans.forEach { plan ->
            val exercises = db.workoutDao().getExercisesForPlan(plan.id)
            assertEquals("Mismatch for plan ${plan.id}", plan.exerciseCount, exercises.size)
            assertEquals(exercises.map { it.orderIndex }, exercises.indices.toList())
        }
    }

    @Test
    fun searchAndFiltersReturnExpectedArabicPlans() = runTest {
        db.seedIfEmpty()
        val yogaPlans = db.workoutDao().getPlansByCategory(FocusArea.YOGA.name).first()
        assertTrue(yogaPlans.isNotEmpty())

        val beginnerPlans = db.workoutDao().getPlansByDifficulty(DifficultyLevel.BEGINNER.name).first()
        assertTrue(beginnerPlans.isNotEmpty())

        val hiitSearch = db.workoutDao().searchPlans("HIIT").first()
        assertEquals(1, hiitSearch.size)
        assertEquals("full_body_hiit", hiitSearch.first().id)
    }

    @Test
    fun workoutLogsAndWeightEntriesPersistAndClear() = runTest {
        val logDao = db.workoutLogDao()
        logDao.insertLog(
            WorkoutLogEntity(
                planId = "full_body_hiit",
                planTitleAr = "حرق دهون الجسم الكامل HIIT",
                category = FocusArea.FULL_BODY.name,
                completedAtEpochMillis = 1_700_000_000_000L,
                durationSeconds = 900,
                caloriesBurned = 210,
                exercisesCompleted = 6,
            ),
        )
        assertEquals(1, logDao.observeTotalWorkouts().first())
        assertEquals(900, logDao.observeTotalDurationSeconds().first())
        assertEquals(210, logDao.observeTotalCalories().first())
        logDao.clearAllLogs()
        assertEquals(0, logDao.observeTotalWorkouts().first())

        val weightDao = db.weightEntryDao()
        weightDao.insertEntry(WeightEntryEntity(weightKg = 76.5f, recordedAtEpochMillis = 1_000L))
        weightDao.insertEntry(WeightEntryEntity(weightKg = 75.2f, recordedAtEpochMillis = 2_000L))
        assertEquals(75.2f, weightDao.observeLatest().first()?.weightKg)
        weightDao.clearAllEntries()
        assertEquals(0, weightDao.observeAllAscending().first().size)
    }

    @Test
    fun allPhase1FeaturesAreFreeAndUnlocked() {
        AppFeature.entries.forEach { feature ->
            assertTrue("Expected $feature to be unlocked", Phase1FreeEntitlements.isUnlocked(feature))
        }
    }
}
