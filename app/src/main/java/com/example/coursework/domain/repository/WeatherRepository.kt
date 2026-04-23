package com.example.coursework.domain.repository

import com.example.coursework.domain.model.CityWeather

interface WeatherRepository {

    suspend fun getTrackedCitiesWeather(): List<CityWeather>
}
