package com.truminds.networkmanagement.feature.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.truminds.networkmanagement.components.molecules.FilterTabItem
import com.truminds.networkmanagement.components.molecules.FilterTabRow
import com.truminds.networkmanagement.components.molecules.SeverityCriticalBadge
import com.truminds.networkmanagement.components.molecules.SeverityMajorBadge
import com.truminds.networkmanagement.components.molecules.SeverityMinorBadge
import com.truminds.networkmanagement.components.molecules.TicketResolvedBadge
import com.truminds.networkmanagement.components.organisms.AlarmEntryCard
import com.truminds.networkmanagement.components.organisms.NotificationsTopBar
import com.truminds.networkmanagement.components.molecules.AppSearchBar
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.TabRowDefaults

// ---------------------------------------------------------------------------
// NotificationsScreen — §3.3, §3.4, §4.6, §4.7
// Validation checkpoint — Day 3
//
// Both tabs are implemented here. The Historical tab (simpler, no filter row)
// is the primary validation target: it proves the full token → component →
// screen pipeline works before tackling more complex screens.
//
// Tab behaviour:
//   Actionables — search bar + severity filter tabs with live counts + alarm cards
//   Historical  — search bar only (NO filter tabs — confirmed absent, not an omission §3.4 item 4)
//
// Navigation model (§4.8): how Notifications is reached (peer bottom-nav tab
// vs. bell-icon overlay) is UNRESOLVED. This screen is a standalone composable
// — wire it into NavGraph once the product decision is made.
// ---------------------------------------------------------------------------

@Composable
fun NotificationsScreen(
    onBackClick: () -> Unit,
    onAlarmClick: (String) -> Unit = {},
    viewModel: NotificationsViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background)
            .navigationBarsPadding(),
    ) {
        NotificationsTopBar(
            onBackClick = onBackClick,
            onSettingsClick = { /* TODO: settings destination unspecified §7 */ },
        )

        NotificationsTabRow(
            selectedTab = state.selectedTab,
            onTabSelected = viewModel::selectTab,
        )

        when (state.selectedTab) {
            NotificationsTab.ACTIONABLES -> ActionablesContent(
                state = state,
                onSearchChange = viewModel::onSearchQueryChange,
                onFilterSelect = viewModel::selectFilter,
                onAlarmClick = onAlarmClick,
            )
            NotificationsTab.HISTORICAL -> HistoricalContent(
                state = state,
                onSearchChange = viewModel::onSearchQueryChange,
                onAlarmClick = onAlarmClick,
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Tab row — Actionables / Historical with primary-color underline indicator
// ---------------------------------------------------------------------------
@Composable
private fun NotificationsTabRow(
    selectedTab: NotificationsTab,
    onTabSelected: (NotificationsTab) -> Unit,
) {
    val tabs = NotificationsTab.entries
    val selectedIndex = tabs.indexOf(selectedTab)
    val colors = AppTheme.colors

    TabRow(
        selectedTabIndex = selectedIndex,
        containerColor = colors.surface,
        contentColor = colors.primary,
        indicator = { tabPositions ->
            TabRowDefaults.SecondaryIndicator(
                modifier = Modifier.tabIndicatorOffset(tabPositions[selectedIndex]),
                color = colors.primary,
            )
        },
        divider = { androidx.compose.material3.HorizontalDivider(color = colors.borderDivider) },
        modifier = Modifier.fillMaxWidth(),
    ) {
        tabs.forEach { tab ->
            val isSelected = tab == selectedTab
            Tab(
                selected = isSelected,
                onClick = { onTabSelected(tab) },
                text = {
                    Text(
                        text = when (tab) {
                            NotificationsTab.ACTIONABLES -> "Actionables"
                            NotificationsTab.HISTORICAL  -> "Historical"
                        },
                        style = AppType.labelLg,
                        color = if (isSelected) colors.primary else colors.textBody,
                    )
                },
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Actionables tab content — search + severity filter + alarm list
// ---------------------------------------------------------------------------
@Composable
private fun ActionablesContent(
    state: NotificationsUiState,
    onSearchChange: (String) -> Unit,
    onFilterSelect: (SeverityFilter) -> Unit,
    onAlarmClick: (String) -> Unit,
) {
    val counts = state.filterTabCounts
    val filterTabs = SeverityFilter.entries.map { filter ->
        FilterTabItem(
            id = filter.name,
            label = "${filter.label} (${counts[filter] ?: 0})",
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = AppSpacing.s4,
            end = AppSpacing.s4,
            top = AppSpacing.s4,
            bottom = AppSpacing.s6,
        ),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.s3),
    ) {
        item {
            AppSearchBar(
                placeholder = "Search Alarm",
                query = state.searchQuery,
                onQueryChange = onSearchChange,
            )
        }

        item {
            FilterTabRow(
                tabs = filterTabs,
                selectedId = state.selectedFilter.name,
                onTabSelected = { id -> onFilterSelect(SeverityFilter.valueOf(id)) },
            )
        }

        items(items = state.filteredActionables, key = { it.id }) { alarm ->
            AlarmEntryCard(
                badge = {
                    when (alarm.severity) {
                        SeverityFilter.CRITICAL -> SeverityCriticalBadge()
                        SeverityFilter.MAJOR    -> SeverityMajorBadge()
                        SeverityFilter.MINOR    -> SeverityMinorBadge()
                        else                    -> TicketResolvedBadge()
                    }
                },
                timestamp = alarm.timestamp,
                idPrefix = alarm.idPrefix,
                headline = alarm.headline,
                description = alarm.description,
                metadata = alarm.metadata,
                showUnreadDot = alarm.isUnread,
                onClick = { onAlarmClick(alarm.id) },
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Historical tab content — search only, then resolved alarm cards
// No filter tabs — confirmed absent in the source file (§3.4 item 4)
// Gap between cards: s4 (16dp) — DESIGN_DNA §4.5 (was s3/12dp in Iteration 1)
// ---------------------------------------------------------------------------
@Composable
private fun HistoricalContent(
    state: NotificationsUiState,
    onSearchChange: (String) -> Unit,
    onAlarmClick: (String) -> Unit,
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = AppSpacing.s4,
            end = AppSpacing.s4,
            top = AppSpacing.s4,
            bottom = AppSpacing.s6,
        ),
        verticalArrangement = Arrangement.spacedBy(AppSpacing.s4),
    ) {
        item {
            AppSearchBar(
                placeholder = "Search Alarm",
                query = state.searchQuery,
                onQueryChange = onSearchChange,
            )
        }

        items(items = state.filteredHistorical, key = { it.id }) { alarm ->
            AlarmEntryCard(
                badge = { TicketResolvedBadge() },
                timestamp = alarm.timestamp,
                idPrefix = alarm.idPrefix,
                headline = alarm.headline,
                description = alarm.description,
                metadata = alarm.metadata,
                showUnreadDot = false,   // Historical cards never show an unread dot (§3.4 item 5)
                onClick = { onAlarmClick(alarm.id) },
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA, heightDp = 917)
@Composable
private fun NotificationsHistoricalPreview() {
    AppTheme {
        NotificationsScreen(onBackClick = {})
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA, heightDp = 917)
@Composable
private fun NotificationsActionablesPreview() {
    AppTheme {
        val vm = NotificationsViewModel().also { it.selectTab(NotificationsTab.ACTIONABLES) }
        NotificationsScreen(onBackClick = {}, viewModel = vm)
    }
}
