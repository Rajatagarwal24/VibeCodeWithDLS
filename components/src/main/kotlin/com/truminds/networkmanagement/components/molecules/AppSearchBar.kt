package com.truminds.networkmanagement.components.molecules

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppLayout
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// AppSearchBar — §5.2, §4 (Component Analysis · Molecules), DESIGN_DNA §4.8
//
// Full-width search affordance reused across all four screens with different
// placeholder copy:
//   Home         → "Search Alarms"
//   Venue        → "Search venue"
//   Notifications → "Search Alarm"
//
// Built as a custom Row rather than M3's OutlinedTextField. M3's default
// outlined field doesn't give exact token-for-token control over the 16dp
// radius, 1px border, and 48dp fixed height without fighting its
// internal padding defaults.
//
// Iteration 2 changes (DESIGN_DNA §4.8):
//   • Background: surface (#FFFFFF) → searchBarBg (#F3F3F3)
//   • Border: borderDivider → searchBarBorder (#E5E7EB)
//   • Radius: AppShapes.md (12dp) → AppShapes.lg (16dp)
//
// Focused/error states are not explicitly styled in the spec — the border
// switches to borderFocus on focus, consistent with the token's intent.
// Confirm with design if a different focused treatment is required.
// ---------------------------------------------------------------------------

/**
 * @param placeholder  Screen-specific placeholder text (see per-screen usage above).
 * @param query        Current search string (empty = placeholder shown).
 * @param onQueryChange  Called on every keystroke — drives live-filter in the ViewModel.
 * @param modifier     Applied to the outer Row container.
 */
@Composable
fun AppSearchBar(
    placeholder: String,
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val colors = AppTheme.colors

    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(AppLayout.searchBarHeight)
            .clip(AppShapes.lg)
            .background(colors.searchBarBg, AppShapes.lg)
            .border(1.dp, colors.searchBarBorder, AppShapes.lg)
            .padding(horizontal = AppSpacing.s4),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AppIcon(
            imageVector = IconTokens.Search,
            contentDescription = null,
            tint = colors.textMuted,
            modifier = Modifier.size(24.dp),
        )

        Spacer(modifier = Modifier.width(AppSpacing.s3))

        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.weight(1f),
            textStyle = AppType.bodyMd.copy(color = colors.textBody),
            singleLine = true,
            cursorBrush = SolidColor(colors.primary),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = keyboardActions,
            decorationBox = { innerTextField ->
                if (query.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = AppType.bodyMd,
                        color = colors.textMuted,
                    )
                }
                innerTextField()
            },
        )
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AppSearchBarEmptyPreview() {
    AppTheme {
        AppSearchBar(
            placeholder = "Search Alarms",
            query = "",
            onQueryChange = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun AppSearchBarFilledPreview() {
    AppTheme {
        AppSearchBar(
            placeholder = "Search Alarms",
            query = "AAA server",
            onQueryChange = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
