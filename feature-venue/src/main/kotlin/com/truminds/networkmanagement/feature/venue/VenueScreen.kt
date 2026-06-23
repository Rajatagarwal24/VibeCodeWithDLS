package com.truminds.networkmanagement.feature.venue

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.truminds.networkmanagement.components.molecules.AppSearchBar
import com.truminds.networkmanagement.components.molecules.FilterTabItem
import com.truminds.networkmanagement.components.molecules.FilterTabRow
import com.truminds.networkmanagement.components.organisms.AppBottomNav
import com.truminds.networkmanagement.components.organisms.AppFab
import com.truminds.networkmanagement.components.organisms.VenueTopBar
import com.truminds.networkmanagement.components.organisms.defaultNavItems
import com.truminds.networkmanagement.components.organisms.venueOrganisationBlock
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppLayout
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme

// ---------------------------------------------------------------------------
// VenueScreen — §3.2, §4.4, §4.5
//
// Layout:
//   1. VenueTopBar (72dp)
//   2. LazyColumn (scrollable body):
//      a. AppSearchBar — "Search venue" placeholder
//      b. Status FilterTabRow — All / Issues / Online / Offline (icons on 3 active filters)
//      c. Venue tree (org headers + accordion venue rows)
//   3. AppBottomNav (64dp, pinned to bottom)
//   4. AppFab overlay at BottomEnd, above bottom nav (§3.2 item 6)
//
// Tree interaction rules (§4.4): venue row tap → inline expand/collapse.
// Sub-venue tap → navigate to Sub-venue Detail (§4.5, stub destination).
// ---------------------------------------------------------------------------

@Composable
fun VenueScreen(
    onSubvenueClick: (String) -> Unit = {},
    onBellClick: () -> Unit = {},
    onNavSelect: (String) -> Unit = {},
    onFabClick: () -> Unit = {},
    viewModel: VenueViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    val statusFilterTabs = VenueStatusFilter.entries.map { filter ->
        FilterTabItem(
            id = filter.name,
            label = filter.label,
            leadingIcon = when (filter) {
                VenueStatusFilter.ALL     -> null
                VenueStatusFilter.ISSUES  -> IconTokens.StatusIssues
                VenueStatusFilter.ONLINE  -> IconTokens.StatusOnline
                VenueStatusFilter.OFFLINE -> IconTokens.StatusOffline
            },
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppTheme.colors.background),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            VenueTopBar(
                hasUnread = true,
                onBellClick = onBellClick,
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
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
                        placeholder = "Search venue",
                        query = state.searchQuery,
                        onQueryChange = viewModel::onSearchQueryChange,
                    )
                }

                item {
                    FilterTabRow(
                        tabs = statusFilterTabs,
                        selectedId = state.selectedStatusFilter.name,
                        onTabSelected = { id ->
                            viewModel.selectStatusFilter(VenueStatusFilter.valueOf(id))
                        },
                    )
                }

                state.filteredOrganisations.forEach { org ->
                    venueOrganisationBlock(
                        org = org,
                        venueStatuses = state.venueStatuses,
                        expandedVenueIds = state.expandedVenueIds,
                        onToggleVenue = { viewModel.toggleVenue(it) },
                        onSubvenueClick = { onSubvenueClick(it.id) },
                    )
                }
            }

            AppBottomNav(
                items = defaultNavItems,
                selectedRoute = "venue",
                onSelect = onNavSelect,
            )
        }

        // FAB floats above the bottom nav with AppSpacing.s4 (16dp) gap on all sides
        AppFab(
            onClick = onFabClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = AppSpacing.s4,
                    bottom = AppLayout.bottomNavHeight + AppSpacing.s4,
                ),
        )
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA, heightDp = 917)
@Composable
private fun VenueScreenPreview() {
    AppTheme {
        VenueScreen()
    }
}
