package com.weather.weatherapplication.repository

import com.weather.weatherapplication.BuildConfig
import com.weather.weatherapplication.model.ForecastEntity
import com.weather.weatherapplication.network.WeatherApi
import com.weather.weatherapplication.room.ForecastDao
import javax.inject.Inject

class WeatherRepository @Inject constructor(
    private val api: WeatherApi,
    private val dao: ForecastDao
) {
    suspend fun getWeather(city: String): List<ForecastEntity> {
        return try {
            val response = api.getForecast(city, apiKey = BuildConfig.WEATHER_API_KEY)
            val forecastList = response.list.map {
                ForecastEntity(
                    date = it.dtTxt,
                    city = response.city.name,
                    temperature = it.main.temp,
                    condition = it.weather[0].main,
                    icon = it.weather[0].icon
                )
            }

            dao.insertAll(forecastList)
            forecastList
        } catch (e: Exception) {
            dao.getForecast(city) // fallback to local data
        }
    }

    /***
     * The One Call API provides a three-day weather forecast; however,
     * this API is not free. When I call this API with a free key, I receive an 'access denied' response
     * */

    /*
        suspend fun getWeather(city: String): List<ForecastEntity> {
            return try {
                // Step 1: Get coordinates
                val geo = api.getCoordinates(city).firstOrNull()
                    ?: throw Exception("City not found")

                // Step 2: Fetch One Call daily forecast
                val response = api.getWeatherOneCall(
                    lat = geo.lat,
                    lon = geo.lon
                )

                // Step 3: Map to ForecastEntity
                val forecastList = response.daily.take(3).map { daily ->
                    ForecastEntity(
                        date = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
                            .format(java.util.Date(daily.dt * 1000)),
                        city = geo.name,
                        temperature = daily.temp.day,
                        condition = daily.weather.firstOrNull()?.main ?: "Unknown",
                        icon = daily.weather.firstOrNull()?.icon ?: ""
                    )
                }

                // Step 4: Save into DB
                dao.insertAll(forecastList)
                forecastList
            } catch (e: Exception) {
                dao.getForecast(city) // fallback to local data
            }
        }
    */}