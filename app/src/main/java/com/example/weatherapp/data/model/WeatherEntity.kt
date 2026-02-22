package com.example.weatherapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather")
data class WeatherEntity(

    @PrimaryKey
    val city: String,

    val temperature: Double,

    val icon: String,

    val timestamp: Long
)
