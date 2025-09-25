package com.example.wharfstreetstudiotask2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wharfstreetstudiotask2.data.model.WeatherResponse
import com.example.wharfstreetstudiotask2.data.repository.WeatherRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


/**
 * ViewModel responsible for fetching and holding weather data.
 *
 * This ViewModel interacts with the [WeatherRepository] to retrieve weather
 * information based on geographical coordinates (latitude and longitude).
 * It exposes a [StateFlow] of [WeatherResponse] that can be observed by the UI layer.
 *
 * Annotated with @HiltViewModel to support dependency injection via Hilt.
 *
 * @param repository The repository used to fetch weather data.
 */
@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    // Backing property to hold the weather response internally
    private val _weather = MutableStateFlow<WeatherResponse?>(null)

    // Publicly exposed immutable StateFlow for observing weather data
    val weather: StateFlow<WeatherResponse?> = _weather


    /**
     * Fetches the current weather data for the given latitude and longitude.
     *
     * This function runs in a coroutine within the ViewModel scope.
     * On success, it updates the `_weather` StateFlow with the retrieved weather data.
     * On failure, it prints the exception stack trace.
     *
     * @param latitude The latitude of the location for which to fetch weather data.
     * @param longitude The longitude of the location for which to fetch weather data.
     */
    fun fetchWeather(latitude: Double, longitude: Double) {
        viewModelScope.launch {
            try {
                val response = repository.getCurrentWeather(latitude, longitude)
                _weather.value = response
                delay(1000)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
