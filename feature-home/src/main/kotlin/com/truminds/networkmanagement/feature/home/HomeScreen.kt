package com.truminds.networkmanagement.feature.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.truminds.networkmanagement.components.model.MetadataItem
import com.truminds.networkmanagement.components.molecules.AppSearchBar
import com.truminds.networkmanagement.components.molecules.FilterTabItem
import com.truminds.networkmanagement.components.molecules.FilterTabRow
import com.truminds.networkmanagement.components.molecules.SeverityCriticalBadge
import com.truminds.networkmanagement.components.molecules.SeverityMajorBadge
import com.truminds.networkmanagement.components.molecules.SeverityMinorBadge
import com.truminds.networkmanagement.components.organisms.AlarmCardVariant
import com.truminds.networkmanagement.components.organisms.AlarmEntryCard
import com.truminds.networkmanagement.components.organisms.AppBottomNav
import com.truminds.networkmanagement.components.organisms.HomeTopBar
import com.truminds.networkmanagement.components.organisms.KpiCard
import com.truminds.networkmanagement.components.organisms.KpiIconBadge
import com.truminds.networkmanagement.components.organisms.defaultNavItems
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// HomeScreen — §3.1, §4.1–§4.3, DESIGN_DNA §4.4/§4.6
//
// Layout (Iteration 2):
//   1. HomeTopBar (72dp)
//   2. LazyColumn (scrollable body):
//      a. "Welcome back!" greeting (headlineSm — DESIGN_DNA §4.1)
//      b. KPI LazyRow — 4 cards, intentional horizontal overflow (§3.1 item 3)
//      c. "Site Alarms" grouped card (renamed from "Active Alarms" — DESIGN_DNA §4.4)
//         + "View All" text link at the right of the section header
//         Section container shape: AppShapes.xl (24dp corner)
//      d. "Venues with Active Alarms" section — date-range filter + chart
//         Chart container shape: AppShapes.xl (24dp corner)
//   3. AppBottomNav (64dp, pinned to bottom)
//
// Section title style: titleSection (18sp SemiBold) per DESIGN_DNA §4.4.
// TrendChart is a placeholder Box — Canvas implementation deferred (§4.3).
// ---------------------------------------------------------------------------

@Composable
fun HomeScreen(
    onAlarmClick: (String) -> Unit = {},
    onBellClick: () -> Unit = {},
    onNavSelect: (String) -> Unit = {},
    onViewAllClick: () -> Unit = {},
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
            // "Welcome back!" greeting (DESIGN_DNA §4.1)
            item {
                Text(
                    text = "Welcome back!",
                    style = AppType.headlineSm,
                    color = AppTheme.colors.textHeading,
                    modifier = Modifier.padding(horizontal = AppSpacing.s4),
                )
            }

            // KPI row — start-only padding so 4th card bleeds off-screen (§3.1 item 3)
            item {
                LazyRow(
                    contentPadding = PaddingValues(
                        start = AppSpacing.s4,
                        end = AppSpacing.s4,
                    ),
                    horizontalArrangement = Arrangement.spacedBy(AppSpacing.s4),
                ) {
                    items(items = state.kpiItems, key = { it.id }) { kpi ->
                        KpiCard(
                            label = kpi.label,
                            value = kpi.value,
                            badgeIcon = {
                                KpiIconBadge(
                                    icon = kpi.icon,
                                    backgroundColor = kpi.badgeBackground,
                                    iconTint = kpi.iconTint,
                                )
                            },
                            trend = kpi.trend,
                        )
                    }
                }
            }

            // Site Alarms section — renamed from "Active Alarms" per DESIGN_DNA §4.4
            item {
                SiteAlarmsSection(
                    state = state,
                    onSearchChange = viewModel::onSearchQueryChange,
                    onFilterSelect = viewModel::selectSeverityFilter,
                    onAlarmClick = onAlarmClick,
                    onViewAllClick = onViewAllClick,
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
// Site Alarms section — search + filter tabs + alarm cards in one bordered card
// DESIGN_DNA §4.4: renamed from "Active Alarms"; section container 24dp radius
// ---------------------------------------------------------------------------
@Composable
private fun SiteAlarmsSection(
    state: HomeUiState,
    onSearchChange: (String) -> Unit,
    onFilterSelect: (HomeSeverityFilter) -> Unit,
    onAlarmClick: (String) -> Unit,
    onViewAllClick: () -> Unit,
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
        // Section header: title left, "View All" link right (DESIGN_DNA §4.4)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Site Alarms",
                style = AppType.titleSection,
                color = colors.textHeading,
            )
            Text(
                text = "View All",
                style = AppType.labelLg,
                color = colors.textLink,
                modifier = Modifier.clickable(role = Role.Button, onClick = onViewAllClick),
            )
        }

        // Grouped container — all three sub-elements share a single border/surface
        // Shape: AppShapes.xl (24dp) per DESIGN_DNA §4.4
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(colors.surface, AppShapes.xl)
                .border(1.dp, colors.borderDivider, AppShapes.xl)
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
                    // HOME variant: venue shown inline in header row (DLS PL §P-07)
                    metadata = listOf(MetadataItem(icon = IconTokens.LocationPin, label = alarm.venueLabel)),
                    variant = AlarmCardVariant.HOME,
                    showUnreadDot = alarm.isUnread,
                    onClick = { onAlarmClick(alarm.id) },
                )
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Venues with Active Alarms section — date range filter + trend chart
// Shape: AppShapes.xl (24dp) per DESIGN_DNA §4.4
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
            style = AppType.titleSection,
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
                .background(AppTheme.colors.surface, AppShapes.xl)
                .border(1.dp, AppTheme.colors.borderDivider, AppShapes.xl),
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
