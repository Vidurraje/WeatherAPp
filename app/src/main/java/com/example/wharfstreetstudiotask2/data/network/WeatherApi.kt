package com.example.wharfstreetstudiotask2.data.network

import com.example.wharfstreetstudiotask2.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit API interface for accessing weather data from a remote service.
 *
 * This interface defines the HTTP request to fetch current weather information
 * using the specified latitude and longitude.
 */
interface WeatherApi {

    /**
     * Retrieves the current weather data for a specific geographic location.
     *
     * This function performs a `GET` request to the `/v1/forecast` endpoint with query parameters
     * for latitude, longitude, and a flag to indicate current weather data retrieval.
     *
     * @param latitude The latitude of the location.
     * @param longitude The longitude of the location.
     * @param currentWeather A boolean flag indicating whether to fetch current weather data (default is true).
     * @return A [WeatherResponse] object containing the weather information.
     */
    @GET("v1/forecast")
    suspend fun getCurrentWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current_weather") currentWeather: Boolean = true
    ): WeatherResponse
}

