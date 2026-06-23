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
// Avatar — DESIGN_DNA §2 (Avatar), DLS PL §1.3
//
// Circular user-initials badge in the top app bar on Home and Venue screens.
//
// CHANGED from v1:
//   • Background: was `colors.primary` (blue #3669CF) → now `colors.avatarBackground`
//     (#00B1B1 teal) — DESIGN_DNA §2 explicitly calls out the teal colour.
//   • Size default: was 32dp → now 40dp (matches Figma's 40×40dp avatar container).
// ---------------------------------------------------------------------------

/**
 * @param initials  Up to 2 characters (e.g. "JD"). Update per logged-in user.
 * @param size      Circle diameter. Default 40dp per Figma top-bar measurement.
 */
@Composable
fun Avatar(
    initials: String,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(AppTheme.colors.avatarBackground),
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
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AvatarPreview() {
    AppTheme {
        Avatar(initials = "JD")
    }
}
