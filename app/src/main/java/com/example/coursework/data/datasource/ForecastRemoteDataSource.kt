package com.example.coursework.data.datasource

import com.example.coursework.data.remote.api.OpenMeteoService
import com.example.coursework.data.remote.dto.WeatherForecastResponseDto

class ForecastRemoteDataSource(
    private val service: OpenMeteoService
) {

    suspend fun getForecast(
        latitude: Double,
        longitude: Double
    ): WeatherForecastResponseDto = service.getForecast(latitude = latitude, longitude = longitude)
}
