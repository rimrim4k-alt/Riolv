package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.DirectionsRun
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.SportsGymnastics
import androidx.compose.material.icons.rounded.SportsMartialArts
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.DifficultyLevel
import com.example.data.local.FocusArea
import com.example.data.local.entities.WorkoutPlanEntity
import com.example.ui.theme.DangerCoral
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricBlueDark
import com.example.ui.theme.InfoCyan
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.WarningAmber

fun accentColorForKey(accentKey: String): Color = when (accentKey) {
    "cyan" -> InfoCyan
    "amber" -> WarningAmber
    "coral" -> DangerCoral
    "green" -> SuccessGreen
    "purple" -> Color(0xFF8B5CF6)
    else -> ElectricBlue
}

fun accentBrushForKey(accentKey: String): Brush {
    val accent = accentColorForKey(accentKey)
    val darkTail = when (accentKey) {
        "cyan" -> Color(0xFF0C4A6E)
        "amber" -> Color(0xFF78350F)
        "coral" -> Color(0xFF7F1D1D)
        "green" -> Color(0xFF14532D)
        "purple" -> Color(0xFF4C1D95)
        else -> ElectricBlueDark
    }
    return Brush.linearGradient(
        colors = listOf(accent.copy(alpha = 0.85f), darkTail),
    )
}

fun iconForFocusArea(area: FocusArea): ImageVector = when (area) {
    FocusArea.FULL_BODY -> Icons.Rounded.DirectionsRun
    FocusArea.SHOULDERS -> Icons.Rounded.AccessibilityNew
    FocusArea.CHEST -> Icons.Rounded.FitnessCenter
    FocusArea.ARMS -> Icons.Rounded.SportsMartialArts
    FocusArea.BACK -> Icons.Rounded.SportsGymnastics
    FocusArea.CORE -> Icons.Rounded.LocalFireDepartment
    FocusArea.LEGS -> Icons.Rounded.DirectionsRun
    FocusArea.YOGA -> Icons.Rounded.SelfImprovement
}

fun parseFocusArea(raw: String): FocusArea =
    runCatching { FocusArea.valueOf(raw) }.getOrDefault(FocusArea.FULL_BODY)

fun parseDifficulty(raw: String): DifficultyLevel =
    runCatching { DifficultyLevel.valueOf(raw) }.getOrDefault(DifficultyLevel.BEGINNER)

@Composable
fun DifficultyBadge(
    difficulty: DifficultyLevel,
    modifier: Modifier = Modifier,
) {
    val (bg, fg) = when (difficulty) {
        DifficultyLevel.BEGINNER -> SuccessGreen.copy(alpha = 0.18f) to SuccessGreen
        DifficultyLevel.INTERMEDIATE -> WarningAmber.copy(alpha = 0.18f) to WarningAmber
        DifficultyLevel.ADVANCED -> DangerCoral.copy(alpha = 0.18f) to DangerCoral
    }
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = bg,
    ) {
        Text(
            text = difficulty.labelAr,
            style = MaterialTheme.typography.labelSmall,
            color = fg,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
        )
    }
}

@Composable
fun FeaturedWorkoutCard(
    plan: WorkoutPlanEntity,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val area = parseFocusArea(plan.category)
    val difficulty = parseDifficulty(plan.difficulty)

    Surface(
        onClick = onClick,
        modifier = modifier
            .width(268.dp)
            .height(172.dp)
            .testTag("plan_card_${plan.id}"),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(accentBrushForKey(plan.accentKey)),
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    color = Color.White.copy(alpha = 0.10f),
                    radius = size.height * 0.62f,
                    center = Offset(size.width * 0.14f, size.height * 0.25f),
                )
                drawCircle(
                    color = Color.White.copy(alpha = 0.08f),
                    radius = size.height * 0.38f,
                    center = Offset(size.width * 0.85f, size.height * 0.90f),
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(18.dp),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.Black.copy(alpha = 0.26f),
                    ) {
                        Text(
                            text = "${area.labelAr} • ${difficulty.labelAr}",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.22f)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = iconForFocusArea(area),
                            contentDescription = area.labelAr,
                            tint = Color.White,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = plan.titleAr,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        StatChipLight(
                            icon = Icons.Rounded.Schedule,
                            label = stringResource(R.string.plan_minutes, plan.durationMinutes),
                        )
                        StatChipLight(
                            icon = Icons.Rounded.LocalFireDepartment,
                            label = stringResource(R.string.plan_calories, plan.estimatedCalories),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CompactWorkoutRowCard(
    plan: WorkoutPlanEntity,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val area = parseFocusArea(plan.category)
    val difficulty = parseDifficulty(plan.difficulty)

    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .testTag("plan_row_${plan.id}"),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentBrushForKey(plan.accentKey)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = iconForFocusArea(area),
                    contentDescription = area.labelAr,
                    tint = Color.White,
                    modifier = Modifier.size(30.dp),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        text = plan.titleAr,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f),
                    )
                    DifficultyBadge(difficulty = difficulty)
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = stringResource(R.string.plan_minutes, plan.durationMinutes),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = stringResource(R.string.plan_calories, plan.estimatedCalories),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = stringResource(R.string.plan_exercises_count, plan.exerciseCount),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }
    }
}

@Composable
private fun StatChipLight(
    icon: ImageVector,
    label: String,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White.copy(alpha = 0.92f),
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.White,
        )
    }
}
