package com.truminds.networkmanagement.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.components.model.MetadataItem
import com.truminds.networkmanagement.components.molecules.AppSearchBar
import com.truminds.networkmanagement.components.molecules.FilterTabItem
import com.truminds.networkmanagement.components.molecules.FilterTabRow
import com.truminds.networkmanagement.components.molecules.SeverityCriticalBadge
import com.truminds.networkmanagement.components.molecules.SeverityMajorBadge
import com.truminds.networkmanagement.components.molecules.SeverityMinorBadge
import com.truminds.networkmanagement.components.organisms.AlarmEntryCard
import com.truminds.networkmanagement.components.organisms.AppBottomNav
import com.truminds.networkmanagement.components.organisms.HomeTopBar
import com.truminds.networkmanagement.components.organisms.KpiCard
import com.truminds.networkmanagement.components.organisms.defaultNavItems
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// HomeScreen — §3.1, §4.1–§4.3
//
// Layout:
//   1. HomeTopBar (72dp)
//   2. LazyColumn (scrollable body):
//      a. KPI LazyRow — 4 cards, intentional horizontal overflow (§3.1 item 3)
//      b. Active Alarms grouped card (§3.1 items 4–7) — search + filter + cards
//         in a single bordered container
//      c. Venues with Active Alarms (§3.1 items 8–9) — date-range filter + chart
//   3. AppBottomNav (64dp, pinned to bottom)
//
// TrendChart is a placeholder Box — Canvas implementation deferred (§4.3).
// ---------------------------------------------------------------------------

@Composable
fun HomeScreen(
    onAlarmClick: (String) -> Unit = {},
    onBellClick: () -> Unit = {},
    onNavSelect: (String) -> Unit = {},
    viewModel: HomeViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background),
    ) {
        HomeTopBar(
            hasUnread = true,
            onBellClick = onBellClick,
        )

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.s4),
            contentPadding = PaddingValues(top = AppSpacing.s4, bottom = AppSpacing.s6),
        ) {
            // KPI row — start-only padding so 4th card overflows (§3.1 item 3)
            item {
                LazyRow(
                    contentPadding = PaddingValues(
                        start = AppSpacing.s4,
                        end = AppSpacing.s4,
                    ),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.s4),
                ) {
                    items(items = state.kpiItems, key = { it.id }) { kpi ->
                        val tint = when (kpi.iconRole) {
                            KpiIconRole.CRITICAL -> AppTheme.colors.severityCritical
                            KpiIconRole.MAJOR    -> AppTheme.colors.severityMajor
                            KpiIconRole.PRIMARY  -> AppTheme.colors.primary
                        }
                        KpiCard(
                            label = kpi.label,
                            value = kpi.value,
                            badgeIcon = {
                                AppIcon(
                                    imageVector = kpi.icon,
                                    contentDescription = null,
                                    tint = tint,
                                    modifier = Modifier.size(16.dp),
                                )
                            },
                            trend = kpi.trend,
                        )
                    }
                }
            }

            // Active Alarms grouped card region (§3.1 items 4–7)
            item {
                ActiveAlarmsSection(
                    state = state,
                    onSearchChange = viewModel::onSearchQueryChange,
                    onFilterSelect = viewModel::selectSeverityFilter,
                    onAlarmClick = onAlarmClick,
                    modifier = Modifier.padding(horizontal = AppSpacing.s4),
                )
            }

            // Venues with Active Alarms (§3.1 items 8–9)
            item {
                VenuesWithAlarmsSection(
                    selectedDateRange = state.selectedDateRange,
                    onDateRangeSelect = viewModel::selectDateRange,
                    modifier = Modifier.padding(horizontal = AppSpacing.s4),
                )
            }
        }

        AppBottomNav(
            items = defaultNavItems,
            selectedRoute = "home",
            onSelect = onNavSelect,
        )
    }
}

// ---------------------------------------------------------------------------
// Active Alarms section — search + filter tabs + alarm cards in one bordered card
// ---------------------------------------------------------------------------
@Composable
private fun ActiveAlarmsSection(
    state: HomeUiState,
    onSearchChange: (String) -> Unit,
    onFilterSelect: (HomeSeverityFilter) -> Unit,
    onAlarmClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = AppTheme.colors
    val counts = state.severityTabCounts
    val filterTabs = HomeSeverityFilter.entries.map { filter ->
        FilterTabItem(
            id = filter.name,
            label = "${filter.label} (${counts[filter] ?: 0})",
        )
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.s3),
    ) {
        Text(
            text = "Active Alarms",
            style = AppType.titleMd,
            color = colors.textHeading,
        )

        // Grouped container — all three sub-elements share a single border/surface
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface, AppShapes.md)
                .border(1.dp, colors.borderDivider, AppShapes.md)
                .padding(AppSpacing.s3),
            verticalArrangement = Arrangement.spacedBy(AppSpacing.s3),
        ) {
            AppSearchBar(
                placeholder = "Search Alarms",
                query = state.searchQuery,
                onQueryChange = onSearchChange,
            )

            FilterTabRow(
                tabs = filterTabs,
                selectedId = state.selectedSeverityFilter.name,
                onTabSelected = { id -> onFilterSelect(HomeSeverityFilter.valueOf(id)) },
            )

            state.filteredAlarms.forEach { alarm ->
                AlarmEntryCard(
                    badge = {
                        when (alarm.severity) {
                            HomeSeverityFilter.CRITICAL -> SeverityCriticalBadge()
                            HomeSeverityFilter.MAJOR    -> SeverityMajorBadge()
                            HomeSeverityFilter.MINOR    -> SeverityMinorBadge()
                            else                        -> SeverityMinorBadge()
                        }
                    },
                    timestamp = alarm.timestamp,
                    headline = alarm.headline,
                    description = alarm.description,
                    // Home variant: 1 metadata item (location only), no idPrefix (§5.4)
                    metadata = listOf(MetadataItem(icon = IconTokens.LocationPin, label = alarm.venueLabel)),
                    showUnreadDot = alarm.isUnread,
                    onClick = { onAlarmClick(alarm.id) },
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Venues with Active Alarms section — date range filter + trend chart
// ---------------------------------------------------------------------------
@Composable
private fun VenuesWithAlarmsSection(
    selectedDateRange: DateRangeFilter,
    onDateRangeSelect: (DateRangeFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    val dateRangeTabs = DateRangeFilter.entries.map { range ->
        FilterTabItem(id = range.name, label = range.label)
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(AppSpacing.s3),
    ) {
        Text(
            text = "Venues with Active Alarms",
            style = AppType.titleMd,
            color = AppTheme.colors.textHeading,
        )

        FilterTabRow(
            tabs = dateRangeTabs,
            selectedId = selectedDateRange.name,
            onTabSelected = { id -> onDateRangeSelect(DateRangeFilter.valueOf(id)) },
        )

        // TrendChart — Canvas implementation deferred (§4.3).
        // Replace this Box with the real chart composable in a follow-up pass.
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(AppTheme.colors.surface, AppShapes.md)
                .border(1.dp, AppTheme.colors.borderDivider, AppShapes.md),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "Trend Chart",
                style = AppType.bodyMd,
                color = AppTheme.colors.textMuted,
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA, heightDp = 917)
@Composable
private fun HomeScreenPreview() {
    AppTheme {
        HomeScreen()
    }
}
