package com.example.aeris.data.remote.dataModels

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherServiceAPI {
    @GET("current.json")
    suspend fun getWeatherData(
        @Query("key") apiKey: String,
        @Query("q") location: String,
        @Query("aqi") aqi: String = "no"
    ): Response<WeatherResponse>
}