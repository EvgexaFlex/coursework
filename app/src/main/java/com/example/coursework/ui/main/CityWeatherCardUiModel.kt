package com.example.coursework.ui.main

data class CityWeatherCardUiModel(
    val cityName: String,
    val countryCode: String,
    val temperatureText: String,
    val feelsLikeText: String,
    val highLowText: String,
    val windText: String,
    val outlookText: String,
    val statusText: String,
    val coordinatesText: String,
    val iconDescription: String,
    val artworkResId: Int
)
