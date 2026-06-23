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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// StatusBadge — DESIGN_DNA §2 (Severity + Status), §3 (Corner radius)
//
// Two visual variants in Iteration 2 (outlined variant removed — unused):
//
//   SUBTLE  — pastel tint fill + coloured text/icon.
//             Used for: severity badges (Critical/Major/Minor) on Home and
//             Notifications Actionables, and the "Resolved" badge on Historical.
//             DESIGN_DNA §2: "CRITICAL: badges are pastel tint + coloured text —
//             NOT solid fill"
//
//   SOLID   — opaque coloured fill + white text/icon.
//             Used for: status badges (Online/Issues/Offline) on the Venue screen.
//             DESIGN_DNA §2 (Status badges): "solid fill IS used here"
//
// Shape: 9dp radius (AppShapes.sm) — NOT a full pill.
//   CHANGED from v1 which used AppShapes.full (50% radius).
//   DESIGN_DNA §3: "Severity / Resolved badges: 9dp"
//
// WCAG 1.4.1: status is never communicated by colour alone — every badge
// pairs a distinct icon shape with the colour and the text label.
// ---------------------------------------------------------------------------

/**
 * Base badge composable. Prefer the typed factory composables below in UI code.
 *
 * @param label      Text label (e.g. "Critical", "Online", "Resolved").
 * @param icon       Required icon glyph — status is never colour-only (WCAG 1.4.1).
 * @param color      Text and icon tint. Ignored when [solidFill] is set (white used instead).
 * @param subtleFill Pastel background fill → SUBTLE variant. Null = no fill.
 * @param solidFill  Opaque background fill → SOLID variant. Null = no solid fill.
 *                   When both are null the badge renders outlined (transparent bg, coloured border).
 */
@Composable
fun StatusBadge(
    label: String,
    icon: ImageVector,
    color: Color,
    modifier: Modifier = Modifier,
    subtleFill: Color? = null,
    solidFill: Color? = null,
) {
    val shape = AppShapes.sm
    val bgColor = solidFill ?: subtleFill ?: Color.Transparent
    val textColor = if (solidFill != null) AppTheme.colors.onPrimary else color
    val hasBorder = subtleFill == null && solidFill == null

    Row(
        modifier = modifier
            .clip(shape)
            .background(bgColor)
            .then(if (hasBorder) Modifier.border(1.dp, color, shape) else Modifier)
            .padding(horizontal = AppSpacing.s2, vertical = AppSpacing.s1),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        AppIcon(
            imageVector = icon,
            contentDescription = null,
            tint = textColor,
            modifier = Modifier.size(16.dp),
        )
        Spacer(modifier = Modifier.width(AppSpacing.s1))
        Text(
            text = label,
            style = AppType.labelMd,
            color = textColor,
        )
    }
}

// ---------------------------------------------------------------------------
// Factory composables — use these in all UI code.
// Severity = SUBTLE (pastel fill + coloured text) per DESIGN_DNA §2.
// Status   = SOLID  (opaque fill + white text)   per DESIGN_DNA §2.
// ---------------------------------------------------------------------------

// --- Severity (Home / Notifications — SUBTLE variant) ---

@Composable
fun SeverityCriticalBadge(modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Critical",
        icon = IconTokens.SeverityCritical,
        color = colors.severityCritical,
        subtleFill = colors.severityCriticalSubtle,
        modifier = modifier,
    )
}

@Composable
fun SeverityMajorBadge(modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Major",
        icon = IconTokens.SeverityMajor,
        color = colors.severityMajor,
        subtleFill = colors.severityMajorSubtle,
        modifier = modifier,
    )
}

@Composable
fun SeverityMinorBadge(modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
    StatusBadge(
        label = "Minor",
        icon = IconTokens.SeverityMinor,
        color = colors.severityMinor,
        subtleFill = colors.severityMinorSubtle,
        modifier = modifier,
    )
}

// --- Venue status (Venue screen — SOLID variant) ---

/** Online status — solid green fill + white text (Venue screen). */
@Composable
fun StatusOnlineBadge(modifier: Modifier = Modifier) {
    StatusBadge(
        label = "Online",
        icon = IconTokens.StatusOnline,
        color = AppTheme.colors.statusOnline,
        solidFill = AppTheme.colors.statusOnline,
        modifier = modifier,
    )
}

/** Issues status — solid amber fill + white text (Venue screen). */
@Composable
fun StatusIssuesBadge(modifier: Modifier = Modifier) {
    StatusBadge(
        label = "Issues",
        icon = IconTokens.StatusIssues,
        color = AppTheme.colors.statusIssues,
        solidFill = AppTheme.colors.statusIssues,
        modifier = modifier,
    )
}

/** Offline status — solid gray fill + white text (Venue screen). */
@Composable
fun StatusOfflineBadge(modifier: Modifier = Modifier) {
    StatusBadge(
        label = "Offline",
        icon = IconTokens.StatusOffline,
        color = AppTheme.colors.statusOffline,
        solidFill = AppTheme.colors.statusOffline,
        modifier = modifier,
    )
}

// --- Ticket resolved (Notifications Historical — SUBTLE variant) ---

/** Resolved ticket badge — subtle green tint + green text + check icon. */
@Composable
fun TicketResolvedBadge(modifier: Modifier = Modifier) {
    val colors = AppTheme.colors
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
            SeverityCriticalBadge()
            SeverityMajorBadge()
            SeverityMinorBadge()
            TicketResolvedBadge()
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun StatusSolidBadgesPreview() {
    AppTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(16.dp),
        ) {
            StatusOnlineBadge()
            StatusIssuesBadge()
            StatusOfflineBadge()
        }
    }
}
