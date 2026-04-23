package com.example.coursework.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WeatherCurrentDto(
    val time: String,
    val interval: Int,
    @SerializedName("temperature_2m") val temperature2m: Double,
    @SerializedName("apparent_temperature") val apparentTemperature: Double,
    @SerializedName("weather_code") val weatherCode: Int,
    @SerializedName("wind_speed_10m") val windSpeed10m: Double
)
