package com.example.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

/**
 * Explicit string routes avoid Navigation Compose 2.8.x's hash-ID resource lookup bug
 * ("No package ID 50 found for resource ID 0x50fcf639") triggered by type-safe @Serializable popUpTo.
 */
object AppRoutes {
    const val SPLASH = "route_splash"
    const val ONBOARDING = "route_onboarding"
    const val PROFILE_SETUP = "route_profile_setup"
    const val HOME = "route_home"
    const val DISCOVER = "route_discover"
    const val DISCOVER_WITH_CATEGORY = "route_discover?category={category}"
    const val REPORT = "route_report"
    const val HISTORY = "route_history"
    const val SETTINGS = "route_settings"
    const val WORKOUT_DETAIL = "route_workout_detail/{planId}"
    const val WORKOUT_PLAYER = "route_workout_player/{planId}"
    const val WORKOUT_PREFERENCES = "route_workout_preferences"
    const val PERSONAL_INFO = "route_personal_info"
    const val PRIVACY_POLICY = "route_privacy_policy"

    fun discover(category: String? = null): String =
        if (category.isNullOrBlank()) DISCOVER else "route_discover?category=$category"

    fun workoutDetail(planId: String): String = "route_workout_detail/$planId"

    fun workoutPlayer(planId: String): String = "route_workout_player/$planId"
}

enum class TopLevelTab(
    val route: String,
    @param:StringRes val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
) {
    HOME(
        route = AppRoutes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_tab_home",
    ),
    DISCOVER(
        route = AppRoutes.DISCOVER,
        labelRes = R.string.nav_discover,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_tab_discover",
    ),
    REPORT(
        route = AppRoutes.REPORT,
        labelRes = R.string.nav_report,
        selectedIcon = Icons.Rounded.BarChart,
        unselectedIcon = Icons.Outlined.BarChart,
        testTag = "nav_tab_report",
    ),
    HISTORY(
        route = AppRoutes.HISTORY,
        labelRes = R.string.nav_history,
        selectedIcon = Icons.Rounded.CalendarMonth,
        unselectedIcon = Icons.Outlined.CalendarMonth,
        testTag = "nav_tab_history",
    ),
    SETTINGS(
        route = AppRoutes.SETTINGS,
        labelRes = R.string.nav_settings,
        selectedIcon = Icons.Rounded.Settings,
        unselectedIcon = Icons.Outlined.Settings,
        testTag = "nav_tab_settings",
    ),
}
