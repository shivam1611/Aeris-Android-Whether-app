package com.example.aeris.data.local.entities

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.aeris.data.remote.dataModels.Current
import com.example.aeris.data.remote.dataModels.Location

@Entity(tableName = "weather")
data class WeatherResponseEntity(
    @PrimaryKey val id: Int =1,
    @Embedded val location: LocationEntity,
    @Embedded val current: CurrentEntity

)
