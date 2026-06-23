package com.truminds.networkmanagement.feature.home

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.ViewModel
import com.truminds.networkmanagement.components.model.TrendData
import com.truminds.networkmanagement.designsystem.icons.IconTokens
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class HomeSeverityFilter(val label: String) {
    ALL("All"),
    CRITICAL("Critical"),
    MAJOR("Major"),
    MINOR("Minor"),
}

enum class DateRangeFilter(val label: String) {
    LAST_7_DAYS("Last 7 Days"),
    LAST_24_HOURS("Last 24 hours"),
    LAST_30_DAYS("Last 30 days"),
    CUSTOM("Custom"),
}

data class KpiItem(
    val id: String,
    val label: String,
    val value: String,
    val icon: ImageVector,
    /** Circle background for the 28dp KpiIconBadge (DESIGN_DNA §4.6). */
    val badgeBackground: Color,
    /** Icon glyph tint inside the KpiIconBadge — use semantic colour on pastel backgrounds. */
    val iconTint: Color,
    val trend: TrendData? = null,
)

data class HomeAlarmEntry(
    val id: String,
    val severity: HomeSeverityFilter,
    val timestamp: String,
    val headline: String,
    val description: String,
    val venueLabel: String,
    val isUnread: Boolean = false,
)

data class HomeUiState(
    val selectedSeverityFilter: HomeSeverityFilter = HomeSeverityFilter.ALL,
    val searchQuery: String = "",
    val selectedDateRange: DateRangeFilter = DateRangeFilter.LAST_7_DAYS,
    val kpiItems: List<KpiItem> = emptyList(),
    val alarms: List<HomeAlarmEntry> = emptyList(),
) {
    val filteredAlarms: List<HomeAlarmEntry>
        get() {
            val bySeverity = if (selectedSeverityFilter == HomeSeverityFilter.ALL) alarms
                             else alarms.filter { it.severity == selectedSeverityFilter }
            return if (searchQuery.isBlank()) bySeverity
                   else bySeverity.filter { it.headline.contains(searchQuery, ignoreCase = true) }
        }

    val severityTabCounts: Map<HomeSeverityFilter, Int>
        get() = HomeSeverityFilter.entries.associateWith { filter ->
            if (filter == HomeSeverityFilter.ALL) alarms.size
            else alarms.count { it.severity == filter }
        }
}

class HomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        HomeUiState(
            kpiItems = mockKpiItems,
            alarms = mockHomeAlarms,
        )
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun selectSeverityFilter(filter: HomeSeverityFilter) {
        _uiState.value = _uiState.value.copy(selectedSeverityFilter = filter)
    }

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(searchQuery = query)
    }

    fun selectDateRange(range: DateRangeFilter) {
        _uiState.value = _uiState.value.copy(selectedDateRange = range)
    }
}

// ---------------------------------------------------------------------------
// Mock data — replace with real repository calls in production
//
// KPI badge colours (DESIGN_DNA §4.6):
//   badgeBackground = pastel/subtle tint for the 28dp circle
//   iconTint        = matching semantic colour for the 16dp glyph
// ---------------------------------------------------------------------------
private val mockKpiItems = listOf(
    KpiItem(
        id = "active_alarms",
        label = "Active Alarms",
        value = "2/18",
        icon = IconTokens.KpiActiveAlarms,
        badgeBackground = Color(0xFFFFEBEE),  // severityCriticalSubtle
        iconTint        = Color(0xFFD32F2F),  // severityCritical
        trend = TrendData(percentage = "↑7.2%", isPositive = false),
    ),
    KpiItem(
        id = "online_infra",
        label = "Online Infra",
        value = "124/128",
        icon = IconTokens.KpiOnlineInfra,
        badgeBackground = Color(0xFFE8F5E9),  // statusOnlineSubtle
        iconTint        = Color(0xFF338137),  // statusOnline
    ),
    KpiItem(
        id = "wireless_clients",
        label = "Wireless Client",
        value = "1,243",
        icon = IconTokens.KpiWirelessClient,
        badgeBackground = Color(0xFFE8EFFC),  // filterChipActiveFill (primary tint)
        iconTint        = Color(0xFF3669CF),  // primary blue
        trend = TrendData(percentage = "↑2.1%", isPositive = true),
    ),
    KpiItem(
        id = "firmware_failed",
        label = "Firmware Failed",
        value = "3/128",
        icon = IconTokens.KpiFirmwareFailed,
        badgeBackground = Color(0xFFFAF0D6),  // DESIGN_DNA §4.6 specified amber tint
        iconTint        = Color(0xFFF57C00),  // severityMajor / warning amber
        trend = TrendData(percentage = "↑1", isPositive = false),
    ),
)

private val mockHomeAlarms = listOf(
    HomeAlarmEntry(
        id = "1",
        severity = HomeSeverityFilter.CRITICAL,
        timestamp = "12 mins ago",
        headline = "AAA server not responding",
        description = "Core switch CS-04 reported heartbeat loss in the primary data corridor.",
        venueLabel = "Venue 1",
        isUnread = true,
    ),
    HomeAlarmEntry(
        id = "2",
        severity = HomeSeverityFilter.MAJOR,
        timestamp = "12 mins ago",
        headline = "Node Connectivity Failure",
        description = "Node N-12 lost connectivity on the secondary uplink path.",
        venueLabel = "Venue 1",
    ),
    HomeAlarmEntry(
        id = "3",
        severity = HomeSeverityFilter.MINOR,
        timestamp = "12 mins ago",
        headline = "Interface utilisation warning",
        description = "Interface Gi0/1 on router R-03 exceeded 80% utilisation threshold.",
        venueLabel = "Venue 2",
    ),
)
