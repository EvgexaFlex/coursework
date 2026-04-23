package com.example.coursework.ui.main

import android.content.res.Resources
import com.example.coursework.R
import com.example.coursework.domain.model.CityWeather
import com.example.coursework.domain.model.DailyForecast
import com.example.coursework.domain.model.WeatherLoadStatus
import com.example.coursework.ui.main.artwork.WeatherArtworkResolver
import java.text.SimpleDateFormat
import java.util.Locale

class WeatherUiMapper(
    private val resources: Resources
) {

    private val outputDateFormatter = SimpleDateFormat("dd MMM", Locale.getDefault())

    fun map(cityWeatherList: List<CityWeather>): MainUiState {
        val cityCards = cityWeatherList.map(::toCardUiModel)
        val hasConfigurationIssue = cityWeatherList.any { it.status == WeatherLoadStatus.MISSING_API_KEY }
        val successfulCount = cityWeatherList.count { it.status == WeatherLoadStatus.SUCCESS }
        val totalCount = cityWeatherList.size

        val statusText = resources.getString(
            if (successfulCount == totalCount && totalCount > 0) {
                R.string.status_all_good
            } else {
                R.string.status_partial
            },
            successfulCount,
            totalCount
        )

        val footerText = if (hasConfigurationIssue) {
            resources.getString(R.string.footer_setup_hint)
        } else {
            resources.getString(R.string.footer_data_sources)
        }

        return MainUiState(
            isLoading = false,
            isRefreshing = false,
            statusText = statusText,
            footerText = footerText,
            cityCards = cityCards,
            hasConfigurationIssue = hasConfigurationIssue,
            showEmptyState = cityCards.isEmpty()
        )
    }

    private fun toCardUiModel(cityWeather: CityWeather): CityWeatherCardUiModel {
        val artwork = WeatherArtworkResolver.resolve(cityWeather.weatherCode)
        val firstForecast = cityWeather.dailyForecasts.firstOrNull()

        return CityWeatherCardUiModel(
            cityName = cityWeather.trackedCity.name,
            countryCode = cityWeather.trackedCity.countryCode,
            temperatureText = cityWeather.currentTemperatureCelsius?.let(::formatTemperature)
                ?: resources.getString(R.string.placeholder_temperature),
            feelsLikeText = cityWeather.apparentTemperatureCelsius?.let {
                resources.getString(R.string.feels_like_value, formatTemperature(it))
            } ?: statusMessage(cityWeather.status),
            highLowText = firstForecast?.let(::formatHighLow)
                ?: resources.getString(R.string.placeholder_high_low),
            windText = cityWeather.windSpeedKmh?.let {
                resources.getString(R.string.wind_value, resources.getString(R.string.speed_kmh, it))
            } ?: resources.getString(R.string.wind_unavailable),
            outlookText = formatOutlook(cityWeather.dailyForecasts),
            statusText = statusMessage(cityWeather.status),
            coordinatesText = cityWeather.coordinates?.let {
                resources.getString(
                    R.string.coordinates_value,
                    resources.getString(R.string.coordinate_number, it.latitude),
                    resources.getString(R.string.coordinate_number, it.longitude)
                )
            } ?: resources.getString(R.string.coordinates_unavailable),
            iconDescription = resources.getString(artwork.descriptionResId),
            artworkResId = artwork.drawableResId
        )
    }

    private fun formatTemperature(value: Double): String {
        return resources.getString(R.string.temperature_value, value)
    }

    private fun formatHighLow(forecast: DailyForecast): String {
        return resources.getString(
            R.string.high_low_value,
            formatTemperature(forecast.maxTemperatureCelsius),
            formatTemperature(forecast.minTemperatureCelsius)
        )
    }

    private fun formatOutlook(dailyForecasts: List<DailyForecast>): String {
        val nextDays = dailyForecasts.drop(1).take(2)
        if (nextDays.isEmpty()) {
            return resources.getString(R.string.outlook_unavailable)
        }

        return nextDays.joinToString(
            separator = resources.getString(R.string.outlook_separator),
            prefix = resources.getString(R.string.outlook_prefix)
        ) { forecast ->
            resources.getString(
                R.string.outlook_item,
                forecastDayLabel(forecast.date),
                forecast.maxTemperatureCelsius,
                forecast.minTemperatureCelsius
            )
        }
    }

    private fun forecastDayLabel(rawDate: String): String {
        return try {
            val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(rawDate)
            parsed?.let { outputDateFormatter.format(it) } ?: rawDate
        } catch (_: Exception) {
            rawDate
        }
    }

    private fun statusMessage(status: WeatherLoadStatus): String {
        val stringResId = when (status) {
            WeatherLoadStatus.SUCCESS -> R.string.status_card_ready
            WeatherLoadStatus.MISSING_API_KEY -> R.string.status_missing_key
            WeatherLoadStatus.CITY_NOT_FOUND -> R.string.status_city_not_found
            WeatherLoadStatus.NETWORK_ERROR -> R.string.status_network_error
            WeatherLoadStatus.SERVER_ERROR -> R.string.status_server_error
        }

        return resources.getString(stringResId)
    }
}
