package com.truminds.networkmanagement.components.molecules

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// StatusBadge — §5.6, §4 (Component Analysis · Molecules)
//
// Communicates severity/connectivity/resolution via an icon + color + text
// triple. Status is NEVER color alone — this satisfies WCAG 1.4.1.
//
// Two visual variants (§5.6):
//   Outlined      — transparent fill, colored border + text. Used on Venue screen.
//   Subtle-filled — tinted background fill, no border, colored text.
//                   Used on Home/Notifications severity badges and the
//                   Historical "Resolved" badge.
//
// Pass [subtleFill] = null for the outlined variant.
// Pass [subtleFill] = a color for the subtle-filled variant.
//
// Pitfall (§5.6): Critical and Major currently share visually similar glyph
// treatments in the source file (report/warning), distinguished mainly by
// color. The spec explicitly recommends more visually distinct icon shapes per
// severity for full WCAG 1.4.1 robustness. Resolve the exact glyph-per-severity
// mapping with design before finalizing — see IconTokens for the TODO.
//
// Pre-built factory functions (StatusBadge.Critical, .Major, etc.) are provided
// below so screen/card code stays readable without repeating color lookups.
// ---------------------------------------------------------------------------

/**
 * @param label      Text shown next to the icon (e.g. "Critical", "Online", "Resolved").
 * @param icon       Icon glyph from [IconTokens]. Always required — status is never color-only.
 * @param color      Text and icon tint color.
 * @param subtleFill Background fill color. Null = outlined variant; non-null = subtle-filled variant.
 */
@Composable
fun StatusBadge(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    subtleFill: Color? = null,
) {
    val shape = AppShapes.full

    Row(
        modifier = modifier
            .clip(shape)
            .background(subtleFill ?: Color.Transparent)
            .then(
                if (subtleFill == null) Modifier.border(1.dp, color, shape)
                else Modifier
            )
            .padding(horizontal = AppSpacing.s2, vertical = AppSpacing.s1),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        AppIcon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(AppSpacing.s1))
        Text(
            text = label,
            style = AppType.labelMd,
            color = color,
        )
    }
}

// ---------------------------------------------------------------------------
// Factory composables — one per semantic status in this flow.
// Screens and cards call these instead of passing raw color/icon every time.
//
// Outlined variant  → used on Venue screen status badges
// SubtleFilled variant → used on Home/Notifications severity badges + Historical Resolved
// ---------------------------------------------------------------------------

@Composable
fun SeverityCriticalBadge(modifier: Modifier = Modifier, outlined: Boolean = false) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Critical",
        icon = IconTokens.SeverityCritical,
        color = colors.severityCritical,
        subtleFill = if (outlined) null else colors.severityCriticalSubtle,
        modifier = modifier,
    )
}

@Composable
fun SeverityMajorBadge(modifier: Modifier = Modifier, outlined: Boolean = false) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Major",
        icon = IconTokens.SeverityMajor,
        color = colors.severityMajor,
        subtleFill = if (outlined) null else colors.severityMajorSubtle,
        modifier = modifier,
    )
}

@Composable
fun SeverityMinorBadge(modifier: Modifier = Modifier, outlined: Boolean = false) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Minor",
        icon = IconTokens.SeverityMinor,
        color = colors.severityMinor,
        subtleFill = if (outlined) null else colors.severityMinorSubtle,
        modifier = modifier,
    )
}

@Composable
fun StatusOnlineBadge(modifier: Modifier = Modifier, outlined: Boolean = true) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Online",
        icon = IconTokens.StatusOnline,
        color = colors.statusOnline,
        subtleFill = if (outlined) null else colors.statusOnlineSubtle,
        modifier = modifier,
    )
}

@Composable
fun StatusIssuesBadge(modifier: Modifier = Modifier, outlined: Boolean = true) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Issues",
        icon = IconTokens.StatusIssues,
        color = colors.statusIssues,
        subtleFill = if (outlined) null else colors.statusIssuesSubtle,
        modifier = modifier,
    )
}

@Composable
fun StatusOfflineBadge(modifier: Modifier = Modifier, outlined: Boolean = true) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Offline",
        icon = IconTokens.StatusOffline,
        color = colors.statusOffline,
        subtleFill = if (outlined) null else colors.statusOfflineSubtle,
        modifier = modifier,
    )
}

@Composable
fun TicketResolvedBadge(modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
    // Historical tab — always subtle-filled, never outlined (§3.4 item 5)
    StatusBadge(
        label = "Resolved",
        icon = IconTokens.TicketResolved,
        color = colors.ticketResolved,
        subtleFill = colors.statusOnlineSubtle,
        modifier = modifier,
    )
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun SeverityBadgesPreview() {
    AppTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(16.dp),
        ) {
            // Subtle-filled variants (Home / Notifications)
            SeverityCriticalBadge()
            SeverityMajorBadge()
            SeverityMinorBadge()
            TicketResolvedBadge()
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun StatusBadgesOutlinedPreview() {
    AppTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(16.dp),
        ) {
            // Outlined variants (Venue screen)
            StatusOnlineBadge(outlined = true)
            StatusIssuesBadge(outlined = true)
            StatusOfflineBadge(outlined = true)
        }
    }
}
