package com.truminds.networkmanagement.feature.notifications

import androidx.lifecycle.ViewModel
import com.truminds.networkmanagement.components.model.MetadataItem
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

enum class NotificationsTab { ACTIONABLES, HISTORICAL }

enum class SeverityFilter(val label: String) {
    ALL("All"),
    CRITICAL("Critical"),
    MAJOR("Major"),
    MINOR("Minor"),
}

data class AlarmEntryUiModel(
    val id: String,
    val severity: SeverityFilter?,   // null = resolved (Historical tab)
    val timestamp: String,
    val idPrefix: String,
    val headline: String,
    val description: String,
    val metadata: List<MetadataItem>,
    val isUnread: Boolean = false,
)

data class NotificationsUiState(
    val selectedTab: NotificationsTab = NotificationsTab.HISTORICAL,
    val selectedFilter: SeverityFilter = SeverityFilter.ALL,
    val searchQuery: String = "",
    val actionableAlarms: List<AlarmEntryUiModel> = emptyList(),
    val historicalAlarms: List<AlarmEntryUiModel> = emptyList(),
) {
    val filteredActionables: List<AlarmEntryUiModel>
        get() {
            val bySeverity = if (selectedFilter == SeverityFilter.ALL) actionableAlarms
                             else actionableAlarms.filter { it.severity?.name == selectedFilter.name }
            return if (searchQuery.isBlank()) bySeverity
                   else bySeverity.filter { it.headline.contains(searchQuery, ignoreCase = true) }
        }

    val filteredHistorical: List<AlarmEntryUiModel>
        get() = if (searchQuery.isBlank()) historicalAlarms
                else historicalAlarms.filter { it.headline.contains(searchQuery, ignoreCase = true) }

    val filterTabCounts: Map<SeverityFilter, Int>
        get() = SeverityFilter.entries.associateWith { filter ->
            if (filter == SeverityFilter.ALL) actionableAlarms.size
            else actionableAlarms.count { it.severity?.name == filter.name }
        }
}

class NotificationsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        NotificationsUiState(
            actionableAlarms = mockActionableAlarms,
            historicalAlarms = mockHistoricalAlarms,
        )
    )
    val uiState: StateFlow<NotificationsUiState> = _uiState.asStateFlow()

    fun selectTab(tab: NotificationsTab) {
        _uiState.value = _uiState.value.copy(selectedTab = tab, searchQuery = "")
    }

    fun selectFilter(filter: SeverityFilter) {
        _uiState.value = _uiState.value.copy(selectedFilter = filter)
    }

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }
}

// ---------------------------------------------------------------------------
// Mock data — replace with real repository calls in production
// ---------------------------------------------------------------------------
private val sharedMetadata = listOf(
    MetadataItem(icon = IconTokens.Organization, label = "Organisation 1"),
    MetadataItem(icon = IconTokens.LocationPin,  label = "Venue 1"),
)

private val mockActionableAlarms = listOf(
    AlarmEntryUiModel(
        id = "1", severity = SeverityFilter.CRITICAL, timestamp = "12 mins ago",
        idPrefix = "1383", headline = "AAA server not responding",
        description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
        metadata = sharedMetadata, isUnread = true,
    ),
    AlarmEntryUiModel(
        id = "2", severity = SeverityFilter.MAJOR, timestamp = "12 mins ago",
        idPrefix = "1384", headline = "Node Connectivity Failure",
        description = "Node N-12 lost connectivity on the secondary uplink path.",
        metadata = sharedMetadata,
    ),
    AlarmEntryUiModel(
        id = "3", severity = SeverityFilter.MAJOR, timestamp = "12 mins ago",
        idPrefix = "1385", headline = "Node Connectivity Failure",
        description = "Node N-15 lost connectivity on the secondary uplink path.",
        metadata = sharedMetadata,
    ),
    AlarmEntryUiModel(
        id = "4", severity = SeverityFilter.MINOR, timestamp = "12 mins ago",
        idPrefix = "1386", headline = "Interface utilisation warning",
        description = "Interface Gi0/1 on router R-03 exceeded 80% utilisation threshold.",
        metadata = sharedMetadata,
    ),
)

private val mockHistoricalAlarms = listOf(
    AlarmEntryUiModel(
        id = "5", severity = null, timestamp = "12 mins ago",
        idPrefix = "1383", headline = "AAA server not responding",
        description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
        metadata = sharedMetadata,
    ),
    AlarmEntryUiModel(
        id = "6", severity = null, timestamp = "12 mins ago",
        idPrefix = "1383", headline = "AAA server not responding",
        description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
        metadata = sharedMetadata,
    ),
    AlarmEntryUiModel(
        id = "7", severity = null, timestamp = "12 mins ago",
        idPrefix = "1383", headline = "AAA server not responding",
        description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
        metadata = sharedMetadata,
    ),
)
