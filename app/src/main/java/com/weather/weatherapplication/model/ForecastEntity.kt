package com.weather.weatherapplication.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "forecast_table")
data class ForecastEntity(
    @PrimaryKey val date: String,
    val city: String,
    val temperature: Double,
    val condition: String,
    val icon: String
)
