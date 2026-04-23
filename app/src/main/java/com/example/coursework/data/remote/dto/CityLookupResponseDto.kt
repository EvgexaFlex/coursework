package com.example.coursework.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CityLookupResponseDto(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String,
    val population: Int?,
    @SerializedName("is_capital") val isCapital: Boolean?
)
