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
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.ui.graphics.vector.ImageVector

// ---------------------------------------------------------------------------
// Icon token registry (§2.8)
//
// Icon library: Material Symbols Rounded (§2.8, confirmed by product owner)
//
// IMPORTANT — icon library substitution note:
//   The spec mandates Material Symbols Rounded, which is a different icon
//   family from the standard material-icons-extended set used here as a
//   placeholder. The glyph names match, but the shapes differ slightly
//   (Rounded vs. Filled/Outlined).
//
// TODO: Replace each Icons.Filled.X below with the corresponding Material
//   Symbols Rounded vector drawable once the assets are exported:
//   (a) Export fill-0 and fill-1 variants from https://fonts.google.com/icons
//       with style = Rounded for every glyph listed here.
//   (b) Place them in designsystem/src/main/res/drawable/
//   (c) Replace ImageVector references with painterResource(R.drawable.ic_*)
//
// Fill semantics (§2.8):
//   fill = false → outlined (default for all icons)
//   fill = true  → filled, reserved exclusively for the ACTIVE bottom-nav tab
// ---------------------------------------------------------------------------
object IconTokens {

    // Bottom navigation
    val Home: ImageVector         = Icons.Filled.Dashboard       // glyph: dashboard
    val Venue: ImageVector        = Icons.Filled.LocationOn      // glyph: location_on
    val Infra: ImageVector        = Icons.Filled.Lan             // glyph: lan
    val Network: ImageVector      = Icons.Filled.Wifi            // glyph: wifi
    val More: ImageVector         = Icons.Filled.Menu            // glyph: menu

    // Top app bar
    val NotificationBell: ImageVector = Icons.Filled.Notifications  // glyph: notifications
    val BackArrow: ImageVector    = Icons.Filled.ArrowBack       // glyph: arrow_back
    val Settings: ImageVector     = Icons.Filled.Settings        // glyph: settings

    // Search bar
    val Search: ImageVector       = Icons.Filled.Search          // glyph: search

    // Status badges (§5.6)
    // TODO(design): Critical and Major currently share a visually similar
    // glyph treatment (report/warning). Spec recommends more visually distinct
    // icon shapes per severity for full WCAG 1.4.1 robustness — confirm
    // glyph-per-severity mapping with design before finalizing.
    val SeverityCritical: ImageVector = Icons.Filled.Report      // glyph: report or warning
    val SeverityMajor: ImageVector    = Icons.Filled.Warning     // glyph: report or warning
    val SeverityMinor: ImageVector    = Icons.Filled.Warning     // glyph: report or warning
    val StatusIssues: ImageVector     = Icons.Filled.Warning     // glyph: report or warning
    val StatusOnline: ImageVector     = Icons.Filled.CheckCircle // glyph: check_circle
    val StatusOffline: ImageVector    = Icons.Filled.Cancel      // glyph: cancel
    val TicketResolved: ImageVector   = Icons.Filled.CheckCircle // glyph: check_circle

    // Venue tree row chevrons
    val ExpandMore: ImageVector   = Icons.Filled.ExpandMore      // glyph: expand_more (collapsed state)
    val ExpandLess: ImageVector   = Icons.Filled.ExpandLess      // glyph: expand_less (expanded state)

    // Card metadata
    val LocationPin: ImageVector  = Icons.Filled.LocationOn      // glyph: location_on
    val Organization: ImageVector = Icons.Filled.Business        // glyph: business

    // Date-range filter
    val Calendar: ImageVector     = Icons.Filled.CalendarMonth   // glyph: calendar_month

    // FAB
    val Add: ImageVector          = Icons.Filled.Add             // glyph: add
}
