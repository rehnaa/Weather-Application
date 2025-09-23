package com.weather.weatherapplication.network

import com.weather.weatherapplication.BuildConfig
import com.weather.weatherapplication.model.GeoResponse
import com.weather.weatherapplication.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("data/2.5/forecast")
    suspend fun getForecast(
        @Query("q") city: String,
        @Query("cnt") days: Int = 3,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherResponse

    // 1. Geocoding API: Get latitude & longitude from city
    @GET("geo/1.0/direct")
    suspend fun getCoordinates(
        @Query("q") city: String,
        @Query("limit") limit: Int = 1,
        @Query("appid") apiKey: String = BuildConfig.WEATHER_API_KEY
    ): List<GeoResponse>

    // 2. One Call API: Get current and daily forecast
    @GET("data/3.0/onecall")
    suspend fun getWeatherOneCall(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("exclude") exclude: String = "minutely,hourly,alerts",
        @Query("units") units: String = "metric", // "imperial" for Fahrenheit
        @Query("appid") apiKey: String = BuildConfig.WEATHER_API_KEY
    ): WeatherResponse
}