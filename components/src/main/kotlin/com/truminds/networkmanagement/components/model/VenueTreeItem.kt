package com.truminds.networkmanagement.components.model

/** Leaf-level item in the venue hierarchy — tapping navigates to Sub-venue Detail (§4.5). */
data class SubvenueItem(
    val id: String,
    val name: String,
)

/** Mid-level item — expandable inline to reveal child sub-venues (§4.4). */
data class VenueItem(
    val id: String,
    val name: String,
    val subvenues: List<SubvenueItem>,
)

/** Top-level grouping label in the venue tree (§3.2). No tap action. */
data class OrganisationItem(
    val id: String,
    val name: String,
    val venues: List<VenueItem>,
)

/**
 * Flattened row model for the venue LazyColumn.
 * The ViewModel produces a List<VenueRow> from [OrganisationItem] + expandedVenueIds,
 * and the screen feeds this directly into LazyColumn without any UI-tree recursion.
 */
sealed class VenueRow {
    data class OrgHeader(val item: OrganisationItem) : VenueRow()
    data class Venue(val item: VenueItem, val isExpanded: Boolean, val statusBadgeType: VenueStatus) : VenueRow()
    data class Subvenue(val item: SubvenueItem, val parentVenueId: String) : VenueRow()
}

enum class VenueStatus { ONLINE, ISSUES, OFFLINE }
