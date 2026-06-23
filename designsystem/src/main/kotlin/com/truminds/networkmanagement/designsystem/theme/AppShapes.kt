package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Shape / radius scale (DESIGN_DNA §3, DLS PL §OQ-PL-009)
//
// All radii are Figma-measured. Where the DLS Handbook and Figma differ,
// the DESIGN_DNA wins.
// ---------------------------------------------------------------------------
object AppShapes {

    /**
     * 9dp — severity badges, status badges, "Resolved" badge.
     * Pill-ish appearance without being a full circle.
     * DESIGN_DNA §3: "Severity / Resolved badges: 9dp"
     */
    val sm = RoundedCornerShape(9.dp)

    /**
     * 12dp — filter tab chips, alarm/notification cards, venue row cards,
     * search bar (NOTE: search bar itself uses [lg] = 16dp — see below).
     * DESIGN_DNA §3: filter tabs and alarm cards confirmed at 12dp.
     */
    val md = RoundedCornerShape(12.dp)

    /**
     * 16dp — search bar, FAB.
     * DESIGN_DNA §3: search bar = 16dp; FAB = 16dp per DLS Handbook (explicit).
     */
    val lg = RoundedCornerShape(16.dp)

    /**
     * 24dp — KPI metric cards, alarm section container, chart section container.
     * DESIGN_DNA §3: "KPI Cards: 24dp — DLS says 12dp — actual is 24dp"
     * This is the largest difference from the v1 spec.
     */
    val xl = RoundedCornerShape(24.dp)

    /**
     * 28dp — bottom sheet only (per DLS Handbook, not Figma-measured).
     * Not currently used in the four designed screens.
     */
    val bottomSheet = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
}
