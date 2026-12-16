package dev.section.cirrus.features.today

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.section.cirrus.data.repository.CachedForecast
import dev.section.cirrus.data.repository.SettingsRepository
import dev.section.cirrus.data.repository.WeatherRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class TodayViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val settings: SettingsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow<TodayUiState>(TodayUiState.Loading)
    val state: StateFlow<TodayUiState> = _state.asStateFlow()

    private val _errors = Channel<String>(Channel.BUFFERED)
    val errors: Flow<String> = _errors.receiveAsFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    init {
        viewModelScope.launch {
            val query = settings.locationQuery.first()
            repository.getCached(query)?.let { _state.value = it.toSuccess() }
            fetch(query, userInitiated = false)
        }
    }

    fun refresh(userInitiated: Boolean = false) {
        viewModelScope.launch {
            if (_state.value !is TodayUiState.Success) _state.value = TodayUiState.Loading
            fetch(settings.locationQuery.first(), userInitiated)
        }
    }

    private suspend fun fetch(query: String, userInitiated: Boolean) {
        _isRefreshing.value = true
        try {
            repository.refresh(query)
                .onSuccess { _state.value = it.toSuccess() }
                .onFailure {
                    if (_state.value !is TodayUiState.Success) {
                        _state.value = TodayUiState.Error(it.toMessage())
                    } else if (userInitiated) {
                        _errors.send(it.toMessage())
                    }
                }
        } finally {
            _isRefreshing.value = false
        }
    }

    private fun CachedForecast.toSuccess() = TodayUiState.Success(
        forecast.toTodayContent().copy(updatedAt = fetchedAt)
    )

    private fun Throwable.toMessage(): String = when (this) {
        is IOException -> "Can't reach the weather service. Check your connection."
        is HttpException -> when (code()) {
            401, 403 -> "The weather API key was rejected."
            else -> "The weather service returned an error (${code()})."
        }

        else -> "Something went wrong."
    }
}
