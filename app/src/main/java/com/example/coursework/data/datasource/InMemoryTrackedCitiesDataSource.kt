package com.example.coursework.data.datasource

import com.example.coursework.domain.model.TrackedCity

class InMemoryTrackedCitiesDataSource {

    private val trackedCities = listOf(
        TrackedCity(name = "Izhevsk", countryCode = "RU"),
        TrackedCity(name = "Moscow", countryCode = "RU"),
        TrackedCity(name = "Saint Petersburg", countryCode = "RU"),
        TrackedCity(name = "Kazan", countryCode = "RU"),
        TrackedCity(name = "Sochi", countryCode = "RU")
    )

    fun getTrackedCities(): List<TrackedCity> = trackedCities
}
