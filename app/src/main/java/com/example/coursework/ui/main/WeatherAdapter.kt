package com.example.coursework.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.coursework.databinding.ItemCityWeatherBinding

class WeatherAdapter : ListAdapter<CityWeatherCardUiModel, WeatherCardViewHolder>(WeatherCardDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeatherCardViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = ItemCityWeatherBinding.inflate(inflater, parent, false)
        return WeatherCardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WeatherCardViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}
