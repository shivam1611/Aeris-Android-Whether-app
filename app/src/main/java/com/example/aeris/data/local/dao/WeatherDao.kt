package com.example.aeris.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.aeris.data.local.entities.WeatherResponseEntity

@Dao
interface WeatherDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeather(weather: WeatherResponseEntity)

    @Query("SELECT * FROM weather")
    suspend fun getWeather(): WeatherResponseEntity
}