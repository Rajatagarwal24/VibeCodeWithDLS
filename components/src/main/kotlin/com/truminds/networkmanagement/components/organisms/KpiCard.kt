package com.truminds.networkmanagement.components.organisms

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.components.model.TrendData
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppElevation
import com.truminds.networkmanagement.designsystem.theme.AppLayout
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// KpiCard — §5.1, §3.1 item 3, §4 (Organisms), DESIGN_DNA §4.6
//
// Fixed-size 151×124dp glanceable metric card in the horizontal KPI row.
// Card height stays constant whether or not the optional trend row is present —
// use Modifier.size(), not wrapContentSize.
//
// Placed in a LazyRow with contentPadding and Arrangement.spacedBy(16.dp).
// The four cards deliberately overflow the 412dp frame — partial trailing-card
// visibility is the scroll cue. Do NOT add pagination dots. (§4.1, §3.1 item 3)
//
// Iteration 2 changes (DESIGN_DNA §4.6):
//   • Shape: AppShapes.md (12dp) → AppShapes.xl (24dp)
//   • Padding: 12dp (s3) → 16dp (s4)
//   • Value style: titleLg SemiBold → kpiValue Bold 24sp (tabular figures)
//   • Label colour: textMuted → kpiLabelText (#666666)
//   • Value colour: textHeading → kpiValueText (#111111)
//   • Trend colour: conditional green/red → always trendDelta (#EF4444 red)
//   • Trend text style: labelMd → kpiDelta (12sp Bold)
//   • New public KpiIconBadge composable: 28×28dp tinted circle + 16dp icon
// ---------------------------------------------------------------------------

/**
 * Tinted circular icon badge for KPI cards (DESIGN_DNA §4.6).
 *
 * 28×28dp circle with 16dp glyph inside.
 *
 * @param icon            Icon glyph from [IconTokens].
 * @param backgroundColor Pastel or solid fill (e.g. `#FFEBEE` for Active Alarms).
 * @param iconTint        Icon tint colour. For pastel backgrounds pass the matching semantic
 *                        colour (e.g. `severityCritical`). Defaults to `onPrimary` (white)
 *                        for solid-colour backgrounds.
 */
@Composable
fun KpiIconBadge(
    icon: ImageVector,
    backgroundColor: Color,
    iconTint: Color = AppTheme.colors.onPrimary,
    modifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(AppLayout.kpiIconBadgeSize)
            .clip(CircleShape)
            .background(backgroundColor),
    ) {
        AppIcon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(AppLayout.kpiIconGlyphSize),
        )
    }
}

/**
 * @param label     Metric label (e.g. "Active Alarms", "Online Infra").
 * @param value     Numeric display string (e.g. "2/18", "124/128"). Tabular figures applied.
 * @param badgeIcon Composable for the top-right icon badge — use [KpiIconBadge].
 * @param trend     Optional trend row (up/down arrow + percentage). Null = row is omitted.
 *                  Card height stays the same either way.
 */
@Composable
fun KpiCard(
    label: String,
    value: String,
    badgeIcon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    trend: TrendData? = null,
) {
    val colors = AppTheme.colors

    Card(
        modifier = modifier
            .size(width = AppLayout.kpiCardWidth, height = AppLayout.kpiCardHeight)
            .border(1.dp, colors.borderDivider, AppShapes.xl),
        shape = AppShapes.xl,
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = AppElevation.level1),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.s4),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.s3),
        ) {
            // Header row: label left, icon badge right
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = label,
                    style = AppType.bodyMd,
                    color = colors.kpiLabelText,
                    modifier = Modifier.weight(1f),
                )
                badgeIcon()
            }

            // Value — Bold + tabular figures (DESIGN_DNA §4.6)
            Text(
                text = value,
                style = AppType.kpiValue.copy(fontFeatureSettings = AppType.tnumFeature),
                color = colors.kpiValueText,
            )

            // Trend row — optional; card height stays constant either way
            if (trend != null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val trendIcon = if (trend.isPositive) IconTokens.ExpandLess else IconTokens.ExpandMore
                    AppIcon(
                        imageVector = trendIcon,
                        contentDescription = null,
                        tint = colors.trendDelta,
                        modifier = Modifier.size(12.dp),
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = trend.percentage,
                        style = AppType.kpiDelta,
                        color = colors.trendDelta,
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun KpiCardWithTrendPreview() {
    AppTheme {
        KpiCard(
            label = "Active Alarms",
            value = "2/18",
            badgeIcon = {
                KpiIconBadge(
                    icon = IconTokens.KpiActiveAlarms,
                    backgroundColor = AppTheme.colors.severityCriticalSubtle,
                    iconTint = AppTheme.colors.severityCritical,
                )
            },
            trend = TrendData(percentage = "↑7.2%", isPositive = false),
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun KpiCardNoTrendPreview() {
    AppTheme {
        KpiCard(
            label = "Wireless Client",
            value = "1243",
            badgeIcon = {
                KpiIconBadge(
                    icon = IconTokens.KpiWirelessClient,
                    backgroundColor = AppTheme.colors.primary,
                )
            },
            modifier = Modifier.padding(16.dp),
        )
    }
}
