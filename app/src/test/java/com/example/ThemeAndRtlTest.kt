package com.example

import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.unit.LayoutDirection
import androidx.test.core.app.ApplicationProvider
import com.example.ui.components.TabShellDestination
import com.example.ui.theme.AlMuharrikDarkColorScheme
import com.example.ui.theme.AlMuharrikTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ThemeAndRtlTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun appNameMatchesArabicBrand() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals("المحرك", context.getString(R.string.app_name))
    }

    @Test
    fun cairoFontResourceExists() {
        assertNotEquals(0, R.font.cairo)
    }

    @Test
    fun themeEnforcesRtlAndDarkPrimaryColor() {
        var resolvedDirection: LayoutDirection? = null
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                resolvedDirection = LocalLayoutDirection.current
            }
        }
        composeTestRule.runOnIdle {
            assertEquals(LayoutDirection.Rtl, resolvedDirection)
            assertEquals(0xFF2F6BFFL, AlMuharrikDarkColorScheme.primary.value.toLong() ushr 32)
        }
    }

    @Test
    fun tabShellDisplaysArabicTitleAndFreeBadge() {
        composeTestRule.setContent {
            AlMuharrikTheme(darkTheme = true) {
                TabShellDestination(
                    title = "الرئيسية",
                    icon = Icons.Rounded.Home,
                    plansCount = 10,
                    completedWorkoutsCount = 2,
                    testTag = "screen_home",
                )
            }
        }
        composeTestRule.onNodeWithTag("screen_home").assertIsDisplayed()
        composeTestRule.onNodeWithText("الرئيسية").assertIsDisplayed()
        composeTestRule.onNodeWithText("جميع الميزات مجانية ومفتوحة 100%").assertIsDisplayed()
    }
}
