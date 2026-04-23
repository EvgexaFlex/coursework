package com.example.coursework.ui.main

import androidx.recyclerview.widget.RecyclerView
import com.example.coursework.databinding.ItemCityWeatherBinding

class WeatherCardViewHolder(
    private val binding: ItemCityWeatherBinding
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(model: CityWeatherCardUiModel) {
        binding.cityNameTextView.text = model.cityName
        binding.countryCodeTextView.text = model.countryCode
        binding.temperatureTextView.text = model.temperatureText
        binding.feelsLikeTextView.text = model.feelsLikeText
        binding.highLowTextView.text = model.highLowText
        binding.windTextView.text = model.windText
        binding.outlookTextView.text = model.outlookText
        binding.statusBadgeTextView.text = model.statusText
        binding.coordinatesTextView.text = model.coordinatesText
        binding.weatherIconImageView.setImageResource(model.artworkResId)
        binding.weatherIconImageView.contentDescription = model.iconDescription
    }
}
