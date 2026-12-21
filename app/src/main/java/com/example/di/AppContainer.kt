package com.example.di

import android.content.Context
import com.example.data.local.AlMuharrikDatabase
import com.example.data.local.FeatureEntitlementProvider
import com.example.data.local.Phase1FreeEntitlements
import com.example.data.local.UserPreferencesDataStore
import com.example.data.repository.ProgressRepository
import com.example.data.repository.UserPreferencesRepository
import com.example.data.repository.WorkoutRepository

class AppContainer(context: Context) {
    private val appContext = context.applicationContext

    val database: AlMuharrikDatabase by lazy {
        AlMuharrikDatabase.getInstance(appContext)
    }

    val entitlements: FeatureEntitlementProvider = Phase1FreeEntitlements

    val workoutRepository: WorkoutRepository by lazy {
        WorkoutRepository(database = database)
    }

    val progressRepository: ProgressRepository by lazy {
        ProgressRepository(
            workoutLogDao = database.workoutLogDao(),
            weightEntryDao = database.weightEntryDao(),
        )
    }

    val userPreferencesRepository: UserPreferencesRepository by lazy {
        UserPreferencesRepository(
            dataStore = UserPreferencesDataStore(appContext),
            entitlements = entitlements,
        )
    }
}
