package com.example.coursework.ui.main.artwork

import com.example.coursework.R

object WeatherArtworkCatalog {

    val artworks: List<WeatherArtwork> = listOf(
        WeatherArtwork(
            codes = setOf(0, 1),
            drawableResId = R.drawable.ic_weather_clear,
            descriptionResId = R.string.artwork_clear
        ),
        WeatherArtwork(
            codes = setOf(2, 3),
            drawableResId = R.drawable.ic_weather_cloudy,
            descriptionResId = R.string.artwork_cloudy
        ),
        WeatherArtwork(
            codes = setOf(45, 48),
            drawableResId = R.drawable.ic_weather_fog,
            descriptionResId = R.string.artwork_fog
        ),
        WeatherArtwork(
            codes = setOf(51, 53, 55, 56, 57, 61, 63, 65, 66, 67, 80, 81, 82),
            drawableResId = R.drawable.ic_weather_rain,
            descriptionResId = R.string.artwork_rain
        ),
        WeatherArtwork(
            codes = setOf(71, 73, 75, 77, 85, 86),
            drawableResId = R.drawable.ic_weather_snow,
            descriptionResId = R.string.artwork_snow
        ),
        WeatherArtwork(
            codes = setOf(95, 96, 99),
            drawableResId = R.drawable.ic_weather_storm,
            descriptionResId = R.string.artwork_storm
        )
    )
}
