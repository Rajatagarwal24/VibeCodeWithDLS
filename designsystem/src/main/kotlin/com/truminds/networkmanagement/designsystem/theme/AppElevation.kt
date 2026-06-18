package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Elevation scale (§2.6, §3.7 of implementation guide)
//
// This flow uses only one elevation level. No elevation-2, elevation-3, etc.
// are defined in the source spec — do not invent higher values. If a future
// screen needs a higher resting elevation (e.g. a modal sheet), flag it to
// the Handbook owner rather than guessing a dp value.
// ---------------------------------------------------------------------------
object AppElevation {
    /**
     * Soft, two-layer shadow — used on alarm cards, KPI cards, notification
     * cards, and the FAB (at minimum).
     *
     * Exact shadow dp is not specified in the source document. 2dp is used as
     * a starting value; tune visually to match the spec's "soft, two-layer"
     * description. This is the only shadow level defined for this flow.
     */
    val level1 = 2.dp
}
