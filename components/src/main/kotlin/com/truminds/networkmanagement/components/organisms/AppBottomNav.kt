package com.truminds.networkmanagement.components.organisms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.components.model.NavItem
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppLayout
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// AppBottomNav — §5.5, §4 (Organisms)
//
// Custom Row implementation — NOT M3's NavigationBar.
// Reason: M3's NavigationBar defaults to 80dp height and its own internal
// tap-target sizing. We need exact 64dp height and want the consciously-
// deferred 40dp tap frame to be visible in the code (not silently "fixed"
// by M3's own padding). Building a custom Row makes both values explicit.
//
// Height: 64dp — Figma's value, consciously overrides Handbook's 80dp default
// for this flow only. Comment preserved here per spec §2.6a.
//
// Five fixed items: Home, Venue, Infra, Network, More (§3.1 item 10).
// Labels are persistent on ALL items at all times — never hidden on inactive.
//
// Present on: Home screen, Venue screen.
// Absent on:  Both Notifications screens (§3.3/§3.4 — no bottom nav).
// ---------------------------------------------------------------------------

/** Default nav items for this flow. Pass to [AppBottomNav]. */
val defaultNavItems = listOf(
    NavItem(route = "home",    label = "Home",    icon = IconTokens.Home),
    NavItem(route = "venue",   label = "Venue",   icon = IconTokens.Venue),
    NavItem(route = "infra",   label = "Infra",   icon = IconTokens.Infra),
    NavItem(route = "network", label = "Network", icon = IconTokens.Network),
    NavItem(route = "more",    label = "More",    icon = IconTokens.More),
)

/**
 * @param items        The five nav destinations. Use [defaultNavItems].
 * @param selectedRoute  Route string of the currently active screen.
 * @param onSelect     Called with the tapped item's route string.
 */
@Composable
fun AppBottomNav(
    items: List<NavItem>,
    selectedRoute: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = AppTheme.colors

    // Outer Column: background drawn first (extends behind system nav bar),
    // then navigationBarsPadding() consumes the nav bar inset below the tab row.
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surface)
            .navigationBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                // per spec §2.6a — Figma's 64dp adopted over Handbook's 80dp default, this flow only
                .height(AppLayout.bottomNavHeight),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEach { item ->
                val isActive = item.route == selectedRoute
                val tint = if (isActive) colors.primary else colors.textHeading

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            role = Role.Tab,
                            // TODO(a11y): tap frame is ~40dp, below the 48dp WCAG 2.5.8 minimum
                            // (--layout-touch-target-min). Consciously deferred for this demo-level
                            // build — revisit before any production accessibility hardening pass.
                            // See spec §2.6a / §6.4.
                            onClick = { onSelect(item.route) },
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    AppIcon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        filled = isActive,
                        tint = tint,
                        modifier = Modifier.size(24.dp),
                    )
                    Spacer(modifier = Modifier.height(AppSpacing.s1))
                    Text(
                        text = item.label,
                        style = AppType.navLabel,
                        color = tint,
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AppBottomNavHomeActivePreview() {
    AppTheme {
        AppBottomNav(
            items = defaultNavItems,
            selectedRoute = "home",
            onSelect = {},
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AppBottomNavVenueActivePreview() {
    AppTheme {
        AppBottomNav(
            items = defaultNavItems,
            selectedRoute = "venue",
            onSelect = {},
        )
    }
}
