package com.example.aeris.data

import android.app.Application
import com.example.aeris.data.local.database.weatherDatabase
import com.example.aeris.data.remote.dataModels.RetrofitHelper
import com.example.aeris.data.remote.dataModels.WeatherServiceAPI
import com.example.aeris.data.repository.WeatherRepository

class WeatherApplication: Application() {
    lateinit var weatherRepo: WeatherRepository
    override fun onCreate() {
        super.onCreate()
        initialize()
    }

    private fun initialize() {
        val weatherServiceAPI = RetrofitHelper.getInstance().create(WeatherServiceAPI::class.java)
        val database = weatherDatabase.getInstance(this)
        weatherRepo = WeatherRepository(applicationContext, weatherServiceAPI, database)

    }
}