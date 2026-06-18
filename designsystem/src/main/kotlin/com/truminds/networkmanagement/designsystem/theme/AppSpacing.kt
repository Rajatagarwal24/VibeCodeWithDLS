package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Spacing scale (§2.6)
// All values are dp (density-independent pixels).
// The source spec writes these as "px" throughout but the frame is defined in
// dp (412dp width) — treat every spacing value as dp, not literal pixels.
// ---------------------------------------------------------------------------
object AppSpacing {
    /** 4dp — icon-to-label gaps inside badges */
    val s1 = 4.dp

    /** 8dp — small internal gaps (KPI header-to-badge, badge icon-to-text) */
    val s2 = 8.dp

    /** 12dp — card internal padding, gap between filter tabs */
    val s3 = 12.dp

    /** 16dp — screen margins left/right, card padding, gap between cards in a list */
    val s4 = 16.dp

    /** 24dp — section-to-section vertical spacing */
    val s6 = 24.dp
}
