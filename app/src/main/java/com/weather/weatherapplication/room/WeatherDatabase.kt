package com.weather.weatherapplication.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.weather.weatherapplication.model.ForecastEntity

@Database(entities = [ForecastEntity::class], version = 1)
abstract class WeatherDatabase : RoomDatabase() {
    abstract fun forecastDao(): ForecastDao
}