package com.example.weatherapp.data.repository

import android.content.Context
import android.util.Log
import com.example.weatherapp.BuildConfig
import com.example.weatherapp.data.local.AppDatabase
import com.example.weatherapp.data.model.WeatherEntity
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.RetrofitInstance
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(context: Context) {

    private val apiService = RetrofitInstance.api
    private val dao = AppDatabase.getDatabase(context).weatherDao()

    private val apiKey = BuildConfig.OPEN_WEATHER_API_KEY

    companion object {
        private const val CACHE_TIMEOUT = 30 * 60 * 1000L // 30 min
    }

    suspend fun getWeather(city: String): WeatherEntity {

        return withContext(Dispatchers.IO) {

            val cached = dao.getWeatherByCity(city)
            val currentTime = System.currentTimeMillis()

            Log.d("WeatherRepository", "Cached: $cached")

            if (cached != null) {
                val diff = currentTime - cached.timestamp
                Log.d("WeatherRepository", "Time diff: $diff ms")
            }

            if (cached != null && (currentTime - cached.timestamp) < CACHE_TIMEOUT) {
                println("DATA FROM ROOM")
                cached
            } else {
                println("DATA FROM API")
                val response: WeatherResponse =
                    apiService.getWeather(city, apiKey)

                val entity = WeatherEntity(
                    city = response.name,
                    temperature = response.main.temp,
                    icon = response.weather[0].icon,
                    timestamp = currentTime
                )

                dao.insertWeather(entity)

                entity
            }
        }
    }
}