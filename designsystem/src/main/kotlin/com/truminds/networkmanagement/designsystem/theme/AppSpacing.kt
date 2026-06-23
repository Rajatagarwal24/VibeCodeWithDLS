package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Spacing scale — Figma-measured (DLS Pattern Library §1.1)
// All values are dp. Use these tokens everywhere — never hardcode spacing.
// ---------------------------------------------------------------------------
object AppSpacing {
    /** 4dp — icon-to-label gaps inside badges (`--spacing-1`) */
    val s1 = 4.dp

    /**
     * 8dp — small internal gaps; also `--spacing-chip-icon-gap` (gap between
     * leading icon and label text inside a filter chip — DESIGN_DNA §4.3).
     */
    val s2 = 8.dp

    /**
     * 12dp — card internal padding, gap between consecutive list/card items,
     * gap between filter chips (`--spacing-card-pad`, `--spacing-card-gap`,
     * `--spacing-chip-gap`).
     */
    val s3 = 12.dp

    /**
     * 16dp — screen left/right margin, KPI card internal padding, gap between
     * major screen sections (`--layout-screen-margin`, `--spacing-kpi-pad`,
     * `--spacing-section-gap`).
     */
    val s4 = 16.dp

    /** 24dp — section-to-section vertical spacing on Home screen (`--spacing-6`) */
    val s6 = 24.dp
}
