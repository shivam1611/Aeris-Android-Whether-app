package com.example.aeris

import android.app.Application
import android.os.Bundle
import android.util.Log
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GestureDetectorCompat
import androidx.lifecycle.ViewModelProvider
import com.example.aeris.data.WeatherApplication
import com.example.aeris.data.local.database.weatherDatabase
import com.example.aeris.data.remote.dataModels.RetrofitHelper
import com.example.aeris.data.remote.dataModels.WeatherServiceAPI
import com.example.aeris.data.repository.WeatherRepository
import com.example.aeris.databinding.ActivityMainBinding
import com.example.aeris.viewModels.MainViewModel
import com.example.aeris.viewModels.MainViewModelFactory
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var viewModel: MainViewModel
    private lateinit var gestureDetector: GestureDetectorCompat
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val weatherRepo = (application as WeatherApplication).weatherRepo
        viewModel = ViewModelProvider(
            this,
            MainViewModelFactory(weatherRepo)
        )[MainViewModel::class.java]
        binding.shimmerLayout.visibility = View.VISIBLE
        binding.shimmerLayout.startShimmer()
        viewModel.weatherData.observe(this) {
            binding.shimmerLayout.stopShimmer()
            binding.tempNumber.text = it.current.temp_c.toString()
            binding.textKnow.text = it.current.condition.text
            binding.last.text = it.location.localtime.split(" ")[1]
            binding.date.text = it.location.localtime.split(" ")[0]
            binding.cityName.text = it.location.name
            binding.windDataNumber.text = it.current.wind_kph.toString()
            binding.humidityDataNumber.text = it.current.humidity.toString()
            binding.rainDataNumber.text = it.current.precip_mm.toString()
            binding.icon.setImageResource(viewModel.getImageForCondition(viewModel.weatherData.value))
            binding.root.setBackgroundResource(viewModel.getBackground(it.current.is_day))
        }
    }
}



