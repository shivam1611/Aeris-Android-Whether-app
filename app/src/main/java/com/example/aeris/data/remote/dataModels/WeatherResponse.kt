package com.example.aeris.data.remote.dataModels

data class WeatherResponse(
    val current: Current,
    val location: Location,
    val error:ApiError? = null
)