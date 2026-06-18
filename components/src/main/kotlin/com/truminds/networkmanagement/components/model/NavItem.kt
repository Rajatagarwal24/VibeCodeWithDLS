package com.truminds.networkmanagement.components.model

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Represents one destination in the bottom navigation bar (§5.5).
 * Five fixed items: Home, Venue, Infra, Network, More.
 */
data class NavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
)
