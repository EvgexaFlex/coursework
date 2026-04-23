package com.example.coursework.ui.main

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.coursework.R
import com.example.coursework.WeatherApplication
import com.example.coursework.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val adapter = WeatherAdapter()

    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory(
            weatherUiMapper = WeatherUiMapper(resources),
            getTrackedCitiesWeatherUseCase = (application as WeatherApplication)
                .appContainer
                .getTrackedCitiesWeatherUseCase
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViews()
        observeState()

        if (savedInstanceState == null) {
            viewModel.refreshWeather()
        }
    }

    private fun setupViews() {
        binding.weatherRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.weatherRecyclerView.adapter = adapter

        binding.refreshButton.setOnClickListener {
            viewModel.refreshWeather()
        }

        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.refreshWeather()
        }
    }

    private fun observeState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect(::render)
            }
        }
    }

    private fun render(state: MainUiState) {
        binding.progressIndicator.isVisible = state.isLoading && state.cityCards.isEmpty()
        binding.swipeRefreshLayout.isRefreshing = state.isRefreshing
        binding.emptyTextView.isVisible = state.showEmptyState
        binding.emptyTextView.setText(
            if (state.hasConfigurationIssue) {
                R.string.empty_configuration_message
            } else {
                R.string.empty_default_message
            }
        )
        binding.statusTextView.text = state.statusText
        binding.footerTextView.text = state.footerText
        adapter.submitList(state.cityCards)
    }
}
