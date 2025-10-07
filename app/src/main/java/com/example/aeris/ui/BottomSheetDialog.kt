package com.example.aeris.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.aeris.data.WeatherApplication
import com.example.aeris.databinding.BottomSheetLayoutBinding
import com.example.aeris.viewModels.MainViewModel
import com.example.aeris.viewModels.MainViewModelFactory
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class BottomSheetDialog: BottomSheetDialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val  binding = BottomSheetLayoutBinding.inflate(inflater,container,false)

        val weatherRepo = (requireActivity().application as WeatherApplication).weatherRepo
        val viewModel = ViewModelProvider(
            this, MainViewModelFactory(weatherRepo)
        )[MainViewModel::class.java]
        viewModel.weatherData.observe(viewLifecycleOwner){weather->
            binding.visibilityValue.text = weather.current.vis_km.toString()
            binding.cloudValue.text = weather.current.cloud.toString()
            binding.precipitationValue.text = weather.current.precip_mm.toString()
            binding.uvValue.text = weather.current.uv.toString()
            binding.pressureValue.text = weather.current.pressure_mb.toString()
            binding.root.setBackgroundResource(viewModel.getBackground(weather.current.is_day))
        }

        return binding.root
    }


}