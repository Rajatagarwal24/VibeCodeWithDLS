package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// ---------------------------------------------------------------------------
// Primitive layer — raw hex values extracted from Figma (DESIGN_DNA §2)
// Components must never reference these directly. Use semantic tokens below.
// ---------------------------------------------------------------------------
private object Primitives {
    // Blues
    val Blue600       = Color(0xFF3669CF)   // primary brand
    val Blue700       = Color(0xFF2E5AB8)   // primary pressed
    val Blue800       = Color(0xFF2A56AD)   // active chip border

    // Reds
    val Red600        = Color(0xFFD32F2F)   // severity critical
    val Red500        = Color(0xFFEF4444)   // trend delta (always red per DESIGN_DNA §4.6)

    // Amber / Orange
    val Orange600     = Color(0xFFF57C00)   // severity major / status issues (Figma actual)
    val Yellow500     = Color(0xFFF9A825)   // severity minor (Figma actual)

    // Greens
    val Green700      = Color(0xFF338137)   // status online / ticket resolved

    // Grays
    val Gray500       = Color(0xFF707275)   // status offline

    // Teal
    val Teal500       = Color(0xFF00B1B1)   // avatar background (NOT primary blue)

    // Purple
    val Purple600     = Color(0xFF7A56C4)   // chart-1 / Venue 1 series / tooltip bg

    // White
    val White         = Color(0xFFFFFFFF)

    // Chart reserved series (3–6 — assign sequentially, never skip)
    val ChartGreen    = Color(0xFF009E73)
    val ChartVerm     = Color(0xFFD55E00)
    val ChartPurple   = Color(0xFFCC79A7)
    val Sky400        = Color(0xFF56B4E9)
}

// ---------------------------------------------------------------------------
// Semantic token layer — role-based aliases referenced by all components.
// All colour usage in the app must trace back to one of these fields.
// ---------------------------------------------------------------------------
@Immutable
data class AppColors(
    // Brand
    val primary: Color,
    val primaryPressed: Color,

    // Surfaces
    val background: Color,
    val surface: Color,

    // Text
    val textHeading: Color,
    val textBody: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val textLink: Color,
    val onPrimary: Color,

    // Borders
    val borderDivider: Color,
    val borderFocus: Color,

    // Severity badges — pastel fill + coloured text (NOT solid fill per DESIGN_DNA §2)
    val severityCritical: Color,
    val severityCriticalSubtle: Color,
    val severityMajor: Color,
    val severityMajorSubtle: Color,
    val severityMinor: Color,
    val severityMinorSubtle: Color,

    // Status badges on Venue screen — solid fill + white text (DESIGN_DNA §2)
    val statusOnline: Color,
    val statusOnlineSubtle: Color,
    val statusIssues: Color,
    val statusIssuesSubtle: Color,
    val statusOffline: Color,
    val statusOfflineSubtle: Color,

    // Ticket resolved badge
    val ticketResolved: Color,

    // Chart series — assign sequentially, never skip (CVD-safe)
    val chart1: Color,   // Venue 1 → purple
    val chart2: Color,   // Venue 2 → primary blue
    val chart3: Color,   // reserved
    val chart4: Color,   // reserved
    val chart5: Color,   // reserved
    val chart6: Color,   // reserved

    // Avatar
    val avatarBackground: Color,

    // Filter chip states (DESIGN_DNA §4.3)
    val filterChipActiveFill: Color,
    val filterChipActiveBorder: Color,
    val filterChipInactiveBorder: Color,
    val filterChipInactiveText: Color,

    // KPI card (DESIGN_DNA §4.6)
    val kpiValueText: Color,
    val kpiLabelText: Color,
    val trendDelta: Color,

    // Search bar (DESIGN_DNA §4.8)
    val searchBarBg: Color,
    val searchBarBorder: Color,
)

