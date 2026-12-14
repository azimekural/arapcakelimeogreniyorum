package com.azimut.arapcakelimeogreniyorum.ui.prayertimes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.azimut.arapcakelimeogreniyorum.data.model.PrayerTimes
import com.azimut.arapcakelimeogreniyorum.data.model.PrayerType
import com.azimut.arapcakelimeogreniyorum.data.repository.PrayerTimesRepository
import com.azimut.arapcakelimeogreniyorum.notifications.PrayerNotificationManager
import com.azimut.arapcakelimeogreniyorum.utils.LocationHelper
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale

data class PrayerTimesUiState(
    val prayerTimes: PrayerTimes = PrayerTimes(),
    val activePrayer: PrayerType = PrayerType.OGLE,
    val nextPrayer: PrayerType = PrayerType.IKINDI,
    val nextPrayerTimeStr: String = "16:20",
    val remainingTimeFormatted: String = "00:00:00",
    val isAutoLocationActive: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null,
    val availableCities: List<String> = listOf(
        "İstanbul", "Ankara", "İzmir", "Bursa", "Antalya", "Adana", "Konya",
        "Gaziantep", "Şanlıurfa", "Kocaeli", "Mersin", "Diyarbakır", "Hatay",
        "Manisa", "Kayseri", "Samsun", "Balıkesir", "Kahramanmaraş", "Van",
        "Aydın", "Denizli", "Sakarya", "Eskişehir", "Muğla", "Mardin", "Trabzon"
    )
)

class PrayerTimesViewModel(
    application: Application,
    private val repository: PrayerTimesRepository = PrayerTimesRepository(application)
) : AndroidViewModel(application) {

    private val locationHelper = LocationHelper(application)
    private val notificationManager = PrayerNotificationManager(application)

    private val _uiState = MutableStateFlow(PrayerTimesUiState(isLoading = true))
    val uiState: StateFlow<PrayerTimesUiState> = _uiState.asStateFlow()

    init {
        loadInitialPrayerTimes()
        startCountdownTicker()
    }

    fun loadInitialPrayerTimes() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            if (locationHelper.hasLocationPermission()) {
                val loc = locationHelper.getCurrentLocation()
                if (loc != null) {
                    val result = repository.getPrayerTimesByCoordinates(
                        latitude = loc.latitude,
                        longitude = loc.longitude,
                        cityName = loc.cityName
                    )
                    result.fold(
                        onSuccess = { times ->
                            _uiState.update {
                                it.copy(
                                    prayerTimes = times,
                                    isAutoLocationActive = true,
                                    isLoading = false
                                )
                            }
                            notificationManager.schedulePrayerNotifications(times)
                        },
                        onFailure = {
                            fallbackToCity("İstanbul")
                        }
                    )
                    return@launch
                }
            }

            // Fallback to cached or default city
            val cached = repository.getCachedPrayerTimes("İstanbul")
            if (cached != null) {
                _uiState.update {
                    it.copy(
                        prayerTimes = cached,
                        isAutoLocationActive = false,
                        isLoading = false
                    )
                }
                notificationManager.schedulePrayerNotifications(cached)
            } else {
                fetchPrayerTimesByCity("İstanbul")
            }
        }
    }

    fun fetchLocationAndPrayerTimes() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            val loc = locationHelper.getCurrentLocation()
            if (loc != null) {
                val result = repository.getPrayerTimesByCoordinates(
                    latitude = loc.latitude,
                    longitude = loc.longitude,
                    cityName = loc.cityName
                )
                result.fold(
                    onSuccess = { times ->
                        _uiState.update {
                            it.copy(
                                prayerTimes = times,
                                isAutoLocationActive = true,
                                isLoading = false
                            )
                        }
                        notificationManager.schedulePrayerNotifications(times)
                    },
                    onFailure = { err ->
                        _uiState.update { it.copy(isLoading = false, error = err.message) }
                    }
                )
            } else {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Konum alınamadı. Lütfen GPS ve izinleri kontrol edin."
                    )
                }
            }
        }
    }

    fun selectCity(city: String) {
        viewModelScope.launch {
            fetchPrayerTimesByCity(city)
        }
    }

    private suspend fun fetchPrayerTimesByCity(city: String) {
        _uiState.update { it.copy(isLoading = true, error = null) }
        val result = repository.getPrayerTimesByCity(city)
        result.fold(
            onSuccess = { times ->
                _uiState.update {
                    it.copy(
                        prayerTimes = times,
                        isAutoLocationActive = false,
                        isLoading = false
                    )
                }
                notificationManager.schedulePrayerNotifications(times)
            },
            onFailure = { err ->
                _uiState.update { it.copy(isLoading = false, error = err.message) }
            }
        )
    }

    private suspend fun fallbackToCity(city: String) {
        fetchPrayerTimesByCity(city)
    }

    private fun startCountdownTicker() {
        viewModelScope.launch {
            while (true) {
                updateCountdownState()
                delay(1000)
            }
        }
    }

    private fun updateCountdownState() {
        val currentTimes = _uiState.value.prayerTimes
        val list = currentTimes.toList()
        val now = Calendar.getInstance()

        val nowSecondsOfDay = now.get(Calendar.HOUR_OF_DAY) * 3600 +
                now.get(Calendar.MINUTE) * 60 +
                now.get(Calendar.SECOND)

        var activeIndex = 0
        var nextIndex = 0
        var targetSecondsOfDay = 0

        val parsedTimesInSeconds = list.map { (_, timeStr) ->
            val parts = timeStr.split(":")
            val h = parts.getOrNull(0)?.toIntOrNull() ?: 0
            val m = parts.getOrNull(1)?.toIntOrNull() ?: 0
            h * 3600 + m * 60
        }

        for (i in parsedTimesInSeconds.indices) {
            val currSec = parsedTimesInSeconds[i]
            val nextSec = if (i < parsedTimesInSeconds.size - 1) parsedTimesInSeconds[i + 1] else null

            if (nextSec != null) {
                if (nowSecondsOfDay >= currSec && nowSecondsOfDay < nextSec) {
                    activeIndex = i
                    nextIndex = i + 1
                    targetSecondsOfDay = nextSec
                    break
                }
            } else {
                // After last prayer (Yatsı)
                if (nowSecondsOfDay >= currSec || nowSecondsOfDay < parsedTimesInSeconds[0]) {
                    activeIndex = list.size - 1 // Yatsı
                    nextIndex = 0 // İmsak (tomorrow)
                    targetSecondsOfDay = parsedTimesInSeconds[0] + 86400 // Tomorrow's İmsak
                    break
                }
            }
        }

        var remainingSeconds = targetSecondsOfDay - nowSecondsOfDay
        if (remainingSeconds < 0) {
            remainingSeconds += 86400
        }

        val hours = remainingSeconds / 3600
        val minutes = (remainingSeconds % 3600) / 60
        val seconds = remainingSeconds % 60

        val formattedRemaining = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
        val activePrayer = list[activeIndex].first
        val nextPrayer = list[nextIndex].first
        val nextPrayerTime = list[nextIndex].second

        _uiState.update {
            it.copy(
                activePrayer = activePrayer,
                nextPrayer = nextPrayer,
                nextPrayerTimeStr = nextPrayerTime,
                remainingTimeFormatted = formattedRemaining
            )
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(PrayerTimesViewModel::class.java)) {
                return PrayerTimesViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
