package com.example.myapplication.data

import com.example.myapplication.model.GeoResponse
import com.example.myapplication.model.GeoResult
import com.example.myapplication.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenMeteoApi {

    @GET("v1/search")
    suspend fun geocode(
        @Query("name") city: String
    ): GeoResponse
}

interface WeatherApi {
    @GET("v1/forecast")
    suspend fun weather(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("current_weather") current: Boolean = true

    ): WeatherResponse
}