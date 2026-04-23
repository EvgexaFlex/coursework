package com.example.coursework.domain.model

data class DailyForecast(
    val date: String,
    val weatherCode: Int,
    val minTemperatureCelsius: Double,
    val maxTemperatureCelsius: Double,
    val maxWindSpeedKmh: Double
)
