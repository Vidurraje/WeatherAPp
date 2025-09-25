package com.example.wharfstreetstudiotask2.di

import com.example.wharfstreetstudiotask2.data.network.WeatherApi
import com.example.wharfstreetstudiotask2.data.repository.WeatherRepository
import com.example.wharfstreetstudiotask2.ui.Constant.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Dagger-Hilt module that provides application-level dependencies.
 *
 * This module is installed in the [SingletonComponent], meaning all dependencies
 * provided here will have a singleton scope throughout the entire application lifecycle.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    /**
     * Provides a singleton instance of [Retrofit] configured with the base URL
     * and a Gson converter factory for JSON serialization/deserialization.
     *
     * @return A configured [Retrofit] instance.
     */
    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    /**
     * Provides a singleton instance of [WeatherApi], which defines the endpoints
     * for accessing weather data using Retrofit.
     *
     * @param retrofit The [Retrofit] instance used to create the API implementation.
     * @return An implementation of [WeatherApi].
     */
    @Provides
    @Singleton
    fun provideWeatherApi(retrofit: Retrofit): WeatherApi = retrofit.create(WeatherApi::class.java)

    /**
     * Provides a singleton instance of [WeatherRepository], which handles
     * the data fetching logic for weather-related information.
     *
     * @param api The [WeatherApi] used to make network requests.
     * @return A [WeatherRepository] instance.
     */
    @Provides
    @Singleton
    fun provideWeatherRepository(api: WeatherApi): WeatherRepository = WeatherRepository(api)
}

