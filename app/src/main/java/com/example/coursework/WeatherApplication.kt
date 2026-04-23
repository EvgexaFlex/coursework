package com.example.coursework

import android.app.Application

class WeatherApplication : Application() {

    val appContainer: AppContainer by lazy {
        AppContainer()
    }
}