// ---------------------------------------------------------------------------
// Light theme instance (only theme in scope per DLS §1)
//
// DESIGN_DNA override note (v2):
//   Where this differs from the v1/DLS-Handbook values, the DESIGN_DNA wins —
//   it reflects what is actually in the Figma file. Deviations are noted inline.
// ---------------------------------------------------------------------------
val LightAppColors = AppColors(
    primary               = Primitives.Blue600,
    primaryPressed        = Primitives.Blue700,

    background            = Color(0xFFF5F7FA),
    surface               = Primitives.White,

    // CHANGED from #1A1C1E — Figma actual has a blue-tinted dark, not neutral dark
    textHeading           = Color(0xFF1A1A2E),
    // CHANGED from #2E3133 — Figma uses a warmer gray-blue
    textBody              = Color(0xFF4A5568),
    // CHANGED from #5C5F62 — merged with textBody per DESIGN_DNA
    textSecondary         = Color(0xFF4A5568),
    // CHANGED from #707275 — Figma actual
    textMuted             = Color(0xFF718096),
    textLink              = Primitives.Blue600,
    onPrimary             = Primitives.White,

    // CHANGED from #E1E3E6 — Figma actual border colour
    borderDivider         = Color(0xFFCBD5E0),
    borderFocus           = Primitives.Blue600,

    // Critical — identical to Figma, no change
    severityCritical      = Primitives.Red600,
    severityCriticalSubtle = Color(0xFFFFEBEE),

    // REVERTED to Figma #F57C00 per DESIGN_DNA override
    // (v1 changed to #B15A00 for WCAG AA — DESIGN_DNA explicitly uses Figma originals)
    severityMajor         = Primitives.Orange600,
    severityMajorSubtle   = Color(0xFFFFF3E0),

    // REVERTED to Figma #F9A825 per DESIGN_DNA override (v1 used #9F6405)
    severityMinor         = Primitives.Yellow500,
    // CHANGED subtle fill from #FFFDE7 to Figma actual #FFF8E1
    severityMinorSubtle   = Color(0xFFFFF8E1),

    statusOnline          = Primitives.Green700,
    statusOnlineSubtle    = Color(0xFFE8F5E9),

    statusIssues          = Primitives.Orange600,
    statusIssuesSubtle    = Color(0xFFFFF3E0),

    statusOffline         = Primitives.Gray500,
    statusOfflineSubtle   = Color(0xFFF5F5F5),

    ticketResolved        = Primitives.Green700,

    // CHANGED: chart1 = purple (Venue 1), chart2 = primary blue (Venue 2)
    // v1 had chart1=blue, chart2=orange — DESIGN_DNA §4.7 specifies purple+blue
    chart1                = Primitives.Purple600,
    chart2                = Primitives.Blue600,
    chart3                = Primitives.ChartGreen,
    chart4                = Primitives.ChartVerm,
    chart5                = Primitives.ChartPurple,
    chart6                = Primitives.Sky400,

    // CHANGED: was `primary` blue — avatar is teal per DESIGN_DNA §2 (Avatar)
    avatarBackground      = Primitives.Teal500,

    // DESIGN_DNA §4.3 — exact Figma chip colours (not computed alpha)
    filterChipActiveFill    = Color(0xFFE8EFFC),
    filterChipActiveBorder  = Primitives.Blue800,   // darker than primary
    filterChipInactiveBorder = Color(0xFFE5E7EB),
    filterChipInactiveText   = Color(0xFF111827),

    // DESIGN_DNA §4.6
    kpiValueText          = Color(0xFF111111),
    kpiLabelText          = Color(0xFF666666),
    trendDelta            = Primitives.Red500,  // always red regardless of direction

    // DESIGN_DNA §4.8
    searchBarBg           = Color(0xFFF3F3F3),
    searchBarBorder       = Color(0xFFE5E7EB),
)

// ---------------------------------------------------------------------------
// CompositionLocal — access via LocalAppColors.current inside any Composable
// ---------------------------------------------------------------------------
val LocalAppColors = staticCompositionLocalOf<AppColors> {
    error("No AppColors provided. Wrap your composable tree with AppTheme { }.")
}
