package com.weather.weatherapplication.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.weather.weatherapplication.model.ForecastEntity

@Dao
interface ForecastDao {
    @Query("SELECT * FROM forecast_table WHERE city = :city")
    suspend fun getForecast(city: String): List<ForecastEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(forecast: List<ForecastEntity>)
}