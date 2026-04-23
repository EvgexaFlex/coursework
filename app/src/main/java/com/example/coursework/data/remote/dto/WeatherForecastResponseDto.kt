package com.example.coursework.data.remote.dto

data class WeatherForecastResponseDto(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: WeatherCurrentDto,
    val daily: WeatherDailyDto
)
