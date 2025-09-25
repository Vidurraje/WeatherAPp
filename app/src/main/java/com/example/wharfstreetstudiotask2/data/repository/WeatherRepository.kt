package com.example.wharfstreetstudiotask2.data.repository

import com.example.wharfstreetstudiotask2.data.network.WeatherApi

/**
 * Repository class responsible for handling weather-related data operations.
 *
 * This acts as an abstraction layer between the ViewModel and the [WeatherApi],
 * isolating the data source and making it easier to manage or swap out later (e.g., for testing or caching).
 *
 * @param api The [WeatherApi] instance used to make network requests.
 */
class WeatherRepository(private val api: WeatherApi) {

    /**
     * Fetches the current weather data for the given latitude and longitude.
     *
     * This is a suspend function and should be called from a coroutine.
     *
     * @param lat The latitude of the desired location.
     * @param lon The longitude of the desired location.
     * @return The weather data as returned by the API.
     */
    suspend fun getCurrentWeather(lat: Double, lon: Double) = api.getCurrentWeather(lat, lon)
}
