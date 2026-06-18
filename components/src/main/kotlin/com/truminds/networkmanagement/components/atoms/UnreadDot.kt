package com.truminds.networkmanagement.components.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.designsystem.theme.AppTheme

// ---------------------------------------------------------------------------
// UnreadDot — §4 (Component Analysis · Atoms)
//
// 8×8dp filled circle in severityCritical red. Signals "newest/unread" on
// the most recent alarm card on the Home screen (§3.1 item 7) and on
// Notifications cards (§5.8).
//
// Visibility is controlled by the caller via conditional rendering:
//   if (showUnreadDot) UnreadDot()
// This is NOT an animated toggle — the spec specifies present/absent only.
// ---------------------------------------------------------------------------
@Composable
fun UnreadDot(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(8.dp)
            .background(
                color = AppTheme.colors.severityCritical,
                shape = CircleShape,
            )
    )
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun UnreadDotPreview() {
    AppTheme {
        UnreadDot()
    }
}
