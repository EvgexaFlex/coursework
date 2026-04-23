package com.example.coursework.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.coursework.domain.usecase.GetTrackedCitiesWeatherUseCase

class MainViewModelFactory(
    private val weatherUiMapper: WeatherUiMapper,
    private val getTrackedCitiesWeatherUseCase: GetTrackedCitiesWeatherUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MainViewModel(
            getTrackedCitiesWeatherUseCase = getTrackedCitiesWeatherUseCase,
            weatherUiMapper = weatherUiMapper
        ) as T
    }
}
