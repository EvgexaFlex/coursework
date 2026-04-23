package com.example.coursework

import com.example.coursework.data.datasource.ForecastRemoteDataSource
import com.example.coursework.data.datasource.InMemoryTrackedCitiesDataSource
import com.example.coursework.data.datasource.NinjasCityRemoteDataSource
import com.example.coursework.data.remote.api.ApiNinjasAuthInterceptor
import com.example.coursework.data.remote.api.ApiNinjasService
import com.example.coursework.data.remote.api.OpenMeteoService
import com.example.coursework.data.repository.WeatherRepositoryImpl
import com.example.coursework.domain.repository.WeatherRepository
import com.example.coursework.domain.usecase.GetTrackedCitiesWeatherUseCase
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val apiNinjasClient = OkHttpClient.Builder()
        .addInterceptor(ApiNinjasAuthInterceptor(BuildConfig.API_NINJAS_KEY))
        .addInterceptor(loggingInterceptor)
        .build()

    private val openMeteoClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val apiNinjasRetrofit = Retrofit.Builder()
        .baseUrl("https://api.api-ninjas.com/")
        .client(apiNinjasClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val openMeteoRetrofit = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .client(openMeteoClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiNinjasService = apiNinjasRetrofit.create(ApiNinjasService::class.java)
    private val openMeteoService = openMeteoRetrofit.create(OpenMeteoService::class.java)

    private val trackedCitiesDataSource = InMemoryTrackedCitiesDataSource()
    private val cityRemoteDataSource = NinjasCityRemoteDataSource(apiNinjasService)
    private val forecastRemoteDataSource = ForecastRemoteDataSource(openMeteoService)

    val weatherRepository: WeatherRepository = WeatherRepositoryImpl(
        apiKey = BuildConfig.API_NINJAS_KEY,
        trackedCitiesDataSource = trackedCitiesDataSource,
        cityRemoteDataSource = cityRemoteDataSource,
        forecastRemoteDataSource = forecastRemoteDataSource
    )

    val getTrackedCitiesWeatherUseCase = GetTrackedCitiesWeatherUseCase(weatherRepository)
}
