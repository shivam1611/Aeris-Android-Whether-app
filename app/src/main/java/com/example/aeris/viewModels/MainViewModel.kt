package com.example.aeris.viewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aeris.R
import com.example.aeris.data.local.entities.WeatherResponseEntity
import com.example.aeris.data.repository.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(private val weatherRepository: WeatherRepository) : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading
    init {
        _isLoading.postValue(true)
        viewModelScope.launch(Dispatchers.IO) {
            weatherRepository.getWeather(
                apiKey = "c2479d6587724b909ed65314241306",
                location = "new york"
            )
            _isLoading.postValue(false)
        }
    }

    fun getImageForCondition(weather: WeatherResponseEntity): Int {
        if (weather.current.condition.text.contains("cloud", ignoreCase = true)) {
            if(weather.current.is_day == 1){
                return R.drawable.sun_cloud
            }
            else{
              return  R.drawable.cloud_moon
            }
        }
        else if(weather.current.condition.text.contains("rain", ignoreCase = true)){
            return R.drawable.raining
        }
        else if(weather.current.condition.text.contains("thunderstorm", ignoreCase = true)){
            return R.drawable.thunderstorm
        }
        else if(weather.current.condition.text.contains("Sunny",ignoreCase = true)){
            return R.drawable.sun
        }
        else{
            return R.drawable.pngtreemoon_cartoon_decoration_night__5432658
        }
    }

    fun getBackground(isDay:Int):Int{
        if(isDay==1){
            return R.drawable.bg_sunny
        }
        else{
            return R.drawable.bg_night
        }
    }

    val weatherData: LiveData<WeatherResponseEntity>
        get() = weatherRepository.weather

}