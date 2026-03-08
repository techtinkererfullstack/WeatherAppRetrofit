package com.example.weatherappretrofit

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.weatherappretrofit.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val apiKey = "768f6d6517c2a1817a1232e5c606a2a9"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSearch.setOnClickListener {
            val cityName = binding.etCityInput.text.toString().trim()

            if (cityName.isEmpty()) {
                Toast.makeText(this@MainActivity, "Please enter a city name", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            ApiClient.api.getWeatherByCity(
                cityName,
                apiKey,
                "metric"
            ).enqueue(object : Callback<WeatherModel> {
                override fun onResponse(
                    call: Call<WeatherModel?>,
                    response: Response<WeatherModel?>
                ) {
                    val weather = response.body()

                    binding.tvTemp.text = "${weather?.main?.temp} C"
                    binding.tvHumidity.text = "Humidity ${weather?.main?.humidity} %"
                    binding.tvCityName.text = cityName
                }

                override fun onFailure(call: Call<WeatherModel?>, t: Throwable) {
                    Toast.makeText(this@MainActivity, t.message, Toast.LENGTH_SHORT).show()
                }

            })


        }


    }
}