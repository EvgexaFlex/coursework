package com.example.coursework.ui.main.artwork

import com.example.coursework.R

object WeatherArtworkResolver {

    fun resolve(weatherCode: Int?): WeatherArtwork {
        return WeatherArtworkCatalog.artworks.firstOrNull { artwork ->
            weatherCode != null && artwork.codes.contains(weatherCode)
        } ?: WeatherArtwork(
            codes = emptySet(),
            drawableResId = R.drawable.ic_weather_cloudy,
            descriptionResId = R.string.artwork_cloudy
        )
    }
}
