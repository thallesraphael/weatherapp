package com.example.myapplication.view

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.transition.Visibility
import com.example.myapplication.R
import com.example.myapplication.data.OpenMeteoApi
import com.example.myapplication.data.WeatherApi
import com.example.myapplication.data.WeatherRepository
import kotlinx.coroutines.launch
import okhttp3.OkHttpClient
import retrofit2.Retrofit

class WeatherActivity(): AppCompatActivity() {
    private lateinit var viewModel: WeatherViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val geoService = createService()
        val weatherApi = createWeatherService()
        val repository = WeatherRepository(geoService, weatherApi)

        viewModel = WeatherViewModel(
            repository
        )


        val search = findViewById<EditText>(R.id.search)
        val progress = findViewById<ProgressBar>(R.id.progress)
        val result = findViewById<TextView>(R.id.result)

        search.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                viewModel.onQueryChanged(p0.toString())
            }

        })

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when(state) {
                        WeatherUiState.Empty -> {

                        }
                        is WeatherUiState.Error -> {


                        }
                        WeatherUiState.Idle -> {
                        }
                        WeatherUiState.Loading -> {
                            progress.visibility = View.VISIBLE
                        }
                        is WeatherUiState.Success -> {
                            progress.visibility = View.GONE
                            result.text =
                                "${state.city} - Temperature: ${state.temperature} - Weather Code: ${state.weatherCode}"
                        }
                    }

                }
            }

        }


    }

    private fun createService(): OpenMeteoApi {
        val httpClient = OkHttpClient.Builder()
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://geocoding-api.open-meteo.com/")
            .client(httpClient)
            .addConverterFactory(
                retrofit2.converter.gson.GsonConverterFactory.create()
            )
            .build()

        return retrofit.create(OpenMeteoApi::class.java)
    }

    private fun createWeatherService(): WeatherApi {
        val httpClient = OkHttpClient.Builder()
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .client(httpClient)
            .addConverterFactory(
                retrofit2.converter.gson.GsonConverterFactory.create()
            )
            .build()

        return retrofit.create(WeatherApi::class.java)
    }
}