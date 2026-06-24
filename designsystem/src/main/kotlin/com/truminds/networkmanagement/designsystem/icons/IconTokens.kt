package com.truminds.networkmanagement.designsystem.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lan
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.Report
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.ui.graphics.vector.ImageVector

// ---------------------------------------------------------------------------
// Icon token registry (DESIGN_DNA §2.8)
//
// Icon library: Material Symbols Rounded (confirmed by product owner).
//
// SUBSTITUTION NOTE: The current set uses material-icons-extended (Outlined
// variant) as a placeholder. Glyph names match but shapes differ slightly.
//
// TODO: Export fill-0 and fill-1 Rounded variants from fonts.google.com/icons
//   for every glyph below, place in designsystem/src/main/res/drawable/, and
//   replace the ImageVector references with painterResource(R.drawable.ic_*).
//
// Fill semantics (DESIGN_DNA §2.8):
//   fill-0 → outlined (all icons except active bottom-nav tab)  ← current state
//   fill-1 → filled (active bottom-nav destination only)
//
// Directional / utility icons (Add, ArrowBack, ExpandMore/Less, Menu) have no
// meaningful outlined variant in Material Icons — they remain Filled.
// ---------------------------------------------------------------------------
object IconTokens {

    // -------------------------------------------------------------------------
    // Bottom navigation (DESIGN_DNA §4.2)
    // -------------------------------------------------------------------------
    val Home: ImageVector         = Icons.Outlined.Home            // glyph: home (hut/house shape)
    val Venue: ImageVector        = Icons.Outlined.LocationOn      // glyph: location_on
    val Infra: ImageVector        = Icons.Outlined.Lan             // glyph: lan / network_node
    val Network: ImageVector      = Icons.Outlined.Wifi            // glyph: wifi
    val More: ImageVector         = Icons.Filled.Menu              // glyph: menu (no outline variant)

    // -------------------------------------------------------------------------
    // Top app bar (DESIGN_DNA §4.1)
    // -------------------------------------------------------------------------
    val NotificationBell: ImageVector = Icons.Outlined.Notifications  // glyph: notifications
    val BackArrow: ImageVector    = Icons.Filled.ArrowBack             // glyph: arrow_back (directional)
    val Settings: ImageVector     = Icons.Outlined.Settings            // glyph: settings

    // -------------------------------------------------------------------------
    // Search bar (DESIGN_DNA §4.8)
    // -------------------------------------------------------------------------
    val Search: ImageVector       = Icons.Outlined.Search              // glyph: search

    // -------------------------------------------------------------------------
    // Severity badges (DESIGN_DNA §4.4 — pastel fill + coloured text style)
    // TODO(design): Critical and Major share similar glyph treatments (report/warning).
    // Spec recommends more visually distinct shapes for full WCAG 1.4.1 compliance.
    // -------------------------------------------------------------------------
    val SeverityCritical: ImageVector = Icons.Outlined.Report          // glyph: report
    val SeverityMajor: ImageVector    = Icons.Outlined.Warning         // glyph: warning
    val SeverityMinor: ImageVector    = Icons.Outlined.Warning         // glyph: warning

    // -------------------------------------------------------------------------
    // Status badges on Venue screen (DESIGN_DNA §4.11 — solid fill + white text)
    // -------------------------------------------------------------------------
    val StatusIssues: ImageVector  = Icons.Outlined.Warning            // glyph: warning
    val StatusOnline: ImageVector  = Icons.Outlined.CheckCircle        // glyph: check_circle
    val StatusOffline: ImageVector = Icons.Outlined.Cancel             // glyph: cancel
    val TicketResolved: ImageVector = Icons.Outlined.CheckCircle       // glyph: check_circle

    // -------------------------------------------------------------------------
    // Venue tree row chevrons (DESIGN_DNA §4.11)
    // -------------------------------------------------------------------------
    val ExpandMore: ImageVector   = Icons.Filled.ExpandMore            // collapsed (directional)
    val ExpandLess: ImageVector   = Icons.Filled.ExpandLess            // expanded (directional)

    // -------------------------------------------------------------------------
    // Card metadata icons (DESIGN_DNA §4.4, §4.5)
    // -------------------------------------------------------------------------
    val LocationPin: ImageVector  = Icons.Outlined.LocationOn          // glyph: location_on
    val Organization: ImageVector = Icons.Outlined.Business            // glyph: business / apartment

    // -------------------------------------------------------------------------
    // Date-range filter chip (DESIGN_DNA §4.7)
    // -------------------------------------------------------------------------
    val Calendar: ImageVector     = Icons.Outlined.CalendarMonth       // glyph: calendar_month

    // -------------------------------------------------------------------------
    // FAB (DESIGN_DNA §3)
    // -------------------------------------------------------------------------
    val Add: ImageVector          = Icons.Filled.Add                   // glyph: add (no outline variant)

    // -------------------------------------------------------------------------
    // KPI metric card icons (DESIGN_DNA §4.6)
    // -------------------------------------------------------------------------
    val KpiActiveAlarms: ImageVector   = Icons.Outlined.Notifications  // glyph: notifications
    val KpiOnlineInfra: ImageVector    = Icons.Outlined.Lan            // glyph: network_node
    // TODO: Replace with Material Symbols "dangerous" glyph when available
    val KpiFirmwareFailed: ImageVector = Icons.Outlined.Warning        // glyph: dangerous
    // TODO: Replace with Material Symbols "identity_platform" glyph when available
    val KpiWirelessClient: ImageVector = Icons.Outlined.People         // glyph: identity_platform
}
