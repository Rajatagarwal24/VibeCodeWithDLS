package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Layout constants (§2.6, §3.5 of implementation guide)
// ---------------------------------------------------------------------------
object AppLayout {
    /**
     * 72dp — top app bar height (Figma-measured).
     * The DLS canonical default is 64dp (--layout-top-app-bar-height).
     * Kept at 72dp since it is a density/visual choice, not an accessibility
     * issue, and both values were Figma-reviewed. No conflict logged for this.
     */
    val topBarHeight = 72.dp

    /**
     * 64dp — bottom navigation bar height.
     * per spec §2.6a — Figma's 64dp adopted over Handbook's 80dp default,
     * this flow only. Does not change the Handbook's canonical 80dp for other
     * flows/screens.
     */
    val bottomNavHeight = 64.dp

    /** 56dp — FAB button size (--layout-fab-size) */
    val fabSize = 56.dp

    /**
     * 16dp — FAB inset from both the bottom and right screen edges
     * (--layout-fab-offset). FAB sits above the bottom navigation bar.
     */
    val fabOffset = 16.dp

    /**
     * 48dp — minimum touch target (--layout-touch-target-min, WCAG 2.5.8).
     * Applied to all tappable atoms EXCEPT the bottom navigation tap frames.
     *
     * TODO(a11y): Bottom-nav tap frames are 40dp (below this minimum) —
     * consciously deferred for this demo-level build per spec §2.6a / §6.4.
     * Revisit before any production accessibility hardening pass.
     */
    val touchTargetMin = 48.dp

    /** 16dp — left and right screen margin, consistent across all 4 screens */
    val screenMargin = 16.dp

    /** 380dp — width of the Search+Filter+List grouped card region (Home only) */
    val groupedContentWidth = 380.dp

    /** 412dp — design baseline frame width. Use as a spacing reference only;
     *  do not hardcode as a screen width — Android phones vary. */
    val frameBaselineWidth = 412.dp

    /** 151dp — KPI card fixed width */
    val kpiCardWidth = 151.dp

    /** 124dp — KPI card fixed height (same with or without the optional trend row) */
    val kpiCardHeight = 124.dp

    /** 356dp — alarm/notification card width (inside the 380dp grouped region) */
    val alarmCardWidth = 356.dp

    /** 48dp — search bar fixed height (matches touchTargetMin) */
    val searchBarHeight = 48.dp
}
