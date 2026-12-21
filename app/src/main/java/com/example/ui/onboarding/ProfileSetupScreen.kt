package com.example.ui.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.ActivityLevel
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.Gender
import com.example.data.local.WorkoutGoal
import java.util.Locale

@Composable
fun ProfileSetupScreen(
    state: ProfileSetupUiState,
    onSelectGender: (Gender) -> Unit,
    onToggleFocusArea: (FocusArea) -> Unit,
    onAgeChange: (Int) -> Unit,
    onHeightChange: (Int) -> Unit,
    onWeightChange: (Float) -> Unit,
    onSelectActivityLevel: (ActivityLevel) -> Unit,
    onSelectGoal: (WorkoutGoal) -> Unit,
    onSelectPushUpLevel: (DifficultyLevel) -> Unit,
    onSelectWeeklyDays: (Int) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkipAll: () -> Unit,
    onFinishPlanReady: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler { onBack() }

    Surface(
        modifier = modifier
            .fillMaxSize()
            .testTag("screen_profile_setup"),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (state.phase == SetupPhase.QUESTIONS) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 560.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("setup_back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back_button),
                        )
                    }
                    LinearProgressIndicator(
                        progress = { (state.stepIndex + 1).toFloat() / state.totalSteps.toFloat() },
                        modifier = Modifier
                            .weight(1f)
                            .height(8.dp)
                            .clip(MaterialTheme.shapes.extraLarge),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    )
                    Text(
                        text = stringResource(R.string.setup_step_counter, state.stepIndex + 1, state.totalSteps),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 560.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                when (state.phase) {
                    SetupPhase.BUILDING_PLAN -> BuildingPlanView(progress = state.buildProgress)
                    SetupPhase.PLAN_READY -> PlanReadyView(
                        state = state,
                        onGoHome = onFinishPlanReady,
                    )
                    SetupPhase.QUESTIONS -> {
                        val (titleRes, subtitleRes) = stepHeaderRes(state.stepIndex)
                        Text(
                            text = stringResource(titleRes),
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(subtitleRes),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(24.dp))

                        AnimatedContent(
                            targetState = state.stepIndex,
                            label = "setup_step_content",
                        ) { index ->
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                when (index) {
                                    0 -> GenderSelectionStep(
                                        selected = state.gender,
                                        onSelect = onSelectGender,
                                    )
                                    1 -> FocusAreaSelectionStep(
                                        selectedAreas = state.focusAreas,
                                        onToggle = onToggleFocusArea,
                                    )
                                    2 -> NumericMetricStep(
                                        displayValue = state.age.toString(),
                                        unitLabel = stringResource(R.string.setup_age_unit),
                                        sliderValue = state.age.toFloat(),
                                        valueRange = 14f..85f,
                                        onValueChange = { onAgeChange(it.toInt()) },
                                        onDecrement = { onAgeChange(state.age - 1) },
                                        onIncrement = { onAgeChange(state.age + 1) },
                                        metricTag = "age",
                                    )
                                    3 -> NumericMetricStep(
                                        displayValue = state.heightCm.toString(),
                                        unitLabel = stringResource(R.string.setup_height_unit),
                                        sliderValue = state.heightCm.toFloat(),
                                        valueRange = 130f..220f,
                                        onValueChange = { onHeightChange(it.toInt()) },
                                        onDecrement = { onHeightChange(state.heightCm - 1) },
                                        onIncrement = { onHeightChange(state.heightCm + 1) },
                                        metricTag = "height",
                                    )
                                    4 -> NumericMetricStep(
                                        displayValue = String.format(Locale.US, "%.1f", state.weightKg),
                                        unitLabel = stringResource(R.string.setup_weight_unit),
                                        sliderValue = state.weightKg,
                                        valueRange = 35f..180f,
                                        onValueChange = { onWeightChange(it) },
                                        onDecrement = { onWeightChange(state.weightKg - 0.5f) },
                                        onIncrement = { onWeightChange(state.weightKg + 0.5f) },
                                        metricTag = "weight",
                                    )
                                    5 -> ActivityLevel.entries.forEach { level ->
                                        SelectableOptionCard(
                                            title = level.labelAr,
                                            subtitle = level.subtitleAr,
                                            selected = state.activityLevel == level,
                                            onClick = { onSelectActivityLevel(level) },
                                            testTag = "activity_${level.name.lowercase()}",
                                        )
                                    }
                                    6 -> WorkoutGoal.entries.forEach { goal ->
                                        SelectableOptionCard(
                                            title = goal.labelAr,
                                            selected = state.goal == goal,
                                            onClick = { onSelectGoal(goal) },
                                            testTag = "goal_${goal.name.lowercase()}",
                                        )
                                    }
                                    7 -> DifficultyLevel.entries.forEach { level ->
                                        val descRes = when (level) {
                                            DifficultyLevel.BEGINNER -> R.string.pushup_beginner_desc
                                            DifficultyLevel.INTERMEDIATE -> R.string.pushup_intermediate_desc
                                            DifficultyLevel.ADVANCED -> R.string.pushup_advanced_desc
                                        }
                                        SelectableOptionCard(
                                            title = level.labelAr,
                                            subtitle = stringResource(descRes),
                                            selected = state.pushUpLevel == level,
                                            onClick = { onSelectPushUpLevel(level) },
                                            testTag = "pushup_${level.name.lowercase()}",
                                        )
                                    }
                                    else -> WeeklyDaysStep(
                                        selectedDays = state.weeklyTargetDays,
                                        onSelect = onSelectWeeklyDays,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (state.phase == SetupPhase.QUESTIONS) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 560.dp)
                        .padding(top = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedButton(
                        onClick = onSkipAll,
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("setup_skip_button"),
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Text(
                            text = stringResource(R.string.action_skip),
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }

                    Button(
                        onClick = onNext,
                        modifier = Modifier
                            .weight(1.6f)
                            .height(52.dp)
                            .testTag("setup_continue_button"),
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Text(
                            text = if (state.stepIndex == state.totalSteps - 1) {
                                stringResource(R.string.setup_build_plan)
                            } else {
                                stringResource(R.string.action_continue)
                            },
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }
                }
            }
        }
    }
}

private fun stepHeaderRes(stepIndex: Int): Pair<Int, Int> = when (stepIndex) {
    0 -> R.string.setup_gender_title to R.string.setup_gender_sub
    1 -> R.string.setup_focus_title to R.string.setup_focus_sub
    2 -> R.string.setup_age_title to R.string.setup_age_sub
    3 -> R.string.setup_height_title to R.string.setup_height_sub
    4 -> R.string.setup_weight_title to R.string.setup_weight_sub
    5 -> R.string.setup_activity_title to R.string.setup_activity_sub
    6 -> R.string.setup_goal_title to R.string.setup_goal_sub
    7 -> R.string.setup_pushup_title to R.string.setup_pushup_sub
    else -> R.string.setup_weekly_title to R.string.setup_weekly_sub
}
