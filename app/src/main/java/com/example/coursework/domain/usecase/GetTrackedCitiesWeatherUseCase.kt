package com.example.coursework.domain.usecase

import com.example.coursework.domain.model.CityWeather
import com.example.coursework.domain.repository.WeatherRepository

class GetTrackedCitiesWeatherUseCase(
    private val repository: WeatherRepository
) {

    suspend operator fun invoke(): List<CityWeather> = repository.getTrackedCitiesWeather()
}
