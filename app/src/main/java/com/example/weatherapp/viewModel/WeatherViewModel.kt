package com.example.weatherapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.WeatherEntity
import com.example.weatherapp.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WeatherUiState(
    val isLoading: Boolean = false,
    val weather: WeatherEntity? = null,
    val error: String? = null
)

class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = WeatherRepository(application)

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun fetchWeather(city: String) {

        if (city.isBlank()) return

        viewModelScope.launch {

            _uiState.value = WeatherUiState(isLoading = true)

            try {
                val result = repository.getWeather(city)

                _uiState.value = WeatherUiState(
                    weather = result
                )

            } catch (e: Exception) {

                _uiState.value = WeatherUiState(
                    error = e.message ?: "Virhe haettaessa säätä"
                )
            }
        }
    }
}
