package com.example.myapplication.model

import com.google.gson.annotations.SerializedName


data class GeoResponse(
    val results: List<GeoResult>?
)

data class GeoResult(
    val name: String,
    val latitude: Double,
    val longitude: Double
)

data class WeatherResponse(
    @SerializedName("current_weather")
    val currentWeather: CurrentWeather
)

data class CurrentWeather(
    val temperature: Double,
    val weatherCode: Int
)

