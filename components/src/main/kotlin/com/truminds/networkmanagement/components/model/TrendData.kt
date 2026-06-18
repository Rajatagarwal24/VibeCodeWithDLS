package com.truminds.networkmanagement.components.model

/**
 * Optional trend delta shown on KPI cards (§5.1).
 * Not all KPI cards show a trend — "Firmware Failed" and "Wireless Client" omit it.
 *
 * @param percentage  Display string, e.g. "7.2%" (include the % symbol).
 * @param isPositive  True = good direction (green), false = bad direction (critical-red).
 *                    Interpretation is metric-specific: an increase in "Online Infra" is
 *                    positive; an increase in "Active Alarms" is negative.
 */
data class TrendData(
    val percentage: String,
    val isPositive: Boolean,
)
