package com.truminds.networkmanagement.designsystem.icons

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lan
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.ui.graphics.vector.ImageVector

// ---------------------------------------------------------------------------
// Icon token registry (DESIGN_DNA §2.8)
//
// Icon library: Material Symbols Rounded (confirmed by product owner).
//
// SUBSTITUTION NOTE: The current set uses material-icons-extended (Filled
// variant) as a placeholder. Glyph names match but shapes differ slightly.
//
// TODO: Export fill-0 and fill-1 Rounded variants from fonts.google.com/icons
//   for every glyph below, place in designsystem/src/main/res/drawable/, and
//   replace the ImageVector references with painterResource(R.drawable.ic_*).
//
// Fill semantics (DESIGN_DNA §2.8):
//   fill-0 → outlined (all icons except active bottom-nav tab)
//   fill-1 → filled (active bottom-nav destination only)
// ---------------------------------------------------------------------------
object IconTokens {

    // -------------------------------------------------------------------------
    // Bottom navigation (DESIGN_DNA §4.2)
    // -------------------------------------------------------------------------
    val Home: ImageVector         = Icons.Filled.Dashboard       // glyph: home / dashboard
    val Venue: ImageVector        = Icons.Filled.LocationOn      // glyph: location_on
    val Infra: ImageVector        = Icons.Filled.Lan             // glyph: lan / network_node
    val Network: ImageVector      = Icons.Filled.Wifi            // glyph: android_wifi_4_bar
    val More: ImageVector         = Icons.Filled.Menu            // glyph: more_vert

    // -------------------------------------------------------------------------
    // Top app bar (DESIGN_DNA §4.1)
    // -------------------------------------------------------------------------
    val NotificationBell: ImageVector = Icons.Filled.Notifications  // glyph: notifications
    val BackArrow: ImageVector    = Icons.Filled.ArrowBack           // glyph: arrow_back
    val Settings: ImageVector     = Icons.Filled.Settings            // glyph: settings

    // -------------------------------------------------------------------------
    // Search bar (DESIGN_DNA §4.8)
    // -------------------------------------------------------------------------
    val Search: ImageVector       = Icons.Filled.Search              // glyph: search

    // -------------------------------------------------------------------------
    // Severity badges (DESIGN_DNA §4.4 — pastel fill + coloured text style)
    // TODO(design): Critical and Major share similar glyph treatments (report/warning).
    // Spec recommends more visually distinct shapes for full WCAG 1.4.1 compliance.
    // -------------------------------------------------------------------------
    val SeverityCritical: ImageVector = Icons.Filled.Report          // glyph: report
    val SeverityMajor: ImageVector    = Icons.Filled.Warning         // glyph: warning
    val SeverityMinor: ImageVector    = Icons.Filled.Warning         // glyph: warning

    // -------------------------------------------------------------------------
    // Status badges on Venue screen (DESIGN_DNA §4.11 — solid fill + white text)
    // -------------------------------------------------------------------------
    val StatusIssues: ImageVector  = Icons.Filled.Warning            // glyph: report / warning
    val StatusOnline: ImageVector  = Icons.Filled.CheckCircle        // glyph: check_circle
    val StatusOffline: ImageVector = Icons.Filled.Cancel             // glyph: cancel
    val TicketResolved: ImageVector = Icons.Filled.CheckCircle       // glyph: check_circle

    // -------------------------------------------------------------------------
    // Venue tree row chevrons (DESIGN_DNA §4.11)
    // -------------------------------------------------------------------------
    val ExpandMore: ImageVector   = Icons.Filled.ExpandMore          // collapsed state
    val ExpandLess: ImageVector   = Icons.Filled.ExpandLess          // expanded state

    // -------------------------------------------------------------------------
    // Card metadata icons (DESIGN_DNA §4.4, §4.5)
    // -------------------------------------------------------------------------
    val LocationPin: ImageVector  = Icons.Filled.LocationOn          // glyph: location_on
    val Organization: ImageVector = Icons.Filled.Business            // glyph: business / apartment

    // -------------------------------------------------------------------------
    // Date-range filter chip (DESIGN_DNA §4.7)
    // -------------------------------------------------------------------------
    val Calendar: ImageVector     = Icons.Filled.CalendarMonth       // glyph: calendar_month

    // -------------------------------------------------------------------------
    // FAB (DESIGN_DNA §3)
    // -------------------------------------------------------------------------
    val Add: ImageVector          = Icons.Filled.Add                 // glyph: add

    // -------------------------------------------------------------------------
    // KPI metric card icons (DESIGN_DNA §4.6)
    // -------------------------------------------------------------------------
    val KpiActiveAlarms: ImageVector  = Icons.Filled.Notifications   // glyph: siren / notifications
    val KpiOnlineInfra: ImageVector   = Icons.Filled.Lan             // glyph: network_node
    // TODO: Replace with Material Symbols "dangerous" glyph when available
    val KpiFirmwareFailed: ImageVector = Icons.Filled.Warning        // glyph: dangerous
    // TODO: Replace with Material Symbols "identity_platform" glyph when available
    val KpiWirelessClient: ImageVector = Icons.Filled.People         // glyph: identity_platform
}
