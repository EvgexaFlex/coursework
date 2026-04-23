package com.example.coursework.data.repository

import com.example.coursework.data.datasource.ForecastRemoteDataSource
import com.example.coursework.data.datasource.InMemoryTrackedCitiesDataSource
import com.example.coursework.data.datasource.NinjasCityRemoteDataSource
import com.example.coursework.data.remote.dto.WeatherDailyDto
import com.example.coursework.domain.model.CityCoordinates
import com.example.coursework.domain.model.CityWeather
import com.example.coursework.domain.model.DailyForecast
import com.example.coursework.domain.model.TrackedCity
import com.example.coursework.domain.model.WeatherLoadStatus
import com.example.coursework.domain.repository.WeatherRepository
import java.io.IOException
import kotlinx.coroutines.async
import kotlinx.coroutines.supervisorScope
import retrofit2.HttpException

class WeatherRepositoryImpl(
    private val apiKey: String,
    private val trackedCitiesDataSource: InMemoryTrackedCitiesDataSource,
    private val cityRemoteDataSource: NinjasCityRemoteDataSource,
    private val forecastRemoteDataSource: ForecastRemoteDataSource
) : WeatherRepository {

    override suspend fun getTrackedCitiesWeather(): List<CityWeather> {
        val trackedCities = trackedCitiesDataSource.getTrackedCities()

        if (apiKey.isBlank()) {
            return trackedCities.map(::createMissingKeyWeather)
        }

        return supervisorScope {
            trackedCities
                .map { trackedCity ->
                    async { loadTrackedCityWeather(trackedCity) }
                }
                .map { deferred -> deferred.await() }
        }
    }

    private suspend fun loadTrackedCityWeather(trackedCity: TrackedCity): CityWeather {
        return try {
            val cityResult = cityRemoteDataSource.findCity(
                cityName = trackedCity.name,
                countryCode = trackedCity.countryCode
            ).firstOrNull()

            if (cityResult == null) {
                createFailedWeather(trackedCity, WeatherLoadStatus.CITY_NOT_FOUND)
            } else {
                val forecast = forecastRemoteDataSource.getForecast(
                    latitude = cityResult.latitude,
                    longitude = cityResult.longitude
                )

                CityWeather(
                    trackedCity = trackedCity,
                    coordinates = CityCoordinates(
                        latitude = forecast.latitude,
                        longitude = forecast.longitude
                    ),
                    timezone = forecast.timezone,
                    currentTemperatureCelsius = forecast.current.temperature2m,
                    apparentTemperatureCelsius = forecast.current.apparentTemperature,
                    weatherCode = forecast.current.weatherCode,
                    windSpeedKmh = forecast.current.windSpeed10m,
                    updatedAt = forecast.current.time,
                    dailyForecasts = forecast.daily.toDailyForecasts(),
                    status = WeatherLoadStatus.SUCCESS
                )
            }
        } catch (_: IOException) {
            createFailedWeather(trackedCity, WeatherLoadStatus.NETWORK_ERROR)
        } catch (exception: HttpException) {
            val status = if (exception.code() in 500..599) {
                WeatherLoadStatus.SERVER_ERROR
            } else {
                WeatherLoadStatus.NETWORK_ERROR
            }

            createFailedWeather(trackedCity, status)
        } catch (_: Exception) {
            createFailedWeather(trackedCity, WeatherLoadStatus.SERVER_ERROR)
        }
    }

    private fun createMissingKeyWeather(trackedCity: TrackedCity): CityWeather {
        return createFailedWeather(trackedCity, WeatherLoadStatus.MISSING_API_KEY)
    }

    private fun createFailedWeather(
        trackedCity: TrackedCity,
        status: WeatherLoadStatus
    ): CityWeather {
        return CityWeather(
            trackedCity = trackedCity,
            coordinates = null,
            timezone = null,
            currentTemperatureCelsius = null,
            apparentTemperatureCelsius = null,
            weatherCode = null,
            windSpeedKmh = null,
            updatedAt = null,
            dailyForecasts = emptyList(),
            status = status
        )
    }

    private fun WeatherDailyDto.toDailyForecasts(): List<DailyForecast> {
        return time.indices.map { index ->
            DailyForecast(
                date = time[index],
                weatherCode = weatherCode[index],
                minTemperatureCelsius = temperature2mMin[index],
                maxTemperatureCelsius = temperature2mMax[index],
                maxWindSpeedKmh = windSpeed10mMax[index]
            )
        }
    }
}
