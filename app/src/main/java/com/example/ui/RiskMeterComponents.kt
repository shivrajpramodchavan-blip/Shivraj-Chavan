package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Dangerous
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.i18n.AppStrings
import com.example.i18n.StringsProvider
import com.example.model.AppLanguage
import com.example.model.RiskLevel
import com.example.model.ScanResult
import com.example.ui.theme.LocalRiskColors
import com.example.ui.theme.SafeCheckMonoFont
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun riskColorFor(level: RiskLevel): Color {
    val rc = LocalRiskColors.current
    return when (level) {
        RiskLevel.SAFE -> rc.safe
        RiskLevel.CAUTION -> rc.caution
        RiskLevel.HIGH_RISK -> rc.highRisk
    }
}

@Composable
fun riskContainerFor(level: RiskLevel): Color {
    val rc = LocalRiskColors.current
    return when (level) {
        RiskLevel.SAFE -> rc.safeContainer
        RiskLevel.CAUTION -> rc.cautionContainer
        RiskLevel.HIGH_RISK -> rc.highRiskContainer
    }
}

@Composable
fun onRiskContainerFor(level: RiskLevel): Color {
    val rc = LocalRiskColors.current
    return when (level) {
        RiskLevel.SAFE -> rc.onSafeContainer
        RiskLevel.CAUTION -> rc.onCautionContainer
        RiskLevel.HIGH_RISK -> rc.onHighRiskContainer
    }
}

@Composable
fun RiskScoreGauge(
    score: Int,
    riskLevel: RiskLevel,
    strings: AppStrings,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val activeColor = riskColorFor(riskLevel)
    val containerColor = riskContainerFor(riskLevel)
    val onContainerColor = onRiskContainerFor(riskLevel)
    val trackColor = MaterialTheme.colorScheme.surfaceVariant

    val animatedSweep by animateFloatAsState(
        targetValue = (score.coerceIn(0, 100) / 100f) * 220f,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "gauge_sweep"
    )
    val animatedScore by animateIntAsState(
        targetValue = score.coerceIn(0, 100),
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "gauge_score"
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(width = 210.dp, height = 148.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.matchParentSize()) {
                val strokeWidth = 18.dp.toPx()
                val diameter = size.width - strokeWidth * 1.4f
                val topLeft = Offset(
                    x = (size.width - diameter) / 2f,
                    y = strokeWidth * 0.8f
                )
                val arcSize = Size(diameter, diameter)

                // Background Track (220 deg starting at 160 deg)
                drawArc(
                    color = trackColor,
                    startAngle = 160f,
                    sweepAngle = 220f,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )

                // Active Progress Arc
                drawArc(
                    color = activeColor,
                    startAngle = 160f,
                    sweepAngle = animatedSweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                )

                // Glowing Tip Dot
                val angleRad = (160f + animatedSweep) * (PI / 180.0)
                val radius = diameter / 2f
                val centerX = topLeft.x + radius
                val centerY = topLeft.y + radius
                val tipX = centerX + (radius * cos(angleRad)).toFloat()
                val tipY = centerY + (radius * sin(angleRad)).toFloat()

                drawCircle(
                    color = Color.White,
                    radius = strokeWidth * 0.32f,
                    center = Offset(tipX, tipY)
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 24.dp)
            ) {
                Text(
                    text = "${animatedScore}%",
                    style = MaterialTheme.typography.displaySmall.copy(
                        fontFamily = SafeCheckMonoFont,
                        fontWeight = FontWeight.Bold
                    ),
                    color = activeColor,
                    modifier = Modifier.testTag("risk_score_value")
                )
                Text(
                    text = strings.riskScoreLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = containerColor,
            border = BorderStroke(1.dp, activeColor.copy(alpha = 0.4f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = when (riskLevel) {
                        RiskLevel.SAFE -> Icons.Rounded.CheckCircle
                        RiskLevel.CAUTION -> Icons.Rounded.Warning
                        RiskLevel.HIGH_RISK -> Icons.Rounded.Dangerous
                    },
                    contentDescription = null,
                    tint = onContainerColor,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = StringsProvider.riskStatusLabel(riskLevel, language),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = onContainerColor,
                    modifier = Modifier.testTag("risk_status_badge")
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScanResultBreakdownCard(
    result: ScanResult,
    strings: AppStrings,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val activeColor = riskColorFor(result.riskLevel)
    val reasoning = StringsProvider.buildReasoning(
        riskLevel = result.riskLevel,
        flags = result.triggeredFlags,
        isTrustedOfficial = result.isTrustedOfficial,
        language = language
    )
    val advice = StringsProvider.buildSafetyAdvice(
        riskLevel = result.riskLevel,
        flags = result.triggeredFlags,
        language = language
    )

    AnimatedVisibility(
        visible = true,
        enter = fadeIn() + slideInVertically { it / 6 }
    ) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .testTag("scan_result_card"),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.5.dp, activeColor.copy(alpha = 0.35f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                RiskScoreGauge(
                    score = result.riskScore,
                    riskLevel = result.riskLevel,
                    strings = strings,
                    language = language,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // Why Flagged? Judge Breakdown
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Gavel,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = strings.whyFlaggedTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = reasoning,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Triggered Red Flag Tag Pills
                Text(
                    text = strings.triggeredFlagsTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (result.triggeredFlags.isEmpty()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = riskContainerFor(RiskLevel.SAFE)
                        ) {
                            Text(
                                text = strings.noRedFlagsPill,
                                style = MaterialTheme.typography.labelMedium,
                                color = onRiskContainerFor(RiskLevel.SAFE),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    } else {
                        result.triggeredFlags.forEach { flag ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = riskContainerFor(result.riskLevel),
                                border = BorderStroke(1.dp, activeColor.copy(alpha = 0.35f))
                            ) {
                                Text(
                                    text = "• ${StringsProvider.redFlagLabel(flag, language)}",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = onRiskContainerFor(result.riskLevel),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                // Safety Advice Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HealthAndSafety,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = strings.safetyAdviceTitle,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = advice,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ScanResultDialog(
    result: ScanResult,
    strings: AppStrings,
    language: AppLanguage,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.93f)
                .padding(vertical = 24.dp),
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.background,
            tonalElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = StringsProvider.scanTypeLabel(result.scanType, language),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = strings.closeBtn
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = result.inputPreview,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }

                ScanResultBreakdownCard(
                    result = result,
                    strings = strings,
                    language = language
                )
            }
        }
    }
}
