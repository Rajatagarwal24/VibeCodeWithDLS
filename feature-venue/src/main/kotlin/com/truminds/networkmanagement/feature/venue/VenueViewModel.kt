package com.truminds.networkmanagement.feature.venue

import androidx.lifecycle.ViewModel
import com.truminds.networkmanagement.components.model.OrganisationItem
import com.truminds.networkmanagement.components.model.SubvenueItem
import com.truminds.networkmanagement.components.model.VenueItem
import com.truminds.networkmanagement.components.model.VenueStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class VenueStatusFilter(val label: String) {
    ALL("All"),
    ISSUES("Issues"),
    ONLINE("Online"),
    OFFLINE("Offline"),
}

data class VenueUiState(
    val searchQuery: String = "",
    val selectedStatusFilter: VenueStatusFilter = VenueStatusFilter.ALL,
    val organisations: List<OrganisationItem> = emptyList(),
    val venueStatuses: Map<String, VenueStatus> = emptyMap(),
    val expandedVenueIds: Set<String> = emptySet(),
) {
    val filteredOrganisations: List<OrganisationItem>
        get() = organisations.mapNotNull { org ->
            val matchingVenues = org.venues.filter { venue ->
                val matchesSearch = searchQuery.isBlank() ||
                    venue.name.contains(searchQuery, ignoreCase = true) ||
                    venue.subvenues.any { it.name.contains(searchQuery, ignoreCase = true) }

                val matchesStatus = when (selectedStatusFilter) {
                    VenueStatusFilter.ALL     -> true
                    VenueStatusFilter.ISSUES  -> venueStatuses[venue.id] == VenueStatus.ISSUES
                    VenueStatusFilter.ONLINE  -> venueStatuses[venue.id] == VenueStatus.ONLINE
                    VenueStatusFilter.OFFLINE -> venueStatuses[venue.id] == VenueStatus.OFFLINE
                }
                matchesSearch && matchesStatus
            }
            if (matchingVenues.isEmpty()) null else org.copy(venues = matchingVenues)
        }
}

class VenueViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        VenueUiState(
            organisations = mockOrganisations,
            venueStatuses = mockVenueStatuses,
        )
    )
    val uiState: StateFlow<VenueUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun selectStatusFilter(filter: VenueStatusFilter) {
        _uiState.value = _uiState.value.copy(selectedStatusFilter = filter)
    }

    fun toggleVenue(venueId: String) {
        val current = _uiState.value.expandedVenueIds
        val next = if (venueId in current) current - venueId else current + venueId
        _uiState.value = _uiState.value.copy(expandedVenueIds = next)
    }
}

// ---------------------------------------------------------------------------
// Mock data — replace with real repository calls in production
// ---------------------------------------------------------------------------
private val mockOrganisations = listOf(
    OrganisationItem(
        id = "o1",
        name = "Organisation 1",
        venues = listOf(
            VenueItem(
                id = "v1", name = "Venue 1",
                subvenues = listOf(SubvenueItem("sv1", "Sub-venue 1"), SubvenueItem("sv2", "Sub-venue 2")),
            ),
            VenueItem(
                id = "v2", name = "Venue 2",
                subvenues = listOf(SubvenueItem("sv3", "Sub-venue 3"), SubvenueItem("sv4", "Sub-venue 4")),
            ),
            VenueItem(
                id = "v3", name = "Venue 3",
                subvenues = listOf(SubvenueItem("sv5", "Sub-venue 5")),
            ),
            VenueItem(
                id = "v4", name = "Venue 4",
                subvenues = listOf(
                    SubvenueItem("sv6", "Sub-venue 6"),
                    SubvenueItem("sv7", "Sub-venue 7"),
                    SubvenueItem("sv8", "Sub-venue 8"),
                ),
            ),
        ),
    ),
    OrganisationItem(
        id = "o2",
        name = "Organisation 2",
        venues = listOf(
            VenueItem(
                id = "v5", name = "Venue 5",
                subvenues = listOf(SubvenueItem("sv9", "Sub-venue 9")),
            ),
            VenueItem(
                id = "v6", name = "Venue 6",
                subvenues = listOf(SubvenueItem("sv10", "Sub-venue 10")),
            ),
        ),
    ),
)

private val mockVenueStatuses = mapOf(
    "v1" to VenueStatus.ISSUES,
    "v2" to VenueStatus.ONLINE,
    "v3" to VenueStatus.OFFLINE,
    "v4" to VenueStatus.ONLINE,
    "v5" to VenueStatus.ISSUES,
    "v6" to VenueStatus.ONLINE,
)
