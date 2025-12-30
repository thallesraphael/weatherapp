package com.example.myapplication.data

import com.example.myapplication.view.WeatherUiState

class WeatherRepository(
    private val api: OpenMeteoApi,
    private val weatherApi: WeatherApi
) {
    suspend fun getWeather(city: String): Result<WeatherUiState> {
        return try {
            val geo = api.geocode(city).results?.firstOrNull() ?: return Result.success(WeatherUiState.Empty)

            val weather = weatherApi.weather(
                lat = geo.latitude,
                lon = geo.longitude
            )

            Result.success(
                WeatherUiState.Success(
                    city = geo.name,
                    temperature = weather.currentWeather.temperature,
                    weatherCode = weather.currentWeather.weatherCode
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}