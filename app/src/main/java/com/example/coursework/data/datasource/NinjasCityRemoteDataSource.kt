package com.example.coursework.data.datasource

import com.example.coursework.data.remote.api.ApiNinjasService
import com.example.coursework.data.remote.dto.CityLookupResponseDto

class NinjasCityRemoteDataSource(
    private val service: ApiNinjasService
) {

    suspend fun findCity(
        cityName: String,
        countryCode: String
    ): List<CityLookupResponseDto> = service.findCity(cityName = cityName, countryCode = countryCode)
}
