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
// AlarmEntryCard — §5.4, §5.8, §4 (Organisms)
//
// ONE parameterized composable for all three card variants in this flow.
// Do NOT create HomeAlarmCard / NotificationCard / HistoricalCard as separate
// composables — they share 90% structure and would drift if maintained separately.
//
// The three variants differ only in:
//   1. [idPrefix]  — null on Home, "1383" on Notifications
//   2. [metadata]  — 1 item (Home: location only) vs 2 items (Notifications: org + location)
//   3. [showUnreadDot] — present on Home's newest card and Notifications Actionables cards;
//                        absent on all Historical cards
//   (The badge slot handles the Critical/Major/Minor vs Resolved difference at call site)
//
// The unread dot is positioned as a bottom-left overlay using Box + Alignment. (§5.4/§5.8)
// ---------------------------------------------------------------------------

/**
 * @param badge         StatusBadge composable — severity OR resolved, decided by caller.
 *                      Use the factory functions from StatusBadge.kt.
 * @param timestamp     Display string, e.g. "12 mins ago", "1 day ago".
 * @param idPrefix      Alarm ID shown before the headline. Null on Home, non-null on Notifications.
 * @param headline      Alarm headline text (without ID — [idPrefix] is rendered separately).
 * @param description   Supporting detail text. Clamped to 2 lines.
 * @param metadata      1 item (Home) or 2 items (Notifications) — see [MetadataItem].
 * @param showUnreadDot True for the newest/unread card. Renders an 8dp red dot at lower-left.
 * @param onClick       Full-card tap handler. Home → Affected Entity; Notifications → detail.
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
    idPrefix: String? = null,
    showUnreadDot: Boolean = false,
) {
    val colors = AppTheme.colors

    Box(modifier = modifier) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, colors.borderDivider, AppShapes.md)
                .clickable(role = Role.Button, onClick = onClick),
            shape = AppShapes.md,
            colors = CardDefaults.cardColors(containerColor = colors.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = AppElevation.level1),
        ) {
            Column(
                modifier = Modifier.padding(AppSpacing.s3),
                verticalArrangement = Arrangement.spacedBy(AppSpacing.s2),
            ) {
                // Row 1: badge (left) + timestamp (right)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    badge()
                    Text(
                        text = timestamp,
                        style = AppType.labelLg,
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

                // Row 4: metadata items (1 on Home, 2 on Notifications)
                if (metadata.isNotEmpty()) {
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

        // Unread dot — bottom-left overlay, present only on newest/unread card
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
