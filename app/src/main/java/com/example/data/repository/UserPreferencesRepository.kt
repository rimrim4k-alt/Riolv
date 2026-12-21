package com.example.data.repository

import com.example.data.local.AppFeature
import com.example.data.local.FeatureEntitlementProvider
import com.example.data.local.Phase1FreeEntitlements
import com.example.data.local.ThemeMode
import com.example.data.local.UserPreferencesDataStore
import com.example.data.local.UserProfilePreferences
import kotlinx.coroutines.flow.Flow

class UserPreferencesRepository(
    private val dataStore: UserPreferencesDataStore,
    private val entitlements: FeatureEntitlementProvider = Phase1FreeEntitlements,
) {
    val preferencesFlow: Flow<UserProfilePreferences> = dataStore.preferencesFlow

    fun isFeatureUnlocked(feature: AppFeature): Boolean = entitlements.isUnlocked(feature)

    suspend fun saveProfile(profile: UserProfilePreferences) = dataStore.saveProfile(profile)

    suspend fun setOnboardingCompleted(completed: Boolean) =
        dataStore.setOnboardingCompleted(completed)

    suspend fun setThemeMode(mode: ThemeMode) = dataStore.setThemeMode(mode)

    suspend fun setWeightKg(weightKg: Float) = dataStore.setWeightKg(weightKg)

    suspend fun updateSoundSettings(
        soundMuted: Boolean,
        voiceGuideEnabled: Boolean,
        soundEffectsEnabled: Boolean,
    ) = dataStore.updateSoundSettings(
        soundMuted = soundMuted,
        voiceGuideEnabled = voiceGuideEnabled,
        soundEffectsEnabled = soundEffectsEnabled,
    )

    suspend fun updateWorkoutPreferences(
        defaultRestSeconds: Int,
        weeklyTargetDays: Int,
        keepScreenOn: Boolean,
    ) = dataStore.updateWorkoutPreferences(
        defaultRestSeconds = defaultRestSeconds,
        weeklyTargetDays = weeklyTargetDays,
        keepScreenOn = keepScreenOn,
    )

    suspend fun resetAll() = dataStore.resetAll()
}
