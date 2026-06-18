package com.truminds.networkmanagement.components.organisms

import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppLayout
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppTheme

// ---------------------------------------------------------------------------
// AppFab — §5.7, §3.2 item 6, §4 (Organisms)
//
// Floating Action Button shown only on the Venue screen (§3.2 item 6).
// Positioned as a Box overlay at Alignment.BottomEnd with AppLayout.fabOffset
// padding from both the right and bottom edges, above the bottom navigation bar.
//
// Shape: AppShapes.lg (16dp) — per resolved Handbook conflict §2.6.
//   The original spec described this as a "stock Material 3 Default FAB."
//   The DLS Handbook explicitly assigns --radius-lg (16dp) to the FAB.
//   AppShapes.lg is used here and the M3 default is explicitly overridden.
//
// States: only "Enabled" is specified in the source doc.
// Pressed/disabled visuals fall back to M3 state-layer conventions (§7 of
// implementation guide — assumptions).
// ---------------------------------------------------------------------------

@Composable
fun AppFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier.size(AppLayout.fabSize),
        // per spec §2.6 — Handbook's --radius-lg (16dp), NOT the M3 default FAB corner shape
        shape = AppShapes.lg,
        containerColor = AppTheme.colors.primary,
        contentColor = Color.White,
    ) {
        AppIcon(
            imageVector = IconTokens.Add,
            contentDescription = "Add",
            tint = Color.White,
            modifier = Modifier.size(24.dp),
        )
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AppFabPreview() {
    AppTheme {
        AppFab(onClick = {})
    }
}
