package com.truminds.networkmanagement.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

// ---------------------------------------------------------------------------
// AppTheme — entry point for the design system (§5.3 of implementation guide)
//
// Design decision: Material 3's ColorScheme / Typography / Shapes do not map
// 1:1 onto this DLS's custom semantic roles (severity-critical, status-online,
// chart-1..6 have no M3 equivalent slot). Rather than force-fitting tokens into
// MaterialTheme.colorScheme.error etc., the DLS tokens are exposed via their
// own CompositionLocal (LocalAppColors). A base MaterialTheme wrapper is still
// provided for any M3 mechanics still in use (ripple, FAB, etc.).
// ---------------------------------------------------------------------------

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalAppColors provides LightAppColors
    ) {
        // Base M3 wrapper — used for ripple, elevation overlays, and any M3
        // component internals. Color/type/shape tokens are NOT sourced from
        // MaterialTheme — use the AppColors / AppType / AppShapes objects.
        MaterialTheme {
            content()
        }
    }
}

// ---------------------------------------------------------------------------
// Convenience accessors — use these inside any @Composable instead of calling
// LocalAppColors.current directly.
//
// Usage:
//   Text(color = AppTheme.colors.primary, ...)
//   Box(modifier = Modifier.background(AppTheme.colors.surface))
// ---------------------------------------------------------------------------
object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
}
