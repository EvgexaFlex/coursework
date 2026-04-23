package com.example.coursework.domain.model

enum class WeatherLoadStatus {
    SUCCESS,
    MISSING_API_KEY,
    CITY_NOT_FOUND,
    NETWORK_ERROR,
    SERVER_ERROR
}
