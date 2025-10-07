package com.example.aeris

import android.app.Application
import android.os.Bundle
import android.util.Log
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.view.animation.AnimationUtils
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
import com.example.aeris.ui.BottomSheetDialog
import com.example.aeris.viewModels.MainViewModel
import com.example.aeris.viewModels.MainViewModelFactory
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlin.math.abs

class MainActivity : AppCompatActivity(),
    GestureDetector.OnGestureListener,
    GestureDetector.OnDoubleTapListener {
    lateinit var viewModel: MainViewModel
    private val SWIPE_THRESHOLD = 100
    private val VELOCITY_THRESHOLD = 100
    private lateinit var gestureDetector: GestureDetectorCompat

    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        gestureDetector = GestureDetectorCompat(this, this)
        gestureDetector.setOnDoubleTapListener(this)
        binding.bottomOption.setOnTouchListener { _,event ->
            gestureDetector.onTouchEvent(event)
            true
        }
        val arrowAnimation = AnimationUtils.loadAnimation(this, R.anim.bounce_arrow)
        binding.upIcon.startAnimation(arrowAnimation)
        val weatherRepo = (application as WeatherApplication).weatherRepo
        viewModel = ViewModelProvider(
            this, MainViewModelFactory(weatherRepo)
        )[MainViewModel::class.java]
        viewModel.isLoading.observe(this) { loading ->
            if (loading) {
                binding.shimmerLayout.visibility = View.VISIBLE
                binding.shimmerLayout.startShimmer()
                binding.mainContent.visibility = View.GONE
            } else {
                binding.shimmerLayout.stopShimmer()
                binding.shimmerLayout.visibility = View.GONE
                binding.mainContent.visibility = View.VISIBLE
            }
        }


        viewModel.weatherData.observe(this) {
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

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        return super.onTouchEvent(event)
    }


    override fun onDown(p0: MotionEvent): Boolean {
        return false
    }

    override fun onFling(
        e1: MotionEvent?,
        e2: MotionEvent,
        velocityX: Float,
        velocityY: Float
    ): Boolean {
        if (e1 == null) return false
        val diffY = e2.y - e1.y
        val diffX = e2.x - e1.x
        if (abs(diffX) < abs(diffY)) {
            if (abs(diffY) > SWIPE_THRESHOLD && abs(velocityY) > VELOCITY_THRESHOLD) {
                if (diffY < 0) {
                    Log.d("TAG", "Moving up)")
                    val bottomSheetFragment = BottomSheetDialog()
                    bottomSheetFragment.show(supportFragmentManager, bottomSheetFragment.tag)
                    return true
                } else {
                    return false
                }
            } else {
                return false
            }

        } else {
            return false
        }
    }

    override fun onLongPress(p0: MotionEvent) {

    }

    override fun onScroll(
        p0: MotionEvent?,
        p1: MotionEvent,
        p2: Float,
        p3: Float
    ): Boolean {
        return true
    }

    override fun onShowPress(p0: MotionEvent) {
        return
    }

    override fun onSingleTapUp(p0: MotionEvent): Boolean {
     return true
    }

    override fun onDoubleTap(p0: MotionEvent): Boolean {
       return true
    }

    override fun onDoubleTapEvent(p0: MotionEvent): Boolean {
        return true
    }

    override fun onSingleTapConfirmed(p0: MotionEvent): Boolean {
        return true
    }
}
