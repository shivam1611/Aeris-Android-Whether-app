package com.example.aeris.data.local.entities

import androidx.room.Entity

@Entity
data class LocationEntity(
    val country: String,
    val lat: Double,
    val localtime: String,
    val localtime_epoch: Int,
    val lon: Double,
    val name: String,
    val region: String,
    val tz_id: String
)
