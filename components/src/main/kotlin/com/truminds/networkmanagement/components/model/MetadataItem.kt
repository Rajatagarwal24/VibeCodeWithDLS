package com.truminds.networkmanagement.components.model

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * A single icon + label pair shown in an alarm/notification card's metadata row.
 *
 * Home alarm cards show 1 item (location pin + venue name).
 * Notifications cards show 2 items (org icon + org name, location pin + venue name).
 * This difference is real and confirmed — do not merge into a single-item model. (§5.4 vs §5.8)
 */
data class MetadataItem(
    val icon: ImageVector,
    val label: String,
)
