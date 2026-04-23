package com.example.coursework.domain.model

data class CityWeather(
    val trackedCity: TrackedCity,
    val coordinates: CityCoordinates?,
    val timezone: String?,
    val currentTemperatureCelsius: Double?,
    val apparentTemperatureCelsius: Double?,
    val weatherCode: Int?,
    val windSpeedKmh: Double?,
    val updatedAt: String?,
    val dailyForecasts: List<DailyForecast>,
    val status: WeatherLoadStatus
)
