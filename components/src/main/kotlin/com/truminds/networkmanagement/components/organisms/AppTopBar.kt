package com.truminds.networkmanagement.components.organisms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.components.atoms.Avatar
import com.truminds.networkmanagement.components.atoms.UnreadDot
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppLayout
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// AppTopBar — §3.1 item 1, §3.2 item 1, §3.3 item 1, §4 (Organisms)
//
// Slot-based composable — three screens use different leading/trailing content:
//
//   Home:          logo icon + title (left) | bell + unread dot + avatar (right)
//   Venue:         title only (left)        | bell + unread dot + avatar (right)
//   Notifications: back arrow + title (left)| settings gear only (right)
//
// Height: 72dp (Figma-measured, kept over the DLS canonical 64dp since this is
// a visual/density choice and not an accessibility issue — §3.5).
//
// Use the named factory composables below (HomeTopBar, VenueTopBar,
// NotificationsTopBar) in screen code rather than assembling raw slots every time.
// ---------------------------------------------------------------------------

@Composable
fun AppTopBar(
    title: String,
    modifier: Modifier = Modifier,
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    // Draw background FIRST (extends behind the status bar on edge-to-edge),
    // then consume the status bar inset, then fix the content area to topBarHeight.
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(AppTheme.colors.surface)
            .statusBarsPadding()
            .height(AppLayout.topBarHeight),
        contentAlignment = Alignment.CenterStart,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppSpacing.s4),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            navigationIcon?.invoke()

            if (navigationIcon != null) Spacer(modifier = Modifier.width(AppSpacing.s2))

            Text(
                text = title,
                style = AppType.titleScreen,
                color = AppTheme.colors.textHeading,
                modifier = Modifier.weight(1f),
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                actions()
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Named variants — use these in screen code (§3.1, §3.2, §3.3)
// ---------------------------------------------------------------------------

/** Home and Venue screens: bell with optional unread dot + user avatar on the right. */
@Composable
fun BellWithAvatarActions(
    hasUnread: Boolean = true,
    userInitials: String = "JD",
    onBellClick: () -> Unit = {},
) {
    Box {
        IconButton(onClick = onBellClick, modifier = Modifier.size(AppLayout.touchTargetMin)) {
            AppIcon(
                imageVector = IconTokens.NotificationBell,
                contentDescription = "Notifications",
                tint = AppTheme.colors.textHeading,
                modifier = Modifier.size(24.dp),
            )
        }
        if (hasUnread) {
            // Bell dot: 10dp, primary blue (DESIGN_DNA §4.1)
            UnreadDot(
                size = 10.dp,
                color = AppTheme.colors.primary,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 8.dp, end = 8.dp),
            )
        }
    }
    Spacer(modifier = Modifier.width(AppSpacing.s2))
    Avatar(initials = userInitials)
}

/** Home screen top bar — logo placeholder + title + bell/avatar. */
@Composable
fun HomeTopBar(
    hasUnread: Boolean = true,
    userInitials: String = "JD",
    onBellClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    AppTopBar(
        title = "Home",
        modifier = modifier,
        navigationIcon = {
            // Logo glyph 24×24 — replace with actual brand mark asset when available
            AppIcon(
                imageVector = IconTokens.Home,
                contentDescription = null,
                tint = AppTheme.colors.primary,
                modifier = Modifier.size(24.dp),
            )
        },
        actions = {
            BellWithAvatarActions(hasUnread = hasUnread, userInitials = userInitials, onBellClick = onBellClick)
        },
    )
}

/** Venue screen top bar — title only + bell/avatar. */
@Composable
fun VenueTopBar(
    hasUnread: Boolean = true,
    userInitials: String = "JD",
    onBellClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    AppTopBar(
        title = "Venue",
        modifier = modifier,
        actions = {
            BellWithAvatarActions(hasUnread = hasUnread, userInitials = userInitials, onBellClick = onBellClick)
        },
    )
}

/** Notifications screen top bar — back arrow + title + settings gear. No bell or avatar. */
@Composable
fun NotificationsTopBar(
    onBackClick: () -> Unit,
    onSettingsClick: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    AppTopBar(
        title = "Notifications",
        modifier = modifier,
        navigationIcon = {
            IconButton(onClick = onBackClick, modifier = Modifier.size(AppLayout.touchTargetMin)) {
                AppIcon(
                    imageVector = IconTokens.BackArrow,
                    contentDescription = "Back",
                    tint = AppTheme.colors.textHeading,
                    modifier = Modifier.size(24.dp),
                )
            }
        },
        actions = {
            IconButton(onClick = onSettingsClick, modifier = Modifier.size(AppLayout.touchTargetMin)) {
                AppIcon(
                    imageVector = IconTokens.Settings,
                    contentDescription = "Settings",
                    tint = AppTheme.colors.textHeading,
                    modifier = Modifier.size(24.dp),
                )
            }
        },
    )
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun HomeTopBarPreview() {
    AppTheme { HomeTopBar() }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun NotificationsTopBarPreview() {
    AppTheme { NotificationsTopBar(onBackClick = {}) }
}
