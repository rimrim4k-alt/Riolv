package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.data.local.ActivityLevel
import com.example.data.local.FocusArea
import com.example.data.local.Gender
import com.example.data.local.WorkoutGoal
import com.example.ui.onboarding.OnboardingScreen
import com.example.ui.onboarding.ProfileSetupScreen
import com.example.ui.onboarding.ProfileSetupUiState
import com.example.ui.theme.AlMuharrikTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w412dp-h892dp-mdpi")
class OnboardingFlowTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun onboardingAdvancesThroughThreeSlidesAndStartsSetup() {
        var startedSetup = false
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                OnboardingScreen(
                    onSkip = {},
                    onContinueToSetup = { startedSetup = true },
                )
            }
        }

        composeTestRule.onNodeWithText("رحلتك الرياضية تبدأ من هنا").assertIsDisplayed()
        composeTestRule.onNodeWithTag("onboarding_next_button").performClick()
        composeTestRule.onNodeWithText("خطة تمارين مصممة لك").assertIsDisplayed()
        composeTestRule.onNodeWithTag("onboarding_next_button").performClick()
        composeTestRule.onNodeWithText("تابع تقدمك بدقة كاملة").assertIsDisplayed()
        composeTestRule.onNodeWithTag("onboarding_start_button").performClick()
        composeTestRule.runOnIdle { assertTrue(startedSetup) }
    }

    @Test
    fun profileSetupScreenSelectsGenderAndAdvances() {
        var selectedGender = Gender.MALE
        var nextPressed = false
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                ProfileSetupScreen(
                    state = ProfileSetupUiState(stepIndex = 0, gender = Gender.MALE),
                    onSelectGender = { selectedGender = it },
                    onToggleFocusArea = {},
                    onAgeChange = {},
                    onHeightChange = {},
                    onWeightChange = {},
                    onSelectActivityLevel = {},
                    onSelectGoal = {},
                    onSelectPushUpLevel = {},
                    onSelectWeeklyDays = {},
                    onNext = { nextPressed = true },
                    onBack = {},
                    onSkipAll = {},
                    onFinishPlanReady = {},
                )
            }
        }

        composeTestRule.onNodeWithText("اختر الجنس").assertIsDisplayed()
        composeTestRule.onNodeWithTag("gender_female").performClick()
        composeTestRule.onNodeWithTag("setup_continue_button").performClick()

        composeTestRule.runOnIdle {
            assertEquals(Gender.FEMALE, selectedGender)
            assertTrue(nextPressed)
        }
    }

    @Test
    fun profileSetupUiStateComputesValidMetrics() {
        val state = ProfileSetupUiState(
            gender = Gender.MALE,
            focusAreas = setOf(FocusArea.CHEST, FocusArea.CORE),
            age = 26,
            heightCm = 180,
            weightKg = 78f,
            activityLevel = ActivityLevel.MODERATE,
            goal = WorkoutGoal.BUILD_MUSCLE,
            weeklyTargetDays = 5,
        )
        assertEquals(24.1f, state.computedBmi.value, 0.1f)
        assertTrue(state.computedDailyCalories > 2500)
    }
}
