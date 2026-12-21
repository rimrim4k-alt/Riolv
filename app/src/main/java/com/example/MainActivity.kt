package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.local.ThemeMode
import com.example.data.local.UserProfilePreferences
import com.example.navigation.AlMuharrikNavShell
import com.example.ui.theme.AlMuharrikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
        )
        val container = (application as AlMuharrikApplication).container

        setContent {
            val prefs by container.userPreferencesRepository.preferencesFlow
                .collectAsStateWithLifecycle(initialValue = UserProfilePreferences())
            val plans by container.workoutRepository.observeAllPlans()
                .collectAsStateWithLifecycle(initialValue = emptyList())
            val logs by container.progressRepository.observeAllLogs()
                .collectAsStateWithLifecycle(initialValue = emptyList())

            LaunchedEffect(Unit) {
                container.workoutRepository.ensureSeeded()
            }

            val darkTheme = when (prefs.themeMode) {
                ThemeMode.DARK -> true
                ThemeMode.LIGHT -> false
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
            }

            AlMuharrikTheme(darkTheme = darkTheme) {
                AlMuharrikNavShell(
                    plansCount = plans.size,
                    completedWorkoutsCount = logs.size,
                    onboardingCompleted = prefs.onboardingCompleted,
                    userProfile = prefs,
                    allPlans = plans,
                    workoutLogs = logs,
                    workoutRepository = container.workoutRepository,
                    userPreferencesRepository = container.userPreferencesRepository,
                    progressRepository = container.progressRepository,
                )
            }
        }
    }
}
