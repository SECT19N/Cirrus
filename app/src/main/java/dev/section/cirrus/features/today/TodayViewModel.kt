package dev.section.cirrus.features.today

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.section.cirrus.data.repository.CachedForecast
import dev.section.cirrus.data.repository.SettingsRepository
import dev.section.cirrus.data.repository.WeatherRepository
import dev.section.cirrus.data.system.ClockMonitor
import dev.section.cirrus.data.system.NetworkMonitor
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

@HiltViewModel
class TodayViewModel @Inject constructor(
    private val repository: WeatherRepository,
    private val settings: SettingsRepository,
    private val clock: ClockMonitor,
    private val network: NetworkMonitor,
) : ViewModel() {

    private val _state = MutableStateFlow<TodayUiState>(TodayUiState.Loading)
    val state: StateFlow<TodayUiState> = _state.asStateFlow()

    private val _errors = Channel<String>(Channel.BUFFERED)
    val errors: Flow<String> = _errors.receiveAsFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val fetchMutex = Mutex()
    private var latest: CachedForecast? = null
    private var lastFetchFailedOffline = false

    init {
        viewModelScope.launch {
            val query = settings.locationQuery.first()
            repository.getCached(query)?.let { show(it) }
            fetch(query, userInitiated = false)
        }
    }

    fun refresh(userInitiated: Boolean = false) {
        viewModelScope.launch {
            if (_state.value !is TodayUiState.Success) _state.value = TodayUiState.Loading
            fetch(settings.locationQuery.first(), userInitiated)
        }
    }

    suspend fun observeSystem(): Unit = coroutineScope {
        launch {
            clock.minuteTicks.collect { now -> latest?.let { show(it, now) } }
        }
        launch {
            network.isOnline.collect { online -> if (online) retryFailedFetch() }
        }
    }

    private suspend fun retryFailedFetch() {
        val query = settings.locationQuery.first()
        fetchMutex.withLock {
            if (lastFetchFailedOffline) fetchLocked(query, userInitiated = false)
        }
    }

    private suspend fun fetch(query: String, userInitiated: Boolean) {
        fetchMutex.withLock { fetchLocked(query, userInitiated) }
    }

    private suspend fun fetchLocked(query: String, userInitiated: Boolean) {
        _isRefreshing.value = true
        try {
            repository.refresh(query)
                .onSuccess {
                    lastFetchFailedOffline = false
                    show(it)
                }
                .onFailure {
                    lastFetchFailedOffline = it is IOException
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

    private fun show(cached: CachedForecast, now: Long = System.currentTimeMillis()) {
        latest = cached
        _state.value = TodayUiState.Success(
            cached.forecast.toTodayContent(now / 1000)
                .copy(updatedAt = cached.fetchedAt, now = now)
        )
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
