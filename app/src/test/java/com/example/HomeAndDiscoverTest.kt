package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.data.local.AlMuharrikSeedData
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.UserProfilePreferences
import com.example.ui.discover.DiscoverScreen
import com.example.ui.discover.filterWorkoutPlans
import com.example.ui.home.HomeScreen
import com.example.ui.home.buildHomeUiState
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
class HomeAndDiscoverTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun homePrioritizesPlansMatchingUserFocusAreas() {
        val state = buildHomeUiState(
            profile = UserProfilePreferences(focusAreas = setOf(FocusArea.YOGA)),
            allPlans = AlMuharrikSeedData.plans,
            logs = emptyList(),
        )
        assertEquals(FocusArea.YOGA.name, state.featuredPlans.first().category)
        assertEquals(FocusArea.entries.size, state.focusSummaries.size)
        assertTrue(state.dailyPicks.isNotEmpty())
    }

    @Test
    fun discoverFiltersByQueryDifficultyAndCategory() {
        val all = AlMuharrikSeedData.plans
        val yoga = filterWorkoutPlans(all, "يوغا", null, null)
        assertTrue(yoga.isNotEmpty())

        val beginners = filterWorkoutPlans(all, "", DifficultyLevel.BEGINNER, null)
        assertTrue(beginners.all { it.difficulty == DifficultyLevel.BEGINNER.name })

        val empty = filterWorkoutPlans(all, "غير_موجود_إطلاقًا", null, FocusArea.CHEST)
        assertTrue(empty.isEmpty())
    }

    @Test
    fun homeScreenRendersArabicSectionsAndHandlesPlanClick() {
        var clickedPlanId: String? = null
        val state = buildHomeUiState(
            profile = UserProfilePreferences(),
            allPlans = AlMuharrikSeedData.plans,
            logs = emptyList(),
        )
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                HomeScreen(
                    state = state,
                    onSearchClick = {},
                    onViewAllClick = {},
                    onPlanClick = { clickedPlanId = it },
                    onFocusAreaClick = {},
                )
            }
        }
        composeTestRule.onNodeWithText("خطة مخصصة لك").assertIsDisplayed()
        composeTestRule.onNodeWithTag("home_search_bar").assertIsDisplayed()
        val firstPlanId = state.featuredPlans.first().id
        composeTestRule.onNodeWithTag("plan_card_$firstPlanId").performClick()
        composeTestRule.runOnIdle { assertEquals(firstPlanId, clickedPlanId) }
    }

    @Test
    fun discoverScreenShowsEmptyStateWhenNoMatchesAndClearsFilters() {
        var cleared = false
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                DiscoverScreen(
                    allPlans = AlMuharrikSeedData.plans,
                    query = "كلمة_غير_موجودة",
                    selectedDifficulty = null,
                    selectedCategory = null,
                    onQueryChange = {},
                    onSelectDifficulty = {},
                    onSelectCategory = {},
                    onClearFilters = { cleared = true },
                    onPlanClick = {},
                )
            }
        }
        composeTestRule.onNodeWithTag("discover_empty_state").assertIsDisplayed()
        composeTestRule.onNodeWithTag("discover_clear_filters_button").performClick()
        composeTestRule.runOnIdle { assertTrue(cleared) }
    }
}
