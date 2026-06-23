package com.truminds.networkmanagement.components.organisms

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.components.atoms.UnreadDot
import com.truminds.networkmanagement.components.model.MetadataItem
import com.truminds.networkmanagement.components.molecules.SeverityCriticalBadge
import com.truminds.networkmanagement.components.molecules.TicketResolvedBadge
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppElevation
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// AlarmEntryCard — §5.4, §5.8, §4 (Organisms), DESIGN_DNA §4.4/§4.5
//
// ONE parameterized composable for both structural card layouts in this flow.
// Do NOT split into HomeAlarmCard / NotificationCard / HistoricalCard — they
// share 85% structure and would drift if maintained separately.
//
// Layout variants (AlarmCardVariant):
//
//   HOME          — DLS PL §P-07:
//     Row 1: badge + venue (inline, between badge and timestamp) + timestamp
//     Row 2: headline
//     Row 3: description
//     Background: colors.background (#F5F7FA — sits on the page bg, no white lift)
//
//   NOTIFICATIONS — DLS PL §P-06 (default, covers Actionables + Historical):
//     Row 1: badge + timestamp
//     Row 2: headline (with optional ID prefix)
//     Row 3: description
//     Row 4: metadata footer (org + venue icons)
//     Background: colors.surface (#FFFFFF)
//
// Unread dot: 8dp red circle at bottom-left overlay. Wrap call site in
//   `if (showUnreadDot)` or pass false — composable is always visible when rendered.
//
// Iteration 2 changes:
//   • AlarmCardVariant enum parameter (HOME vs NOTIFICATIONS)
//   • HOME: venue shown inline in header row (not in footer)
//   • Per-variant card background (background vs surface)
//   • Timestamp style: labelLg → AppType.timestamp (14sp SemiBold)
// ---------------------------------------------------------------------------

/** Controls the structural layout and background of [AlarmEntryCard]. */
enum class AlarmCardVariant {
    /** Home screen — venue in header row, background fill. */
    HOME,
    /** Notifications (Actionables + Historical) — org+venue in footer row, surface fill. */
    NOTIFICATIONS,
}

/**
 * @param badge         StatusBadge composable — severity OR resolved, decided by caller.
 * @param timestamp     Display string, e.g. "12 mins ago", "1 day ago".
 * @param headline      Alarm headline text (without ID — [idPrefix] rendered separately).
 * @param description   Supporting detail. Clamped to 2 lines.
 * @param metadata      HOME: 1 item (venue shown in header row).
 *                      NOTIFICATIONS: 1–2 items (shown in footer row).
 * @param onClick       Full-card tap handler.
 * @param variant       Layout and background variant — see [AlarmCardVariant].
 * @param idPrefix      Alarm ID shown before the headline. Null on Home, e.g. "1383" on Notifications.
 * @param showUnreadDot True for the newest/unread card. Renders 8dp red dot at lower-left.
 */
@Composable
fun AlarmEntryCard(
    badge: @Composable () -> Unit,
    timestamp: String,
    headline: String,
    description: String,
    metadata: List<MetadataItem>,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: AlarmCardVariant = AlarmCardVariant.NOTIFICATIONS,
    idPrefix: String? = null,
    showUnreadDot: Boolean = false,
) {
    val colors = AppTheme.colors
    val cardBg = if (variant == AlarmCardVariant.HOME) colors.background else colors.surface

    Box(modifier = modifier) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, colors.borderDivider, AppShapes.md)
                .clickable(role = Role.Button, onClick = onClick),
            shape = AppShapes.md,
            colors = CardDefaults.cardColors(containerColor = cardBg),
            elevation = CardDefaults.cardElevation(defaultElevation = AppElevation.level1),
        ) {
            Column(
                modifier = Modifier.padding(AppSpacing.s3),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.s2),
            ) {
                // Row 1: badge + [venue for HOME] + timestamp
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    badge()

                    if (variant == AlarmCardVariant.HOME) {
                        // Venue shown inline between badge and timestamp (DLS PL §P-07)
                        metadata.firstOrNull()?.let { venueItem ->
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(horizontal = AppSpacing.s2),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                AppIcon(
                                    imageVector = venueItem.icon,
                                    contentDescription = null,
                                    tint = colors.textMuted,
                                    modifier = Modifier.size(14.dp),
                                )
                                Spacer(modifier = Modifier.width(AppSpacing.s1))
                                Text(
                                    text = venueItem.label,
                                    style = AppType.bodyMd,
                                    color = colors.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        } ?: Spacer(modifier = Modifier.weight(1f))
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }

                    Text(
                        text = timestamp,
                        style = AppType.timestamp,
                        color = colors.textMuted,
                    )
                }

                // Row 2: headline — with optional ID prefix (Notifications only)
                val headlineText = if (idPrefix != null) "$idPrefix: $headline" else headline
                Text(
                    text = headlineText,
                    style = AppType.titleMd,
                    color = colors.textHeading,
                )

                // Row 3: description — clamped to 2 lines
                Text(
                    text = description,
                    style = AppType.bodyMd,
                    color = colors.textSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                // Row 4: metadata footer — NOTIFICATIONS variant only (org + venue)
                if (variant == AlarmCardVariant.NOTIFICATIONS && metadata.isNotEmpty()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s3),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        metadata.forEach { item ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AppIcon(
                                    imageVector = item.icon,
                                    contentDescription = null,
                                    tint = colors.textMuted,
                                    modifier = Modifier.size(18.dp),
                                )
                                Spacer(modifier = Modifier.width(AppSpacing.s1))
                                Text(
                                    text = item.label,
                                    style = AppType.bodyMd,
                                    color = colors.textSecondary,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Unread dot — bottom-left overlay, 8dp red (default UnreadDot params)
        if (showUnreadDot) {
            UnreadDot(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(start = AppSpacing.s2, bottom = AppSpacing.s2),
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Previews — one per variant
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AlarmCardHomeVariantPreview() {
    AppTheme {
        AlarmEntryCard(
            badge = { SeverityCriticalBadge() },
            timestamp = "12 mins ago",
            headline = "AAA server not responding",
            description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
            metadata = listOf(MetadataItem(icon = IconTokens.LocationPin, label = "Venue 1")),
            variant = AlarmCardVariant.HOME,
            showUnreadDot = true,
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AlarmCardNotificationsVariantPreview() {
    AppTheme {
        AlarmEntryCard(
            badge = { SeverityCriticalBadge() },
            timestamp = "12 mins ago",
            idPrefix = "1383",
            headline = "AAA server not responding",
            description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
            metadata = listOf(
                MetadataItem(icon = IconTokens.Organization, label = "Organisation 1"),
                MetadataItem(icon = IconTokens.LocationPin, label = "Venue 1"),
            ),
            showUnreadDot = true,
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AlarmCardHistoricalVariantPreview() {
    AppTheme {
        AlarmEntryCard(
            badge = { TicketResolvedBadge() },
            timestamp = "12 mins ago",
            idPrefix = "1383",
            headline = "AAA server not responding",
            description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
            metadata = listOf(
                MetadataItem(icon = IconTokens.Organization, label = "Organisation 1"),
                MetadataItem(icon = IconTokens.LocationPin, label = "Venue 1"),
            ),
            showUnreadDot = false,
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
