package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Layout constants — Figma-measured (DLS Pattern Library §1.2, DESIGN_DNA §6)
// All values are dp (device-independent pixels).
// ---------------------------------------------------------------------------
object AppLayout {

    // -------------------------------------------------------------------------
    // Chrome heights (DLS PL §1.2)
    // -------------------------------------------------------------------------

    /** 72dp — top app bar height (all 4 screens). DLS Handbook default was 64dp — CORRECTED. */
    val topBarHeight = 72.dp

    /** 64dp — bottom nav height. Figma's value; consciously overrides DLS Handbook 80dp, this flow only. */
    val bottomNavHeight = 64.dp

    /** 48dp — search bar height (matches --layout-touch-target-min) */
    val searchBarHeight = 48.dp

    /** 38dp — filter chip row height (all screens, DLS PL §1.2) */
    val filterChipRowHeight = 38.dp

    /** 28dp — tab switcher height (Notifications Actionables/Historical, DLS PL §1.2) */
    val tabSwitcherHeight = 28.dp

    // -------------------------------------------------------------------------
    // FAB (DLS PL §T-02, DESIGN_DNA §3)
    // -------------------------------------------------------------------------

    /** 56dp — floating action button diameter */
    val fabSize = 56.dp

    /** 16dp — FAB inset from right edge and above bottom nav */
    val fabOffset = 16.dp

    // -------------------------------------------------------------------------
    // Touch targets
    // -------------------------------------------------------------------------

    /**
     * 48dp — WCAG 2.5.8 minimum touch target (--layout-touch-target-min).
     * Applied to all interactive atoms EXCEPT bottom nav icons (40dp — consciously deferred).
     */
    val touchTargetMin = 48.dp

    // -------------------------------------------------------------------------
    // Screen and section widths (DLS PL §1.1, §3.1)
    // -------------------------------------------------------------------------

    /** 16dp — left/right screen margin on all 4 screens */
    val screenMargin = 16.dp

    /** 412dp — design baseline frame width; use for spacing reference only */
    val frameBaselineWidth = 412.dp

    /** 380dp — usable content width (412 − 2×16dp margins); section containers and search bars */
    val contentWidth = 380.dp

    /** 356dp — inner content width inside a section container (380 − 2×12dp inner padding) */
    val sectionContentWidth = 356.dp

    // -------------------------------------------------------------------------
    // KPI card (DLS PL §P-08, §1.2)
    // -------------------------------------------------------------------------

    /** 151dp — KPI metric card fixed width */
    val kpiCardWidth = 151.dp

    /** 124dp — KPI metric card fixed height */
    val kpiCardHeight = 124.dp

    /** 28dp — KPI icon badge circle diameter */
    val kpiIconBadgeSize = 28.dp

    /** 14dp — KPI icon badge corner radius (half of 28dp = circle) */
    val kpiIconBadgeRadius = 14.dp

    /** 16dp — icon glyph size inside the KPI badge circle */
    val kpiIconGlyphSize = 16.dp

    // -------------------------------------------------------------------------
    // Alarm card heights (DLS PL §1.2, §P-06, §P-07)
    // -------------------------------------------------------------------------

    /**
     * 121dp — Home screen "Site Alarms" card height.
     * Shorter than the Notifications variant because the Home card has only
     * one metadata row (venue, placed in the header row) and no org metadata.
     */
    val homeAlarmCardHeight = 121.dp

    /**
     * 150dp — Notifications screen alarm card height (both Actionables and Historical).
     * Taller because it includes org + venue metadata in the footer row.
     */
    val notifAlarmCardHeight = 150.dp

    // -------------------------------------------------------------------------
    // Venue screen list rows (DLS PL §P-05)
    // -------------------------------------------------------------------------

    /** 48dp — collapsed venue list row height */
    val venueRowHeight = 48.dp
}
