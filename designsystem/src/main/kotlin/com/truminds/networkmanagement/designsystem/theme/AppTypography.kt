package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------------------------
// Font family — Plus Jakarta Sans (§2.1)
//
// SETUP REQUIRED:
//   1. Download Plus Jakarta Sans from https://fonts.google.com/specimen/Plus+Jakarta+Sans
//   2. Place the following files in designsystem/src/main/res/font/:
//        plus_jakarta_sans_regular.ttf   (Regular 400)
//        plus_jakarta_sans_medium.ttf    (Medium 500)
//        plus_jakarta_sans_semibold.ttf  (SemiBold 600)
//   3. Remove the FontFamily.SansSerif fallback below and uncomment the Font() entries.
//
// No other font family appears anywhere in this flow.
// ---------------------------------------------------------------------------
val PlusJakartaSans: FontFamily = FontFamily.SansSerif
// TODO: Replace with bundled Plus Jakarta Sans once font files are added to res/font/:
// val PlusJakartaSans = FontFamily(
//     Font(R.font.plus_jakarta_sans_regular,  FontWeight.Normal),
//     Font(R.font.plus_jakarta_sans_medium,   FontWeight.Medium),
//     Font(R.font.plus_jakarta_sans_semibold, FontWeight.SemiBold)
// )

// ---------------------------------------------------------------------------
// Type scale (§2.1)
// All sizes are sp; all values match the DLS Handbook.
//
// Resolved conflict — Bold weight:
//   Figma renders KPI values in Bold (700). The DLS Handbook caps at SemiBold
//   (D-005: "SemiBold-max"). titleLg is specified as SemiBold here — do not
//   change it to Bold even if QA flags a diff against Figma screenshots. Flag
//   back to design instead. (§2.1)
// ---------------------------------------------------------------------------
object AppType {
    /** "Welcome back!" greeting (Home screen) */
    val headlineSm = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 24.sp,
        lineHeight = 32.sp
    )

    /** App bar titles, card headlines, section headers */
    val titleMd = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 16.sp,
        lineHeight = 24.sp
    )

    /**
     * KPI value figures (e.g. "2/18", "124/128").
     * SemiBold per DLS D-005 — see resolved conflict note above.
     * Always pair with [tnumFeature] on numeric Text composables.
     */
    val titleLg = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.SemiBold,
        fontSize   = 22.sp,
        lineHeight = 28.sp
    )

    /** Descriptions, placeholders, venue/org row labels */
    val bodyMd = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.Normal,
        fontSize   = 14.sp,
        lineHeight = 20.sp
    )

    /** Filter tab labels, bottom nav labels */
    val labelLg = TextStyle(
        fontFamily   = PlusJakartaSans,
        fontWeight   = FontWeight.Medium,
        fontSize     = 14.sp,
        lineHeight   = 20.sp,
        letterSpacing = 0.5.sp
    )

    /** Badge text, timestamps, trend deltas */
    val labelMd = TextStyle(
        fontFamily = PlusJakartaSans,
        fontWeight = FontWeight.Medium,
        fontSize   = 12.sp,
        lineHeight = 16.sp
    )

    /**
     * Tabular figures feature flag (§2.1 --font-feature-tnum).
     * Apply to any Text composable that displays a numeric KPI value so digits
     * don't shift width as values update live.
     *
     * Usage:
     *   Text(
     *       text = kpiValue,
     *       style = AppType.titleLg.copy(fontFeatureSettings = AppType.tnumFeature)
     *   )
     */
    const val tnumFeature = "tnum"
}
