package com.example.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.UserProfilePreferences
import com.example.data.local.entities.WorkoutLogEntity
import com.example.data.local.entities.WorkoutPlanEntity
import com.example.data.repository.ProgressRepository
import com.example.data.repository.UserPreferencesRepository
import com.example.data.repository.WorkoutRepository
import com.example.ui.components.TabShellDestination
import com.example.ui.discover.DiscoverScreen
import com.example.ui.home.HomeScreen
import com.example.ui.home.buildHomeUiState
import com.example.ui.onboarding.OnboardingScreen
import com.example.ui.onboarding.ProfileSetupScreen
import com.example.ui.onboarding.ProfileSetupViewModel
import com.example.ui.onboarding.SplashScreen
import com.example.ui.workout.WorkoutDetailPreviewScreen
import kotlinx.coroutines.launch

@Composable
fun AlMuharrikNavShell(
    plansCount: Int,
    completedWorkoutsCount: Int,
    onboardingCompleted: Boolean = false,
    userProfile: UserProfilePreferences = UserProfilePreferences(),
    allPlans: List<WorkoutPlanEntity> = emptyList(),
    workoutLogs: List<WorkoutLogEntity> = emptyList(),
    workoutRepository: WorkoutRepository? = null,
    userPreferencesRepository: UserPreferencesRepository? = null,
    progressRepository: ProgressRepository? = null,
    startAtHome: Boolean = false,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val activeTab = currentRoute.toTopLevelTab()
    val showTopLevelChrome = activeTab != null
    val scope = rememberCoroutineScope()

    // Shared Discover filter state so Home Focus Area & Search bar can steer Discover seamlessly
    var discoverQuery by rememberSaveable { mutableStateOf("") }
    var discoverDifficulty by rememberSaveable { mutableStateOf<DifficultyLevel?>(null) }
    var discoverCategory by rememberSaveable { mutableStateOf<FocusArea?>(null) }

    val onSelectTab: (TopLevelTab) -> Unit = { tab ->
        navController.navigate(tab.route) {
            popUpTo(AppRoutes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    val openDiscoverFiltered: (FocusArea?) -> Unit = { area ->
        discoverCategory = area
        discoverDifficulty = null
        if (area != null) discoverQuery = ""
        navController.navigate(AppRoutes.DISCOVER) {
            popUpTo(AppRoutes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    val navigateToHomeClearingBackStack: (String) -> Unit = { popUpRoute ->
        navController.navigate(AppRoutes.HOME) {
            popUpTo(popUpRoute) { inclusive = true }
            launchSingleTop = true
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = if (showTopLevelChrome) WindowInsets.safeDrawing else WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (showTopLevelChrome && !useNavigationRail) {
                    AlMuharrikBottomBar(
                        activeTab = activeTab,
                        onSelectTab = onSelectTab,
                    )
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (showTopLevelChrome && useNavigationRail) {
                    AlMuharrikNavigationRail(
                        activeTab = activeTab,
                        onSelectTab = onSelectTab,
                    )
                }

                NavHost(
                    navController = navController,
                    startDestination = if (startAtHome) AppRoutes.HOME else AppRoutes.SPLASH,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                ) {
                    composable(AppRoutes.SPLASH) {
                        SplashScreen(
                            onFinished = {
                                if (onboardingCompleted) {
                                    navigateToHomeClearingBackStack(AppRoutes.SPLASH)
                                } else {
                                    navController.navigate(AppRoutes.ONBOARDING) {
                                        popUpTo(AppRoutes.SPLASH) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                        )
                    }

                    composable(AppRoutes.ONBOARDING) {
                        OnboardingScreen(
                            onSkip = {
                                scope.launch {
                                    userPreferencesRepository?.setOnboardingCompleted(true)
                                    navigateToHomeClearingBackStack(AppRoutes.ONBOARDING)
                                }
                            },
                            onContinueToSetup = {
                                navController.navigate(AppRoutes.PROFILE_SETUP) {
                                    launchSingleTop = true
                                }
                            },
                        )
                    }

                    composable(AppRoutes.PROFILE_SETUP) {
                        if (userPreferencesRepository != null && progressRepository != null) {
                            val setupVm: ProfileSetupViewModel = viewModel(
                                factory = object : ViewModelProvider.Factory {
                                    @Suppress("UNCHECKED_CAST")
                                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                        return ProfileSetupViewModel(
                                            preferencesRepository = userPreferencesRepository,
                                            progressRepository = progressRepository,
                                        ) as T
                                    }
                                },
                            )
                            val setupState by setupVm.uiState.collectAsStateWithLifecycle()

                            ProfileSetupScreen(
                                state = setupState,
                                onSelectGender = setupVm::selectGender,
                                onToggleFocusArea = setupVm::toggleFocusArea,
                                onAgeChange = setupVm::updateAge,
                                onHeightChange = setupVm::updateHeightCm,
                                onWeightChange = setupVm::updateWeightKg,
                                onSelectActivityLevel = setupVm::selectActivityLevel,
                                onSelectGoal = setupVm::selectGoal,
                                onSelectPushUpLevel = setupVm::selectPushUpLevel,
                                onSelectWeeklyDays = setupVm::selectWeeklyTargetDays,
                                onNext = setupVm::nextStep,
                                onBack = {
                                    val handled = setupVm.previousStep()
                                    if (!handled) {
                                        navController.popBackStack()
                                    }
                                },
                                onSkipAll = {
                                    scope.launch {
                                        userPreferencesRepository.setOnboardingCompleted(true)
                                        navigateToHomeClearingBackStack(AppRoutes.ONBOARDING)
                                    }
                                },
                                onFinishPlanReady = {
                                    setupVm.persistAndFinish {
                                        navigateToHomeClearingBackStack(AppRoutes.ONBOARDING)
                                    }
                                },
                            )
                        }
                    }

                    composable(AppRoutes.HOME) {
                        val homeState = buildHomeUiState(
                            profile = userProfile,
                            allPlans = allPlans,
                            logs = workoutLogs,
                        )
                        HomeScreen(
                            state = homeState,
                            onSearchClick = { openDiscoverFiltered(null) },
                            onViewAllClick = { openDiscoverFiltered(null) },
                            onPlanClick = { planId ->
                                navController.navigate(AppRoutes.workoutDetail(planId))
                            },
                            onFocusAreaClick = { area ->
                                openDiscoverFiltered(area)
                            },
                        )
                    }

                    composable(AppRoutes.DISCOVER) {
                        DiscoverScreen(
                            allPlans = allPlans,
                            query = discoverQuery,
                            selectedDifficulty = discoverDifficulty,
                            selectedCategory = discoverCategory,
                            onQueryChange = { discoverQuery = it },
                            onSelectDifficulty = { discoverDifficulty = it },
                            onSelectCategory = { discoverCategory = it },
                            onClearFilters = {
                                discoverQuery = ""
                                discoverDifficulty = null
                                discoverCategory = null
                            },
                            onPlanClick = { planId ->
                                navController.navigate(AppRoutes.workoutDetail(planId))
                            },
                        )
                    }

                    composable(
                        route = AppRoutes.WORKOUT_DETAIL,
                        arguments = listOf(navArgument("planId") { type = NavType.StringType }),
                    ) { backStackEntry ->
                        val planId = backStackEntry.arguments?.getString("planId").orEmpty()
                        val plan = allPlans.find { it.id == planId }
                        val exercisesFlow = workoutRepository?.observeExercisesForPlan(planId)
                        val exercises = if (exercisesFlow != null) {
                            exercisesFlow.collectAsStateWithLifecycle(initialValue = emptyList()).value
                        } else {
                            emptyList()
                        }
                        WorkoutDetailPreviewScreen(
                            plan = plan,
                            exercises = exercises,
                            onBack = { navController.popBackStack() },
                        )
                    }

                    composable(AppRoutes.REPORT) {
                        TabShellDestination(
                            title = stringResource(TopLevelTab.REPORT.labelRes),
                            icon = TopLevelTab.REPORT.selectedIcon,
                            plansCount = plansCount,
                            completedWorkoutsCount = completedWorkoutsCount,
                            testTag = "screen_report",
                        )
                    }
                    composable(AppRoutes.HISTORY) {
                        TabShellDestination(
                            title = stringResource(TopLevelTab.HISTORY.labelRes),
                            icon = TopLevelTab.HISTORY.selectedIcon,
                            plansCount = plansCount,
                            completedWorkoutsCount = completedWorkoutsCount,
                            testTag = "screen_history",
                        )
                    }
                    composable(AppRoutes.SETTINGS) {
                        TabShellDestination(
                            title = stringResource(TopLevelTab.SETTINGS.labelRes),
                            icon = TopLevelTab.SETTINGS.selectedIcon,
                            plansCount = plansCount,
                            completedWorkoutsCount = completedWorkoutsCount,
                            testTag = "screen_settings",
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AlMuharrikBottomBar(
    activeTab: TopLevelTab?,
    onSelectTab: (TopLevelTab) -> Unit,
) {
    NavigationBar(
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.navigationBars)
            .testTag("bottom_navigation_bar"),
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = 0.dp,
    ) {
        TopLevelTab.entries.forEach { tab ->
            val isSelected = tab == activeTab
            val label = stringResource(tab.labelRes)
            NavigationBarItem(
                selected = isSelected,
                onClick = { onSelectTab(tab) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = label,
                    )
                },
                label = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                modifier = Modifier.testTag(tab.testTag),
            )
        }
    }
}

@Composable
private fun AlMuharrikNavigationRail(
    activeTab: TopLevelTab?,
    onSelectTab: (TopLevelTab) -> Unit,
) {
    NavigationRail(
        modifier = Modifier
            .fillMaxHeight()
            .testTag("navigation_rail"),
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
    ) {
        TopLevelTab.entries.forEach { tab ->
            val isSelected = tab == activeTab
            val label = stringResource(tab.labelRes)
            NavigationRailItem(
                selected = isSelected,
                onClick = { onSelectTab(tab) },
                icon = {
                    Icon(
                        imageVector = if (isSelected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = label,
                    )
                },
                label = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                modifier = Modifier.testTag(tab.testTag),
            )
        }
    }
}

private fun String?.toTopLevelTab(): TopLevelTab? {
    if (this == null) return null
    return when {
        this == AppRoutes.HOME -> TopLevelTab.HOME
        this.startsWith(AppRoutes.DISCOVER) -> TopLevelTab.DISCOVER
        this == AppRoutes.REPORT -> TopLevelTab.REPORT
        this == AppRoutes.HISTORY -> TopLevelTab.HISTORY
        this == AppRoutes.SETTINGS -> TopLevelTab.SETTINGS
        else -> null
    }
}
