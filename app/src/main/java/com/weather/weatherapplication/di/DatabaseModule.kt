package com.weather.weatherapplication.di

import android.content.Context
import androidx.room.Room
import com.weather.weatherapplication.room.ForecastDao
import com.weather.weatherapplication.room.WeatherDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    fun provideDatabase(@ApplicationContext context: Context): WeatherDatabase =
        Room.databaseBuilder(context, WeatherDatabase::class.java, "weather_db").build()

    @Provides
    fun provideForecastDao(db: WeatherDatabase): ForecastDao = db.forecastDao()
}