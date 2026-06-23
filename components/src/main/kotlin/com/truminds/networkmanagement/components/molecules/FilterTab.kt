package com.truminds.networkmanagement.components.molecules

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// FilterTab — §5.3, §4 (Component Analysis · Molecules), DESIGN_DNA §4.3
//
// Single-select pill chip for severity, status, or date-range filtering.
// Used in three contexts across the four screens:
//   Home (severity)     — "All", "Critical", "Major", "Minor"
//   Home (date-range)   — "Last 7 Days", "Last 24 hours", "Last 30 days", "Custom"
//   Venue (status)      — "All", "Issues", "Online", "Offline" (these three have leading icons)
//   Notifications       — "All (4)", "Critical (1)", "Major (2)", "Minor (1)"
//
// Wrap a row of tabs in FilterTabRow (below) which handles LazyRow overflow —
// Home's date-range row has 4 tabs including "Custom" which pushes past 412dp.
//
// States (Iteration 2 — uses exact Figma chip colours, not computed alpha):
//   Inactive — transparent fill, filterChipInactiveBorder, filterChipInactiveText
//   Active   — filterChipActiveFill (#E8EFFC), filterChipActiveBorder (#2A56AD)
//
// Icon gap: 8dp (s2) — DESIGN_DNA §4.3 "--spacing-chip-icon-gap"
// ---------------------------------------------------------------------------

/**
 * @param label        Tab label text. For Notifications tabs, include count e.g. "Critical (1)".
 * @param selected     Whether this tab is the currently active one.
 * @param onClick      Called when this tab is tapped.
 * @param leadingIcon  Optional 18dp icon shown before the label (used on Venue status tabs).
 */
@Composable
fun FilterTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
) {
    val colors = AppTheme.colors

    val borderColor     = if (selected) colors.filterChipActiveBorder else colors.filterChipInactiveBorder
    val contentColor    = if (selected) colors.filterChipActiveBorder else colors.filterChipInactiveText
    val containerColor  = if (selected) colors.filterChipActiveFill else androidx.compose.ui.graphics.Color.Transparent

    Row(
        modifier = modifier
            .clip(AppShapes.md)
            .background(containerColor)
            .border(1.dp, borderColor, AppShapes.md)
            .clickable(role = Role.Tab, onClick = onClick)
            .padding(horizontal = AppSpacing.s4, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        leadingIcon?.let { icon ->
            AppIcon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(AppSpacing.s2))
        }

        Text(
            text = label,
            style = AppType.labelLg,
            color = contentColor,
        )
    }
}

// ---------------------------------------------------------------------------
// FilterTabRow — wraps a list of tabs in a horizontally-scrollable LazyRow
//
// Use this composable at screen level, not a plain Row inside horizontalScroll.
// LazyRow is preferred because the tab count is variable and Home's date-range
// row is confirmed to push past the 412dp frame width (§5.3).
// ---------------------------------------------------------------------------

data class FilterTabItem(
    val id: String,
    val label: String,
    val leadingIcon: ImageVector? = null,
)

/**
 * @param tabs        List of tab definitions. The order is the display order.
 * @param selectedId  The [FilterTabItem.id] of the currently active tab.
 * @param onTabSelected  Called with the tapped tab's [FilterTabItem.id].
 */
@Composable
fun FilterTabRow(
    tabs: List<FilterTabItem>,
    selectedId: String,
    onTabSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(AppSpacing.s3),
        contentPadding = PaddingValues(horizontal = 0.dp),
    ) {
        items(items = tabs, key = { it.id }) { tab ->
            FilterTab(
                label = tab.label,
                selected = tab.id == selectedId,
                onClick = { onTabSelected(tab.id) },
                leadingIcon = tab.leadingIcon,
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun FilterTabActivePreview() {
    AppTheme {
        Row(modifier = Modifier.padding(16.dp)) {
            FilterTab(label = "All", selected = true, onClick = {})
            Spacer(modifier = Modifier.width(8.dp))
            FilterTab(label = "Critical", selected = false, onClick = {})
            Spacer(modifier = Modifier.width(8.dp))
            FilterTab(label = "Major", selected = false, onClick = {})
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun FilterTabWithIconPreview() {
    AppTheme {
        Row(modifier = Modifier.padding(16.dp)) {
            FilterTab(label = "All", selected = true, onClick = {})
            Spacer(modifier = Modifier.width(8.dp))
            FilterTab(label = "Issues", selected = false, onClick = {}, leadingIcon = IconTokens.StatusIssues)
            Spacer(modifier = Modifier.width(8.dp))
            FilterTab(label = "Online", selected = false, onClick = {}, leadingIcon = IconTokens.StatusOnline)
            Spacer(modifier = Modifier.width(8.dp))
            FilterTab(label = "Offline", selected = false, onClick = {}, leadingIcon = IconTokens.StatusOffline)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun FilterTabRowPreview() {
    AppTheme {
        FilterTabRow(
            tabs = listOf(
                FilterTabItem("all", "All (4)"),
                FilterTabItem("critical", "Critical (1)"),
                FilterTabItem("major", "Major (2)"),
                FilterTabItem("minor", "Minor (1)"),
            ),
            selectedId = "all",
            onTabSelected = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
