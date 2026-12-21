package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "al_muharrik_preferences",
)

data class UserProfilePreferences(
    val onboardingCompleted: Boolean = false,
    val userName: String = "بطل المحرك",
    val gender: Gender = Gender.MALE,
    val focusAreas: Set<FocusArea> = setOf(FocusArea.FULL_BODY),
    val age: Int = 27,
    val heightCm: Int = 175,
    val weightKg: Float = 74f,
    val activityLevel: ActivityLevel = ActivityLevel.LIGHT,
    val goal: WorkoutGoal = WorkoutGoal.STAY_FIT,
    val pushUpLevel: DifficultyLevel = DifficultyLevel.INTERMEDIATE,
    val weeklyTargetDays: Int = 4,
    val themeMode: ThemeMode = ThemeMode.DARK,
    val soundMuted: Boolean = false,
    val voiceGuideEnabled: Boolean = true,
    val soundEffectsEnabled: Boolean = true,
    val defaultRestSeconds: Int = 20,
    val keepScreenOn: Boolean = true,
)

class UserPreferencesDataStore(
    private val dataStore: DataStore<Preferences>,
) {
    constructor(context: Context) : this(context.userPrefsDataStore)

    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val USER_NAME = stringPreferencesKey("user_name")
        val GENDER = stringPreferencesKey("gender")
        val FOCUS_AREAS = stringSetPreferencesKey("focus_areas")
        val AGE = intPreferencesKey("age")
        val HEIGHT_CM = intPreferencesKey("height_cm")
        val WEIGHT_KG = floatPreferencesKey("weight_kg")
        val ACTIVITY_LEVEL = stringPreferencesKey("activity_level")
        val GOAL = stringPreferencesKey("goal")
        val PUSH_UP_LEVEL = stringPreferencesKey("push_up_level")
        val WEEKLY_TARGET_DAYS = intPreferencesKey("weekly_target_days")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val SOUND_MUTED = booleanPreferencesKey("sound_muted")
        val VOICE_GUIDE_ENABLED = booleanPreferencesKey("voice_guide_enabled")
        val SOUND_EFFECTS_ENABLED = booleanPreferencesKey("sound_effects_enabled")
        val DEFAULT_REST_SECONDS = intPreferencesKey("default_rest_seconds")
        val KEEP_SCREEN_ON = booleanPreferencesKey("keep_screen_on")
    }

    val preferencesFlow: Flow<UserProfilePreferences> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            UserProfilePreferences(
                onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
                userName = prefs[Keys.USER_NAME] ?: "بطل المحرك",
                gender = enumOrDefault(prefs[Keys.GENDER], Gender.MALE),
                focusAreas = prefs[Keys.FOCUS_AREAS]
                    ?.mapNotNull { runCatching { FocusArea.valueOf(it) }.getOrNull() }
                    ?.takeIf { it.isNotEmpty() }
                    ?.toSet()
                    ?: setOf(FocusArea.FULL_BODY),
                age = prefs[Keys.AGE] ?: 27,
                heightCm = prefs[Keys.HEIGHT_CM] ?: 175,
                weightKg = prefs[Keys.WEIGHT_KG] ?: 74f,
                activityLevel = enumOrDefault(prefs[Keys.ACTIVITY_LEVEL], ActivityLevel.LIGHT),
                goal = enumOrDefault(prefs[Keys.GOAL], WorkoutGoal.STAY_FIT),
                pushUpLevel = enumOrDefault(prefs[Keys.PUSH_UP_LEVEL], DifficultyLevel.INTERMEDIATE),
                weeklyTargetDays = (prefs[Keys.WEEKLY_TARGET_DAYS] ?: 4).coerceIn(1, 7),
                themeMode = enumOrDefault(prefs[Keys.THEME_MODE], ThemeMode.DARK),
                soundMuted = prefs[Keys.SOUND_MUTED] ?: false,
                voiceGuideEnabled = prefs[Keys.VOICE_GUIDE_ENABLED] ?: true,
                soundEffectsEnabled = prefs[Keys.SOUND_EFFECTS_ENABLED] ?: true,
                defaultRestSeconds = (prefs[Keys.DEFAULT_REST_SECONDS] ?: 20).coerceIn(5, 120),
                keepScreenOn = prefs[Keys.KEEP_SCREEN_ON] ?: true,
            )
        }

    suspend fun saveProfile(profile: UserProfilePreferences) {
        dataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_COMPLETED] = profile.onboardingCompleted
            prefs[Keys.USER_NAME] = profile.userName
            prefs[Keys.GENDER] = profile.gender.name
            prefs[Keys.FOCUS_AREAS] = profile.focusAreas.map { it.name }.toSet()
            prefs[Keys.AGE] = profile.age.coerceIn(12, 95)
            prefs[Keys.HEIGHT_CM] = profile.heightCm.coerceIn(120, 230)
            prefs[Keys.WEIGHT_KG] = profile.weightKg.coerceIn(30f, 250f)
            prefs[Keys.ACTIVITY_LEVEL] = profile.activityLevel.name
            prefs[Keys.GOAL] = profile.goal.name
            prefs[Keys.PUSH_UP_LEVEL] = profile.pushUpLevel.name
            prefs[Keys.WEEKLY_TARGET_DAYS] = profile.weeklyTargetDays.coerceIn(1, 7)
            prefs[Keys.THEME_MODE] = profile.themeMode.name
            prefs[Keys.SOUND_MUTED] = profile.soundMuted
            prefs[Keys.VOICE_GUIDE_ENABLED] = profile.voiceGuideEnabled
            prefs[Keys.SOUND_EFFECTS_ENABLED] = profile.soundEffectsEnabled
            prefs[Keys.DEFAULT_REST_SECONDS] = profile.defaultRestSeconds.coerceIn(5, 120)
            prefs[Keys.KEEP_SCREEN_ON] = profile.keepScreenOn
        }
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        dataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        dataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setWeightKg(weightKg: Float) {
        dataStore.edit { it[Keys.WEIGHT_KG] = weightKg.coerceIn(30f, 250f) }
    }

    suspend fun updateSoundSettings(
        soundMuted: Boolean,
        voiceGuideEnabled: Boolean,
        soundEffectsEnabled: Boolean,
    ) {
        dataStore.edit { prefs ->
            prefs[Keys.SOUND_MUTED] = soundMuted
            prefs[Keys.VOICE_GUIDE_ENABLED] = voiceGuideEnabled
            prefs[Keys.SOUND_EFFECTS_ENABLED] = soundEffectsEnabled
        }
    }

    suspend fun updateWorkoutPreferences(
        defaultRestSeconds: Int,
        weeklyTargetDays: Int,
        keepScreenOn: Boolean,
    ) {
        dataStore.edit { prefs ->
            prefs[Keys.DEFAULT_REST_SECONDS] = defaultRestSeconds.coerceIn(5, 120)
            prefs[Keys.WEEKLY_TARGET_DAYS] = weeklyTargetDays.coerceIn(1, 7)
            prefs[Keys.KEEP_SCREEN_ON] = keepScreenOn
        }
    }

    suspend fun resetAll() {
        dataStore.edit { it.clear() }
    }

    private inline fun <reified T : Enum<T>> enumOrDefault(raw: String?, default: T): T {
        if (raw == null) return default
        return runCatching { enumValueOf<T>(raw) }.getOrDefault(default)
    }
}
