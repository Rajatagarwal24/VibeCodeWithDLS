package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

// ---------------------------------------------------------------------------
// Shape / radius scale (§2.6)
// ---------------------------------------------------------------------------
object AppShapes {
    /**
     * 12dp — search bar, filter tabs, alarm/notification/venue cards.
     *
     * Non-conflict note (§2.6): all cards in this flow use radius-md (12dp)
     * even though the Handbook reserves 16dp for "hero/feature cards." These
     * cards are dense list content, not hero-tier — 12dp is correct. Do not
     * upgrade them to 16dp.
     */
    val md = RoundedCornerShape(12.dp)

    /**
     * 16dp — FAB only in this flow.
     *
     * Resolved conflict (§2.6): the original spec described the FAB as a
     * "stock Material 3 Default FAB." The DLS Handbook explicitly assigns
     * --radius-lg (16dp) to the FAB. Use this shape and override Compose's
     * default FloatingActionButton shape explicitly — do not rely on the M3
     * default, which is a different corner family.
     */
    val lg = RoundedCornerShape(16.dp)

    /**
     * Pill — severity/status badges, Resolved badge, all non-FAB buttons.
     * Equivalent to RoundedCornerShape(50) or CircleShape for a pill shape.
     */
    val full = RoundedCornerShape(50)
}
