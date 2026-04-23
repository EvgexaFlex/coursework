package com.example.coursework.data.remote.api

import com.example.coursework.data.remote.dto.CityLookupResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiNinjasService {

    @GET("v1/city")
    suspend fun findCity(
        @Query("name") cityName: String,
        @Query("country") countryCode: String
    ): List<CityLookupResponseDto>
}
