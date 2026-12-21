package com.example

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import com.example.navigation.AlMuharrikNavShell
import com.example.ui.theme.AlMuharrikTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class NavigationShellTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun compactViewportShowsBottomBarAndNavigatesAllFiveTabs() {
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                Box(modifier = Modifier.size(width = 412.dp, height = 892.dp)) {
                    AlMuharrikNavShell(
                        plansCount = 10,
                        completedWorkoutsCount = 3,
                        startAtHome = true,
                    )
                }
            }
        }

        composeTestRule.onNodeWithTag("bottom_navigation_bar").assertIsDisplayed()
        composeTestRule.onNodeWithTag("screen_home").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_discover").performClick()
        composeTestRule.onNodeWithTag("screen_discover").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_report").performClick()
        composeTestRule.onNodeWithTag("screen_report").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_history").performClick()
        composeTestRule.onNodeWithTag("screen_history").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_settings").performClick()
        composeTestRule.onNodeWithTag("screen_settings").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_home").performClick()
        composeTestRule.onNodeWithTag("screen_home").assertIsDisplayed()
    }

    @Test
    @Config(qualifiers = "w840dp-h600dp-mdpi")
    fun expandedViewportSwitchesToNavigationRail() {
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                Box(modifier = Modifier.size(width = 840.dp, height = 600.dp)) {
                    AlMuharrikNavShell(
                        plansCount = 10,
                        completedWorkoutsCount = 0,
                        startAtHome = true,
                    )
                }
            }
        }

        composeTestRule.onNodeWithTag("navigation_rail").assertIsDisplayed()
        composeTestRule.onNodeWithTag("bottom_navigation_bar").assertDoesNotExist()
        composeTestRule.onNodeWithTag("nav_tab_report").performClick()
        composeTestRule.onNodeWithTag("screen_report").assertIsDisplayed()
    }
}
