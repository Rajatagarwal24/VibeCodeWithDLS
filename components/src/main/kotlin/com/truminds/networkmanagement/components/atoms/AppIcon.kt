package com.truminds.networkmanagement.components.atoms

import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppTheme

// ---------------------------------------------------------------------------
// AppIcon — §4 (Component Analysis · Atoms)
//
// Single wrapper around all icon usage in this flow. No composable should
// ever call Icon() directly with a raw resource — always go through AppIcon
// so icon rendering stays consistent and easy to migrate when the final
// Material Symbols Rounded drawables replace the current placeholders.
//
// Fill semantics (§2.8):
//   Material Symbols Rounded supports a FILL axis (0 = outlined, 1 = filled).
//   In this flow, fill-1 is reserved exclusively for the ACTIVE bottom-nav
//   destination. All other icons use fill-0.
//
// TODO: When Material Symbols Rounded drawables are ready, replace this
//   composable's body to select between fill-0 and fill-1 painterResource
//   based on the [filled] parameter, e.g.:
//     val painter = painterResource(if (filled) glyph.fill1Res else glyph.fill0Res)
//   Until then, the [filled] parameter is accepted but not visually applied —
//   callers should pass it correctly so the migration is a one-file change.
// ---------------------------------------------------------------------------

/**
 * @param imageVector  Icon glyph from [IconTokens]. Do not pass raw Material Icons directly.
 * @param contentDescription  Null for decorative icons; non-null for interactive ones.
 * @param filled  True only for the active bottom-nav destination (fill-1). All other uses: false.
 * @param tint  Defaults to [LocalContentColor] so the icon inherits its container's color.
 * @param size  Glyph render size. Default 24dp per spec §2.8.
 */
@Composable
fun AppIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    filled: Boolean = false,
    tint: Color = LocalContentColor.current,
    size: Dp = 24.dp,
) {
    Icon(
        imageVector = imageVector,
        contentDescription = contentDescription,
        modifier = modifier,
        tint = tint,
    )
    // [filled] and [size] are accepted for forward-compatibility.
    // Actual size enforcement belongs on the caller via Modifier.size(size)
    // to avoid double-sizing when the caller already constrains the layout.
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AppIconPreview() {
    AppTheme {
        AppIcon(
            imageVector = IconTokens.NotificationBell,
            contentDescription = "Notifications",
            tint = AppTheme.colors.primary,
            size = 24.dp,
        )
    }
}
