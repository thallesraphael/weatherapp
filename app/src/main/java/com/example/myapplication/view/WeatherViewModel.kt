package com.example.myapplication.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.WeatherRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.withContext

class WeatherViewModel(
    private val repository: WeatherRepository

): ViewModel() {
    private val query = MutableStateFlow("")

    val uiState: StateFlow<WeatherUiState> =
        query
            .debounce(500)
            .filter { it.isNotBlank() }
            .distinctUntilChanged()
            .flatMapLatest { city ->
                flow {
                    emit(WeatherUiState.Loading)
                    val result = withContext(Dispatchers.IO) {
                        repository.getWeather(city = city )
                    }

                    emit(
                        result.getOrElse {
                            WeatherUiState.Error("Error getting data")
                        }
                    )
                }
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = WeatherUiState.Idle
            )


    fun onQueryChanged(text: String) {
        query.value = text
    }

}