package com.weather.weatherapplication.ui.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weather.weatherapplication.model.ForecastEntity
import com.weather.weatherapplication.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(private val repository: WeatherRepository) : ViewModel() {
    private val _forecast = MutableStateFlow<List<ForecastEntity>>(emptyList())
    val forecast: StateFlow<List<ForecastEntity>> = _forecast

    fun fetchWeather(city: String) {
        viewModelScope.launch {
            _forecast.value = repository.getWeather(city)
        }
    }
}