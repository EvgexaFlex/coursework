package com.example.coursework.ui.main

import androidx.recyclerview.widget.DiffUtil

class WeatherCardDiffCallback : DiffUtil.ItemCallback<CityWeatherCardUiModel>() {

    override fun areItemsTheSame(
        oldItem: CityWeatherCardUiModel,
        newItem: CityWeatherCardUiModel
    ): Boolean = oldItem.cityName == newItem.cityName

    override fun areContentsTheSame(
        oldItem: CityWeatherCardUiModel,
        newItem: CityWeatherCardUiModel
    ): Boolean = oldItem == newItem
}
