package com.truminds.networkmanagement.components.organisms

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
// KpiCard — §5.1, §3.1 item 3, §4 (Organisms)
//
// Fixed-size 151×124dp glanceable metric card in the horizontal KPI row.
// Card height stays constant whether or not the optional trend row is present —
// use Modifier.size(), not wrapContentSize.
//
// Placed in a LazyRow with contentPadding and Arrangement.spacedBy(16.dp).
// The four cards deliberately overflow the 412dp frame — partial trailing-card
// visibility is the scroll cue. Do NOT add pagination dots. (§4.1, §3.1 item 3)
//
// Typography note: KPI values use --font-title-lg (SemiBold) with tabular
// figures. Do NOT use Bold — resolved conflict §2.1.
// ---------------------------------------------------------------------------

/**
 * @param label       Metric label (e.g. "Active Alarms", "Online Infra").
 * @param value       Numeric display string (e.g. "2/18", "124/128"). Tabular figures applied.
 * @param badgeIcon   Composable for the top-right icon badge (16dp glyph in a 28dp tinted circle).
 * @param trend       Optional trend row (up/down arrow + percentage). Null = row is omitted.
 *                    Card height stays the same either way.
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
            .border(1.dp, colors.borderDivider, AppShapes.md),
        shape = AppShapes.md,
        colors = CardDefaults.cardColors(containerColor = colors.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = AppElevation.level1),
    ) {
        Column(
            modifier = Modifier.padding(AppSpacing.s3),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.s3),
        ) {
            // Header row: label left, icon badge right
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = label,
                    style = AppType.bodyMd,
                    color = colors.textMuted,
                    modifier = Modifier.weight(1f),
                )
                badgeIcon()
            }

            // Value — SemiBold + tabular figures (§2.1)
            Text(
                text = value,
                style = AppType.titleLg.copy(fontFeatureSettings = AppType.tnumFeature),
                color = colors.textHeading,
            )

            // Trend row — optional; omit entirely when null but keep card height constant
            if (trend != null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    val trendColor = if (trend.isPositive) colors.statusOnline else colors.severityCritical
                    val trendIcon = if (trend.isPositive) IconTokens.ExpandLess else IconTokens.ExpandMore

                    AppIcon(
                        imageVector = trendIcon,
                        contentDescription = null,
                        tint = trendColor,
                        modifier = Modifier.size(12.dp),
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = trend.percentage,
                        style = AppType.labelMd,
                        color = trendColor,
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
                AppIcon(
                    imageVector = IconTokens.SeverityCritical,
                    contentDescription = null,
                    tint = AppTheme.colors.severityCritical,
                    modifier = Modifier.size(16.dp),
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
                AppIcon(
                    imageVector = IconTokens.Network,
                    contentDescription = null,
                    tint = AppTheme.colors.primary,
                    modifier = Modifier.size(16.dp),
                )
            },
            modifier = Modifier.padding(16.dp),
        )
    }
}
