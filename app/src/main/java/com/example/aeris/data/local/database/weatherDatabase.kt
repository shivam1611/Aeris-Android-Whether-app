package com.example.aeris.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.aeris.data.local.dao.WeatherDao
import com.example.aeris.data.local.entities.WeatherResponseEntity

@Database(entities = [WeatherResponseEntity::class], version = 1)
abstract class weatherDatabase : RoomDatabase() {
    abstract fun weatherDao(): WeatherDao

    companion object {
        const val DATABASE_NAME = "weather_db"
        private val INSTANCE: weatherDatabase? = null

        fun getInstance(context: Context): weatherDatabase {
            if (INSTANCE == null) {
                synchronized(this) {
                    return Room.databaseBuilder(
                        context.applicationContext, weatherDatabase::class.java, DATABASE_NAME
                    ).build()
                }
            }
            return INSTANCE
        }
    }
}
