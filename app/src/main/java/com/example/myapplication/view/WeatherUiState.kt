package com.example.myapplication.view

sealed class WeatherUiState {

    object Idle: WeatherUiState()
    object Loading: WeatherUiState()
    object Empty: WeatherUiState()
    data class Error(val message: String): WeatherUiState()
    data class Success(
        val city: String,
        val temperature: Double,
        val weatherCode: Int
    ): WeatherUiState()

}