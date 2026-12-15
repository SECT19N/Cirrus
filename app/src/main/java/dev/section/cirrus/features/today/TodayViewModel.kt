package dev.section.cirrus.features.today

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.section.cirrus.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

// TODO: replace with the user's saved/GPS location once those exist
private const val DEFAULT_QUERY = "auto:ip"

@HiltViewModel
class TodayViewModel @Inject constructor(
    private val repository: WeatherRepository,
) : ViewModel() {
    private val _state = MutableStateFlow<TodayUiState>(TodayUiState.Loading)
    val state: StateFlow<TodayUiState> = _state.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        if (_state.value !is TodayUiState.Success) _state.value = TodayUiState.Loading

        viewModelScope.launch {
            _isRefreshing.value = true
            try {
                repository.getForecast(DEFAULT_QUERY)
                    .onSuccess { _state.value = TodayUiState.Success(it.toTodayContent()) }
                    .onFailure {
                        if (_state.value !is TodayUiState.Success) _state.value =
                            TodayUiState.Error(it.toMessage())
                    }
            } finally {
                _isRefreshing.value = false
            }
        }
    }

    private fun Throwable.toMessage(): String = when (this) {
        is IOException -> "Can't reach the weather service. Check your connection."
        is HttpException -> when (code()) {
            401, 403 -> "The weather API key was rejected."
            else -> "The weather service returned an error (${code()})."
        }

        else -> "Something went wrong."
    }
}
