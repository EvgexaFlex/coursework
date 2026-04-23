package com.example.coursework.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WeatherDailyDto(
    val time: List<String>,
    @SerializedName("weather_code") val weatherCode: List<Int>,
    @SerializedName("temperature_2m_max") val temperature2mMax: List<Double>,
    @SerializedName("temperature_2m_min") val temperature2mMin: List<Double>,
    @SerializedName("wind_speed_10m_max") val windSpeed10mMax: List<Double>
)
