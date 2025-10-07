package com.example.aeris.data.repository

import android.content.Context
import android.net.Network
import android.util.Log
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.aeris.MainActivity
import com.example.aeris.data.local.database.weatherDatabase
import com.example.aeris.data.local.entities.WeatherResponseEntity
import com.example.aeris.data.mapper.toEntity
import com.example.aeris.data.remote.dataModels.WeatherServiceAPI
import com.example.aeris.utils.NetworkUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.coroutines.coroutineContext

class WeatherRepository(
    private val context: Context,
    private val weatherServiceAPI: WeatherServiceAPI,
    private val weatherDatabase: weatherDatabase
) {
    private val weatherLiveData = MutableLiveData<WeatherResponseEntity>()
    val weather: LiveData<WeatherResponseEntity>
        get() = weatherLiveData

    suspend fun getWeather(apiKey: String, location: String): WeatherResponseEntity {
        if (NetworkUtils.isNetworkAvailable(context)) {
            try {
                val result = weatherServiceAPI.getWeatherData(apiKey, location)
                if (result.isSuccessful) {
                    val body = result.body()
                    if (body != null && body.error == null) {
                        weatherDatabase.weatherDao().insertWeather(body.toEntity())
                        weatherLiveData.postValue(weatherDatabase.weatherDao().getWeather())
                    } else {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(context, "Something went wrong", Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                    weatherLiveData.postValue(weatherDatabase.weatherDao().getWeather())
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            context, "Something went wrong:API Called Failed", Toast.LENGTH_SHORT
                        ).show()
                    }
                    weatherLiveData.postValue(weatherDatabase.weatherDao().getWeather())
                }
            } catch (e: Exception) {
                Log.e("TAG", "Error fetching weather: ${e.message}")
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
                weatherLiveData.postValue(weatherDatabase.weatherDao().getWeather())
            }

            return weatherDatabase.weatherDao().getWeather()
        }
        else {
            withContext(Dispatchers.Main) {
                Toast.makeText(context, "No Internet Connection", Toast.LENGTH_SHORT).show()
            }
            weatherLiveData.postValue(weatherDatabase.weatherDao().getWeather())
            return weatherDatabase.weatherDao().getWeather()
        }
    }
}

