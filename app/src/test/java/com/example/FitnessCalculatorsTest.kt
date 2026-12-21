package com.example

import com.example.data.local.ActivityLevel
import com.example.data.local.AlMuharrikSeedData
import com.example.data.local.FocusArea
import com.example.data.local.Gender
import com.example.data.local.UserProfilePreferences
import com.example.data.local.WorkoutGoal
import com.example.data.local.entities.WorkoutLogEntity
import com.example.domain.BmiCategory
import com.example.domain.FitnessCalculators
import com.example.domain.ReportPeriod
import java.util.Calendar
import java.util.TimeZone
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FitnessCalculatorsTest {

    private val utc: TimeZone = TimeZone.getTimeZone("UTC")

    @Test
    fun calculateBmiCategorizesAllRanges() {
        assertEquals(BmiCategory.UNDERWEIGHT, FitnessCalculators.calculateBmi(50f, 175).category)
        val normal = FitnessCalculators.calculateBmi(70f, 175)
        assertEquals(BmiCategory.NORMAL, normal.category)
        assertEquals(22.9f, normal.value, 0.05f)
        assertEquals(BmiCategory.OVERWEIGHT, FitnessCalculators.calculateBmi(85f, 175).category)
        assertEquals(BmiCategory.OBESE, FitnessCalculators.calculateBmi(105f, 175).category)
    }

    @Test
    fun dailyCalorieTargetReflectsGoalAndActivity() {
        val base = UserProfilePreferences(
            gender = Gender.MALE,
            age = 28,
            heightCm = 178,
            weightKg = 76f,
            activityLevel = ActivityLevel.MODERATE,
            goal = WorkoutGoal.STAY_FIT,
        )
        val maintain = FitnessCalculators.calculateDailyCaloriesTarget(base)
        val cut = FitnessCalculators.calculateDailyCaloriesTarget(base.copy(goal = WorkoutGoal.LOSE_WEIGHT))
        val bulk = FitnessCalculators.calculateDailyCaloriesTarget(base.copy(goal = WorkoutGoal.BUILD_MUSCLE))

        assertTrue(cut < maintain)
        assertTrue(bulk > maintain)
        assertTrue(cut >= 1200)
    }

    @Test
    fun calculateSessionCaloriesSumsExercises() {
        val hiitExercises = AlMuharrikSeedData.exercises.filter { it.planId == "full_body_hiit" }
        assertEquals(210, FitnessCalculators.calculateSessionCalories(hiitExercises))
    }

    @Test
    fun streakCountsConsecutiveDaysFromTodayOrYesterday() {
        val day = 20_000L
        val logs = listOf(
            logAtDay(day),
            logAtDay(day - 1),
            logAtDay(day - 2),
            logAtDay(day - 4),
        )
        assertEquals(3, FitnessCalculators.computeCurrentStreakDays(logs, todayEpochDay = day, timeZone = utc))
        assertEquals(3, FitnessCalculators.computeCurrentStreakDays(logs, todayEpochDay = day + 1, timeZone = utc))
        assertEquals(0, FitnessCalculators.computeCurrentStreakDays(logs, todayEpochDay = day + 2, timeZone = utc))
    }

    @Test
    fun calendarHelpersAndReportBucketsAggregateCorrectly() {
        val cal = Calendar.getInstance(utc).apply {
            set(2026, Calendar.MAY, 15, 10, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val day15Millis = cal.timeInMillis
        cal.set(Calendar.DAY_OF_MONTH, 12)
        val day12Millis = cal.timeInMillis

        val logs = listOf(
            WorkoutLogEntity(planId = "p1", planTitleAr = "ت1", category = FocusArea.FULL_BODY.name, completedAtEpochMillis = day15Millis, durationSeconds = 900, caloriesBurned = 200, exercisesCompleted = 5),
            WorkoutLogEntity(planId = "p2", planTitleAr = "ت2", category = FocusArea.YOGA.name, completedAtEpochMillis = day12Millis, durationSeconds = 600, caloriesBurned = 80, exercisesCompleted = 4),
        )

        val daysInMay = FitnessCalculators.dayNumbersWithWorkoutsInMonth(logs, 2026, 5, utc)
        assertEquals(setOf(12, 15), daysInMay)

        val onDay15 = FitnessCalculators.filterLogsForDay(logs, 2026, 5, 15, utc)
        assertEquals(1, onDay15.size)
        assertEquals(200, onDay15.first().caloriesBurned)

        val weekBuckets = FitnessCalculators.computePeriodBuckets(logs, ReportPeriod.WEEK, day15Millis, utc)
        assertEquals(7, weekBuckets.size)
        assertEquals(280, weekBuckets.sumOf { it.caloriesBurned })

        val monthBuckets = FitnessCalculators.computePeriodBuckets(logs, ReportPeriod.MONTH, day15Millis, utc)
        assertEquals(4, monthBuckets.size)
        assertEquals(2, monthBuckets.sumOf { it.workoutsCount })

        val yearBuckets = FitnessCalculators.computePeriodBuckets(logs, ReportPeriod.YEAR, day15Millis, utc)
        assertEquals(6, yearBuckets.size)
        assertEquals(25, yearBuckets.sumOf { it.durationMinutes })
    }

    private fun logAtDay(epochDay: Long): WorkoutLogEntity = WorkoutLogEntity(
        planId = "full_body_hiit",
        planTitleAr = "تمرين",
        category = FocusArea.FULL_BODY.name,
        completedAtEpochMillis = epochDay * 86_400_000L + 3_600_000L,
        durationSeconds = 600,
        caloriesBurned = 100,
        exercisesCompleted = 5,
    )
}
