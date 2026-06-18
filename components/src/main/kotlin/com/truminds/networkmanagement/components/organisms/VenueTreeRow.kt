package com.truminds.networkmanagement.components.organisms

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truminds.networkmanagement.components.atoms.AppDivider
import com.truminds.networkmanagement.components.atoms.AppIcon
import com.truminds.networkmanagement.components.model.OrganisationItem
import com.truminds.networkmanagement.components.model.SubvenueItem
import com.truminds.networkmanagement.components.model.VenueItem
import com.truminds.networkmanagement.components.model.VenueStatus
import com.truminds.networkmanagement.components.molecules.StatusIssuesBadge
import com.truminds.networkmanagement.components.molecules.StatusOfflineBadge
import com.truminds.networkmanagement.components.molecules.StatusOnlineBadge
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import com.truminds.networkmanagement.designsystem.theme.AppShapes
import com.truminds.networkmanagement.designsystem.theme.AppSpacing
import com.truminds.networkmanagement.designsystem.theme.AppTheme
import com.truminds.networkmanagement.designsystem.theme.AppType

// ---------------------------------------------------------------------------
// VenueTreeRow — §3.2, §4.4, §4.5, §4 (Organisms)
//
// Three-level hierarchy: Organisation → Venue → Sub-venue.
//
// Interaction rules (§4.4 — written spec overrides Figma mockup):
//   Venue row tap  → expand child sub-venues INLINE (accordion). All four venue
//     rows behave this way, even though three of them show a push-navigation
//     chevron in the raw Figma layers. The written spec wins.
//   Sub-venue tap  → navigate to Sub-venue Detail page (§4.5, not yet designed).
//
// State management: [expandedVenueIds] lives in the screen's ViewModel as a
// StateFlow<Set<String>>. The screen flattens organisations into a LazyColumn
// item list using [venueTreeItems] (see extension below) and passes the expanded
// set down. The tree is NOT rendered via recursive Composable calls — it's a
// flat list fed to a single LazyColumn.
//
// Animation: AnimatedVisibility with expandVertically + fadeIn/fadeOut.
// ---------------------------------------------------------------------------

// ---------------------------------------------------------------------------
// Organisation section header — non-tappable, just a label
// ---------------------------------------------------------------------------
@Composable
fun OrgSectionHeader(name: String, modifier: Modifier = Modifier) {
    Text(
        text = name,
        style = AppType.titleMd,
        color = AppTheme.colors.textHeading,
        modifier = modifier.padding(
            horizontal = AppSpacing.s4,
            vertical = AppSpacing.s2,
        ),
    )
}

// ---------------------------------------------------------------------------
// Venue row — expandable card with status badge + chevron
// ---------------------------------------------------------------------------
@Composable
fun VenueRow(
    venue: VenueItem,
    status: VenueStatus,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    onSubvenueClick: (SubvenueItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = AppTheme.colors

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(AppShapes.md)
            .background(colors.surface, AppShapes.md)
            .border(1.dp, colors.borderDivider, AppShapes.md),
    ) {
        // Venue header row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(role = Role.Button, onClick = onToggle)
                .padding(horizontal = AppSpacing.s4, vertical = AppSpacing.s3),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = venue.name,
                style = AppType.titleMd,
                color = colors.textHeading,
                modifier = Modifier.weight(1f),
            )
            Spacer(modifier = Modifier.width(AppSpacing.s2))
            when (status) {
                VenueStatus.ONLINE  -> StatusOnlineBadge(outlined = true)
                VenueStatus.ISSUES  -> StatusIssuesBadge(outlined = true)
                VenueStatus.OFFLINE -> StatusOfflineBadge(outlined = true)
            }
            Spacer(modifier = Modifier.width(AppSpacing.s2))
            AppIcon(
                imageVector = if (isExpanded) IconTokens.ExpandLess else IconTokens.ExpandMore,
                contentDescription = if (isExpanded) "Collapse" else "Expand",
                tint = colors.textSecondary,
                modifier = Modifier.size(20.dp),
            )
        }

        // Child sub-venue rows — animated reveal
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit  = shrinkVertically() + fadeOut(),
        ) {
            Column {
                venue.subvenues.forEachIndexed { index, subvenue ->
                    if (index > 0 || true) AppDivider(modifier = Modifier.padding(horizontal = AppSpacing.s4))
                    SubvenueRow(
                        subvenue = subvenue,
                        onClick  = { onSubvenueClick(subvenue) },
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Sub-venue row — indented plain label, navigates on tap
// ---------------------------------------------------------------------------
@Composable
fun SubvenueRow(
    subvenue: SubvenueItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(role = Role.Button, onClick = onClick)
            .padding(
                start = AppSpacing.s6,   // indented to signal child level
                end   = AppSpacing.s4,
                top   = AppSpacing.s3,
                bottom = AppSpacing.s3,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = subvenue.name,
            style = AppType.bodyMd,
            color = AppTheme.colors.textSecondary,
        )
    }
}

// ---------------------------------------------------------------------------
// LazyListScope extension — adds all rows for one organisation block
// ---------------------------------------------------------------------------
fun LazyListScope.venueOrganisationBlock(
    org: OrganisationItem,
    venueStatuses: Map<String, VenueStatus>,
    expandedVenueIds: Set<String>,
    onToggleVenue: (String) -> Unit,
    onSubvenueClick: (SubvenueItem) -> Unit,
) {
    item(key = "org_${org.id}") {
        OrgSectionHeader(name = org.name)
    }
    org.venues.forEach { venue ->
        item(key = "venue_${venue.id}") {
            VenueRow(
                venue = venue,
                status = venueStatuses[venue.id] ?: VenueStatus.OFFLINE,
                isExpanded = venue.id in expandedVenueIds,
                onToggle = { onToggleVenue(venue.id) },
                onSubvenueClick = onSubvenueClick,
                modifier = Modifier.padding(horizontal = AppSpacing.s4, vertical = AppSpacing.s2),
            )
        }
    }
}

// ---------------------------------------------------------------------------
// Previews
// ---------------------------------------------------------------------------
@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun VenueRowExpandedPreview() {
    AppTheme {
        VenueRow(
            venue = VenueItem(
                id = "v1",
                name = "Venue 1",
                subvenues = listOf(
                    SubvenueItem("sv1", "Sub-venue 1"),
                    SubvenueItem("sv2", "Sub-venue 2"),
                ),
            ),
            status = VenueStatus.ISSUES,
            isExpanded = true,
            onToggle = {},
            onSubvenueClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF5F7FA)
@Composable
private fun VenueRowCollapsedPreview() {
    AppTheme {
        LazyColumn {
            venueOrganisationBlock(
                org = OrganisationItem(
                    id = "o1",
                    name = "Organisation 1",
                    venues = listOf(
                        VenueItem("v1", "Venue 1", listOf(SubvenueItem("sv1", "Sub-venue 1"), SubvenueItem("sv2", "Sub-venue 2"))),
                        VenueItem("v2", "Venue 2", listOf(SubvenueItem("sv3", "Sub-venue 3"))),
                    ),
                ),
                venueStatuses = mapOf("v1" to VenueStatus.ISSUES, "v2" to VenueStatus.ISSUES),
                expandedVenueIds = setOf("v1"),
                onToggleVenue = {},
                onSubvenueClick = {},
            )
        }
    }
}
