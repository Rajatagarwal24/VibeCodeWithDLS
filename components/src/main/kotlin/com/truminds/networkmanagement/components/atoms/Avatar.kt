package com.truminds.networkmanagement.components.atoms

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// Avatar — §4 (Component Analysis · Atoms)
//
// Circular user-initials badge shown in the top app bar on Home and Venue
// screens (§3.1 item 1, §3.2 item 1). Initials-only in this flow — image
// avatar is not used in any of the four in-scope screens.
//
// Static display only — no interactive states are specified for this atom.
// ---------------------------------------------------------------------------

/**
 * @param initials  Up to 2 characters shown inside the circle (e.g. "JD").
 * @param size      Circle diameter. Default 32dp — matches the top-app-bar usage.
 */
@Composable
fun Avatar(
    initials: String,
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(AppTheme.colors.primary),
    ) {
        Text(
            text = initials.take(2).uppercase(),
            style = AppType.labelMd,
            color = AppTheme.colors.onPrimary,
        )
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFF3669CF)
@Composable
private fun AvatarPreview() {
    AppTheme {
        Avatar(initials = "JD")
    }
}
