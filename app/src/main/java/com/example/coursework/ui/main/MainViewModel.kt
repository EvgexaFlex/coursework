package com.example.coursework.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.coursework.domain.usecase.GetTrackedCitiesWeatherUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val getTrackedCitiesWeatherUseCase: GetTrackedCitiesWeatherUseCase,
    private val weatherUiMapper: WeatherUiMapper
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun refreshWeather() {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = currentState.cityCards.isEmpty(),
                    isRefreshing = currentState.cityCards.isNotEmpty()
                )
            }

            val weather = getTrackedCitiesWeatherUseCase()
            _uiState.value = weatherUiMapper.map(weather)
        }
    }
}
