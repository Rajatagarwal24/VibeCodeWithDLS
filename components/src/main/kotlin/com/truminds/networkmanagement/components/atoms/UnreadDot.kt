package com.truminds.networkmanagement.components.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.designsystem.theme.AppTheme

// ---------------------------------------------------------------------------
// UnreadDot — DESIGN_DNA §2, DLS PL §4
//
// Two distinct usages in the app — parameterised so a single composable
// handles both without separate implementations:
//
//   1. Alarm card unread indicator (Home / Notifications Actionables):
//      size = 8dp, color = severityCritical (#D32F2F red)
//      → Use: UnreadDot() with default parameters
//
//   2. Bell notification dot (Top App Bar):
//      size = 10dp, color = primary (#3669CF blue)
//      → Use: UnreadDot(size = 10.dp, color = colors.primary)
//      DESIGN_DNA §4.1: "notification dot (10×10, #3669CF)"
//
// Visibility is controlled by the caller — this composable is always visible
// when rendered (wrap in `if (showUnread)` at call site).
// ---------------------------------------------------------------------------

/**
 * @param size   Dot diameter. 8dp for card dots; 10dp for bell top-bar dot.
 * @param color  Fill colour. Red for card dots; primary blue for bell dot.
 */
@Composable
fun UnreadDot(
    modifier: Modifier = Modifier,
    size: Dp = 8.dp,
    color: Color = AppTheme.colors.severityCritical,
) {
    Box(
        modifier = modifier
            .size(size)
            .background(color = color, shape = CircleShape)
    )
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun UnreadDotCardPreview() {
    AppTheme {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(16.dp),
        ) {
            UnreadDot()                                         // card dot — 8dp red
            UnreadDot(size = 10.dp, color = AppTheme.colors.primary) // bell dot — 10dp blue
        }
    }
}
