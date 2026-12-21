package com.example.domain

import com.example.data.local.Gender
import com.example.data.local.UserProfilePreferences
import com.example.data.local.WorkoutGoal
import com.example.data.local.entities.ExerciseEntity
import com.example.data.local.entities.WorkoutLogEntity
import java.util.Calendar
import java.util.TimeZone
import kotlin.math.roundToInt

enum class BmiCategory(val labelAr: String) {
    UNDERWEIGHT("نحافة"),
    NORMAL("وزن طبيعي"),
    OVERWEIGHT("زيادة وزن"),
    OBESE("سمنة"),
}

data class BmiResult(
    val value: Float,
    val category: BmiCategory,
)

enum class ReportPeriod(val labelAr: String) {
    WEEK("هذا الأسبوع"),
    MONTH("هذا الشهر"),
    YEAR("هذا العام"),
}

data class ActivityBarBucket(
    val labelAr: String,
    val workoutsCount: Int,
    val caloriesBurned: Int,
    val durationMinutes: Int,
)

object FitnessCalculators {

    private const val MILLIS_PER_DAY = 86_400_000L

    fun calculateBmi(weightKg: Float, heightCm: Int): BmiResult {
        val safeWeight = weightKg.coerceAtLeast(20f)
        val safeHeightMeters = (heightCm.coerceAtLeast(100) / 100f)
        val raw = safeWeight / (safeHeightMeters * safeHeightMeters)
        val rounded = (raw * 10f).roundToInt() / 10f
        val category = when {
            rounded < 18.5f -> BmiCategory.UNDERWEIGHT
            rounded < 25f -> BmiCategory.NORMAL
            rounded < 30f -> BmiCategory.OVERWEIGHT
            else -> BmiCategory.OBESE
        }
        return BmiResult(value = rounded, category = category)
    }

    fun calculateDailyCaloriesTarget(profile: UserProfilePreferences): Int {
        val genderOffset = if (profile.gender == Gender.MALE) 5.0 else -161.0
        val bmr = (10.0 * profile.weightKg) +
            (6.25 * profile.heightCm) -
            (5.0 * profile.age) +
            genderOffset
        val maintenance = bmr * profile.activityLevel.multiplier
        val adjusted = when (profile.goal) {
            WorkoutGoal.LOSE_WEIGHT -> maintenance - 400.0
            WorkoutGoal.BUILD_MUSCLE -> maintenance + 280.0
            WorkoutGoal.STAY_FIT,
            WorkoutGoal.ENDURANCE,
            WorkoutGoal.FLEXIBILITY -> maintenance
        }
        return adjusted.roundToInt().coerceAtLeast(1200)
    }

    fun calculateSessionCalories(completedExercises: List<ExerciseEntity>): Int {
        return completedExercises.sumOf { it.caloriesEstimate.coerceAtLeast(0) }
    }

    fun epochMillisToEpochDay(
        epochMillis: Long,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): Long {
        val offset = timeZone.getOffset(epochMillis)
        return Math.floorDiv(epochMillis + offset, MILLIS_PER_DAY)
    }

    fun computeCurrentStreakDays(
        logs: List<WorkoutLogEntity>,
        todayEpochDay: Long = epochMillisToEpochDay(System.currentTimeMillis()),
        timeZone: TimeZone = TimeZone.getDefault(),
    ): Int {
        if (logs.isEmpty()) return 0
        val distinctDays = logs
            .map { epochMillisToEpochDay(it.completedAtEpochMillis, timeZone) }
            .toSet()

        val startDay = when {
            distinctDays.contains(todayEpochDay) -> todayEpochDay
            distinctDays.contains(todayEpochDay - 1) -> todayEpochDay - 1
            else -> return 0
        }

        var streak = 0
        var cursor = startDay
        while (distinctDays.contains(cursor)) {
            streak++
            cursor--
        }
        return streak
    }

    fun filterLogsForDay(
        logs: List<WorkoutLogEntity>,
        year: Int,
        month1Based: Int,
        dayOfMonth: Int,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): List<WorkoutLogEntity> {
        val cal = Calendar.getInstance(timeZone)
        return logs.filter { log ->
            cal.timeInMillis = log.completedAtEpochMillis
            cal.get(Calendar.YEAR) == year &&
                cal.get(Calendar.MONTH) + 1 == month1Based &&
                cal.get(Calendar.DAY_OF_MONTH) == dayOfMonth
        }
    }

