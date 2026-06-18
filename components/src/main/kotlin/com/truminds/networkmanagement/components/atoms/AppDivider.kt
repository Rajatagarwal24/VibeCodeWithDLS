package com.truminds.networkmanagement.components.atoms

import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.designsystem.theme.AppTheme

// ---------------------------------------------------------------------------
// AppDivider — §4 (Component Analysis · Atoms)
//
// 1dp hairline rule in borderDivider. Used:
//   - Between a venue tree row's header and its indented child rows (§3.2)
//   - As card borders and row separators generally (§2.2)
// ---------------------------------------------------------------------------
@Composable
fun AppDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier  = modifier,
        thickness = 1.dp,
        color     = AppTheme.colors.borderDivider,
    )
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AppDividerPreview() {
    AppTheme {
        AppDivider()
    }
}
