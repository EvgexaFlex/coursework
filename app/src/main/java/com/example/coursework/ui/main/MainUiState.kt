package com.example.coursework.ui.main

data class MainUiState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val statusText: String = "",
    val footerText: String = "",
    val cityCards: List<CityWeatherCardUiModel> = emptyList(),
    val hasConfigurationIssue: Boolean = false,
    val showEmptyState: Boolean = false
)