    fun dayNumbersWithWorkoutsInMonth(
        logs: List<WorkoutLogEntity>,
        year: Int,
        month1Based: Int,
        timeZone: TimeZone = TimeZone.getDefault(),
    ): Set<Int> {
        val cal = Calendar.getInstance(timeZone)
        val result = mutableSetOf<Int>()
        logs.forEach { log ->
            cal.timeInMillis = log.completedAtEpochMillis
            if (cal.get(Calendar.YEAR) == year && cal.get(Calendar.MONTH) + 1 == month1Based) {
                result.add(cal.get(Calendar.DAY_OF_MONTH))
            }
        }
        return result
    }

    fun computePeriodBuckets(
        logs: List<WorkoutLogEntity>,
        period: ReportPeriod,
        nowMillis: Long = System.currentTimeMillis(),
        timeZone: TimeZone = TimeZone.getDefault(),
    ): List<ActivityBarBucket> {
        val dayLabels = arrayOf("ح", "ن", "ث", "ر", "خ", "ج", "س")
        val monthLabels = arrayOf("ينا", "فبر", "مار", "أبر", "ماي", "يون", "يول", "أغس", "سبت", "أكت", "نوف", "ديس")
        val cal = Calendar.getInstance(timeZone)

        return when (period) {
            ReportPeriod.WEEK -> {
                val todayDay = epochMillisToEpochDay(nowMillis, timeZone)
                val grouped = logs.groupBy { epochMillisToEpochDay(it.completedAtEpochMillis, timeZone) }
                (6 downTo 0).map { daysAgo ->
                    val targetDay = todayDay - daysAgo
                    cal.timeInMillis = targetDay * MILLIS_PER_DAY - timeZone.getOffset(nowMillis) + MILLIS_PER_DAY / 2
                    val dayOfWeekIndex = (cal.get(Calendar.DAY_OF_WEEK) - 1).coerceIn(0, 6)
                    val entries = grouped[targetDay].orEmpty()
                    ActivityBarBucket(
                        labelAr = dayLabels[dayOfWeekIndex],
                        workoutsCount = entries.size,
                        caloriesBurned = entries.sumOf { it.caloriesBurned },
                        durationMinutes = entries.sumOf { it.durationSeconds } / 60,
                    )
                }
            }

            ReportPeriod.MONTH -> {
                val todayDay = epochMillisToEpochDay(nowMillis, timeZone)
                val weekBuckets = (3 downTo 0).map { weekOffset ->
                    val endDay = todayDay - (weekOffset * 7L)
                    val startDay = endDay - 6L
                    val entries = logs.filter {
                        val d = epochMillisToEpochDay(it.completedAtEpochMillis, timeZone)
                        d in startDay..endDay
                    }
                    ActivityBarBucket(
                        labelAr = "أ${4 - weekOffset}",
                        workoutsCount = entries.size,
                        caloriesBurned = entries.sumOf { it.caloriesBurned },
                        durationMinutes = entries.sumOf { it.durationSeconds } / 60,
                    )
                }
                weekBuckets
            }

            ReportPeriod.YEAR -> {
                cal.timeInMillis = nowMillis
                val currentYear = cal.get(Calendar.YEAR)
                val currentMonth = cal.get(Calendar.MONTH)
                val entriesByMonth = logs.groupBy { log ->
                    cal.timeInMillis = log.completedAtEpochMillis
                    cal.get(Calendar.YEAR) to cal.get(Calendar.MONTH)
                }
                (5 downTo 0).map { monthsAgo ->
                    val totalMonths = currentYear * 12 + currentMonth - monthsAgo
                    val year = totalMonths / 12
                    val month = totalMonths % 12
                    val entries = entriesByMonth[year to month].orEmpty()
                    ActivityBarBucket(
                        labelAr = monthLabels[month],
                        workoutsCount = entries.size,
                        caloriesBurned = entries.sumOf { it.caloriesBurned },
                        durationMinutes = entries.sumOf { it.durationSeconds } / 60,
                    )
                }
            }
        }
    }
}
