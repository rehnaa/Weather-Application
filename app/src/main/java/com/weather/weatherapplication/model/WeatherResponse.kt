package com.weather.weatherapplication.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val city: City,
    val list: List<WeatherItem>
)

data class City(
    val name: String
)

data class WeatherItem(
    val dt: Long,
    @SerializedName("dt_txt")
    val dtTxt: String,
    val main: Main,
    val weather: List<WeatherDescription>
)

data class Main(
    val temp: Double
)

data class WeatherDescription(
    val main: String,
    val description: String,
    val icon: String
)

/* For One API
data class WeatherResponse(
    val lat: Double,
    val lon: Double,
    val timezone: String,
    val daily: List<DailyWeather>
)

data class DailyWeather(
    val dt: Long,
    val temp: Temp,
    val weather: List<WeatherCondition>
)

data class Temp(
    val day: Double,
    val min: Double,
    val max: Double
)

data class WeatherCondition(
    val main: String,
    val description: String,
    val icon: String
)

data class Main(
    val temp: Double
)

data class WeatherDescription(
    val main: String,
    val description: String,
    val icon: String
)
*/
