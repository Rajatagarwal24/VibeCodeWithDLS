package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// ---------------------------------------------------------------------------
// Primitive layer — raw hex values (§2.0 of the flow spec)
// Components must never reference these directly. Use semantic tokens below.
// ---------------------------------------------------------------------------
private object Primitives {
    val Blue600       = Color(0xFF3669CF)
    val Blue700       = Color(0xFF2E5AB8)
    val Red600        = Color(0xFFD32F2F)
    val Amber700      = Color(0xFFB15A00)
    val Yellow800     = Color(0xFF9F6405)
    val Green700      = Color(0xFF338137)
    val White         = Color(0xFFFFFFFF)
    val ChartOrange   = Color(0xFFE69F00)
    val ChartGreen    = Color(0xFF009E73)
    val ChartVerm     = Color(0xFFD55E00)
    val Purple500     = Color(0xFFCC79A7)
    val Sky400        = Color(0xFF56B4E9)
}

// ---------------------------------------------------------------------------
// Semantic layer — role-based aliases (§2.1–2.5)
// These are the only values components are allowed to reference.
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
    val textLink: Color,        // alias → primary
    val onPrimary: Color,

    // Borders
    val borderDivider: Color,
    val borderFocus: Color,     // alias → primary

    // Severity — text/icon color + subtle background fill (§2.3)
    val severityCritical: Color,
    val severityCriticalSubtle: Color,
    val severityMajor: Color,
    val severityMajorSubtle: Color,
    val severityMinor: Color,
    val severityMinorSubtle: Color,

    // Status — device/venue/org (§2.4)
    val statusOnline: Color,
    val statusOnlineSubtle: Color,
    val statusIssues: Color,    // alias → severityMajor
    val statusIssuesSubtle: Color,
    val statusOffline: Color,
    val statusOfflineSubtle: Color,

    // Ticket (§2.5)
    val ticketResolved: Color,  // alias → statusOnline

    // Chart palette — CVD-safe; assign series in numeric order, never skip (§2.0)
    val chart1: Color,
    val chart2: Color,
    val chart3: Color,          // reserved — use for 3rd series when added
    val chart4: Color,          // reserved
    val chart5: Color,          // reserved
    val chart6: Color           // reserved
)

// ---------------------------------------------------------------------------
// Light theme instance (the only theme in scope per §1)
// ---------------------------------------------------------------------------
val LightAppColors = AppColors(
    primary               = Primitives.Blue600,
    primaryPressed        = Primitives.Blue700,

    background            = Color(0xFFF5F7FA),
    surface               = Primitives.White,

    textHeading           = Color(0xFF1A1C1E),
    textBody              = Color(0xFF2E3133),
    textSecondary         = Color(0xFF5C5F62),
    textMuted             = Color(0xFF707275),
    textLink              = Primitives.Blue600,
    onPrimary             = Primitives.White,

    borderDivider         = Color(0xFFE1E3E6),
    borderFocus           = Primitives.Blue600,

    // Critical — identical to Figma, no conflict (§2.3)
    severityCritical      = Primitives.Red600,
    severityCriticalSubtle = Color(0xFFFFEBEE),

    // Major — resolved from Figma's #f57c00 (fails 4.5:1 AA on app background) → DLS value passes at 4.52:1 (§2.3)
    severityMajor         = Primitives.Amber700,
    severityMajorSubtle   = Color(0xFFFFF3E0),

    // Minor — resolved from Figma's #f9a825 (fails 4.5:1 AA) → DLS value passes at 4.50:1 (§2.3)
    severityMinor         = Primitives.Yellow800,
    severityMinorSubtle   = Color(0xFFFFFDE7),

    // Online — resolved from Figma's #388e3c (near-duplicate, DLS wins for governance consistency) (§2.4)
    statusOnline          = Primitives.Green700,
    statusOnlineSubtle    = Color(0xFFE8F5E9),

    // Issues — resolved from Figma's #f57c00 (genuine AA failure, same as Major) (§2.4)
    statusIssues          = Primitives.Amber700,
    statusIssuesSubtle    = Color(0xFFFFF3E0),

    // Offline — resolved from Figma's #9e9e9e (~2.4:1 on white, worst offender in the file) → DLS passes at 4.82:1 (§2.4)
    statusOffline         = Color(0xFF707275),
    statusOfflineSubtle   = Color(0xFFF5F5F5),

    ticketResolved        = Primitives.Green700,

    // Chart palette — CVD-safe, assign sequentially (§2.0)
    chart1                = Primitives.Blue600,
    chart2                = Primitives.ChartOrange,
    chart3                = Primitives.ChartGreen,
    chart4                = Primitives.ChartVerm,
    chart5                = Primitives.Purple500,
    chart6                = Primitives.Sky400
)

// ---------------------------------------------------------------------------
// CompositionLocal — access via LocalAppColors.current inside any Composable
// ---------------------------------------------------------------------------
val LocalAppColors = staticCompositionLocalOf<AppColors> {
    error("No AppColors provided. Wrap your composable tree with AppTheme { }.")
}
