package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------------------
// Font family — Plus Jakarta Sans (DESIGN_DNA §1, §5)
//
// SETUP REQUIRED:
//   1. Download Plus Jakarta Sans from https://fonts.google.com/specimen/Plus+Jakarta+Sans
//   2. Place the following files in designsystem/src/main/res/font/:
//        plus_jakarta_sans_regular.ttf    (Regular 400)
//        plus_jakarta_sans_medium.ttf     (Medium 500)
//        plus_jakarta_sans_semibold.ttf   (SemiBold 600)
//        plus_jakarta_sans_bold.ttf       (Bold 700) ← required by DESIGN_DNA §4.6 for KPI values
//   3. Uncomment the FontFamily block below and remove the SansSerif fallback.
//
// Bold (700) is now REQUIRED — the v1 restriction ("SemiBold-max") is overridden
// by DESIGN_DNA §4.6 which explicitly requires Bold for KPI values.
// ---------------------------------------------------------------------------
val PlusJakartaSans: FontFamily = FontFamily.SansSerif
// TODO: Replace with bundled Plus Jakarta Sans:
// val PlusJakartaSans = FontFamily(
//     Font(R.font.plus_jakarta_sans_regular,  FontWeight.Normal),
//     Font(R.font.plus_jakarta_sans_medium,   FontWeight.Medium),
//     Font(R.font.plus_jakarta_sans_semibold, FontWeight.SemiBold),
//     Font(R.font.plus_jakarta_sans_bold,     FontWeight.Bold),
// )

// ---------------------------------------------------------------------------
// Type scale — Figma-measured values (DESIGN_DNA §5)
//
// Naming guide:
//   titleScreen  → top app bar titles (22sp SemiBold)
//   headlineSm   → "Welcome back!" greeting (22sp SemiBold)
//   titleSection → section headers "Site Alarms", "Venues with…" (18sp SemiBold)
//   titleMd      → alarm headlines, venue/org labels (16sp SemiBold)
//   kpiValue     → KPI metric numbers — Bold, with tabular figures (24sp Bold)
//   timestamp    → "12 mins ago", "1 day ago" on cards (14sp SemiBold)
//   bodyMd       → descriptions, placeholders (14sp Regular)
//   labelLg      → filter tab labels (14sp SemiBold)
//   navLabel     → bottom navigation labels (12sp SemiBold)
//   kpiDelta     → trend percentage on KPI cards (12sp Bold)
//   labelMd      → severity/status badge text (12sp SemiBold)
// ---------------------------------------------------------------------------
object AppType {

    /** Top app bar screen titles — "Home", "Venue", "Notifications" */
    val titleScreen = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 22.sp,
        lineHeight = 28.sp,
    )

    /** "Welcome back!" greeting on Home screen */
    val headlineSm = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 22.sp,
        lineHeight = 28.sp,
    )

    /** Section headers — "Site Alarms", "Venues with Active Alarms" */
    val titleSection = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 18.sp,
        lineHeight = 24.sp,
    )

    /** Alarm headlines, venue/org row labels, notification headlines */
    val titleMd = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 16.sp,
        lineHeight = 24.sp,
    )

    /**
     * KPI metric value figures (e.g. "2/18", "124/128").
     * Bold weight required by DESIGN_DNA §4.6 — not SemiBold.
     * Always pair with [tnumFeature] on numeric Text composables.
     */
    val kpiValue = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.Bold,
        fontSize   = 24.sp,
        lineHeight = 30.sp,
    )

    /** Alarm/notification card timestamps — "12 mins ago", "1 day ago" */
    val timestamp = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 14.sp,
        lineHeight = 20.sp,
    )

    /** Descriptions, placeholders, sub-venue / metadata labels */
    val bodyMd = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.Normal,
        fontSize   = 14.sp,
        lineHeight = 20.sp,
    )

    /** Filter tab chip labels — SemiBold per DESIGN_DNA §4.3 */
    val labelLg = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 14.sp,
        lineHeight = 20.sp,
    )

    /** Bottom navigation item labels — 12sp SemiBold per DESIGN_DNA §4.2 */
    val navLabel = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 12.sp,
        lineHeight = 16.sp,
    )

    /** KPI trend delta percentage — Bold per DESIGN_DNA §4.6 */
    val kpiDelta = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.Bold,
        fontSize   = 12.sp,
        lineHeight = 15.sp,
    )

    /** Severity/status badge text, avatar initials, chart axis labels */
    val labelMd = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 12.sp,
        lineHeight = 16.sp,
    )

    /**
     * Tabular figures feature tag — apply to all KPI numeric Text composables
     * so digit widths stay constant when values update live.
     *
     * Usage:
     *   Text(text = kpiValue, style = AppType.kpiValue.copy(fontFeatureSettings = AppType.tnumFeature))
     */
    const val tnumFeature = "tnum"
}
