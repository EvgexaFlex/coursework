package com.example.coursework.ui.main.artwork

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class WeatherArtwork(
    val codes: Set<Int>,
    @field:DrawableRes val drawableResId: Int,
    @field:StringRes val descriptionResId: Int
)
