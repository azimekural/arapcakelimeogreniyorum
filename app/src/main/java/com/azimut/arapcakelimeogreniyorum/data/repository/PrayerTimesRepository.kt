package com.azimut.arapcakelimeogreniyorum.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.azimut.arapcakelimeogreniyorum.data.model.PrayerTimes
import com.azimut.arapcakelimeogreniyorum.data.remote.AladhanTimings
import com.azimut.arapcakelimeogreniyorum.data.remote.PrayerTimesApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PrayerTimesRepository(
    context: Context,
    private val apiService: PrayerTimesApiService = PrayerTimesApiService.create()
) {
    private val prefs: SharedPreferences = context.getSharedPreferences("prayer_times_prefs", Context.MODE_PRIVATE)

    suspend fun getPrayerTimesByCity(city: String): Result<PrayerTimes> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getTimingsByCity(city = city)
            if (response.code == 200 && response.data?.timings != null) {
                val prayerTimes = mapToPrayerTimes(
                    timings = response.data.timings,
                    city = city,
                    date = response.data.date?.readable ?: getCurrentFormattedDate()
                )
                cachePrayerTimes(prayerTimes)
                Result.success(prayerTimes)
            } else {
                val cached = getCachedPrayerTimes(city)
                if (cached != null) Result.success(cached)
                else Result.failure(Exception("Vakitler alınamadı"))
            }
        } catch (e: Exception) {
            val cached = getCachedPrayerTimes(city)
            if (cached != null) {
                Result.success(cached)
            } else {
                Result.success(getDefaultFallbackPrayerTimes(city))
            }
        }
    }

    suspend fun getPrayerTimesByCoordinates(
        latitude: Double,
        longitude: Double,
        cityName: String?
    ): Result<PrayerTimes> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.getTimingsByCoordinates(latitude = latitude, longitude = longitude)
            if (response.code == 200 && response.data?.timings != null) {
                val displayCity = cityName ?: "Konumunuz"
                val prayerTimes = mapToPrayerTimes(
                    timings = response.data.timings,
                    city = displayCity,
                    date = response.data.date?.readable ?: getCurrentFormattedDate(),
                    lat = latitude,
                    long = longitude
                )
                cachePrayerTimes(prayerTimes)
                Result.success(prayerTimes)
            } else {
                val cached = getCachedPrayerTimes(cityName ?: "Konumunuz")
                if (cached != null) Result.success(cached)
                else Result.failure(Exception("Vakitler alınamadı"))
            }
        } catch (e: Exception) {
            val cached = getCachedPrayerTimes(cityName ?: "Konumunuz")
            if (cached != null) {
                Result.success(cached)
            } else {
                Result.success(getDefaultFallbackPrayerTimes(cityName ?: "Konumunuz", latitude, longitude))
            }
        }
    }

    private fun mapToPrayerTimes(
        timings: AladhanTimings,
        city: String,
        date: String,
        lat: Double? = null,
        long: Double? = null
    ): PrayerTimes {
        return PrayerTimes(
            imsak = cleanTimeFormat(timings.imsak.ifBlank { timings.fajr }),
            gunes = cleanTimeFormat(timings.sunrise),
            ogle = cleanTimeFormat(timings.dhuhr),
            ikindi = cleanTimeFormat(timings.asr),
            aksam = cleanTimeFormat(timings.maghrib.ifBlank { timings.sunset }),
            yatsi = cleanTimeFormat(timings.isha),
            city = city,
            date = date,
            latitude = lat,
            longitude = long
        )
    }

    private fun cleanTimeFormat(rawTime: String): String {
        return rawTime.split(" ").firstOrNull()?.take(5) ?: rawTime
    }

    private fun cachePrayerTimes(prayerTimes: PrayerTimes) {
        prefs.edit().apply {
            putString("cached_city", prayerTimes.city)
            putString("cached_imsak", prayerTimes.imsak)
            putString("cached_gunes", prayerTimes.gunes)
            putString("cached_ogle", prayerTimes.ogle)
            putString("cached_ikindi", prayerTimes.ikindi)
            putString("cached_aksam", prayerTimes.aksam)
            putString("cached_yatsi", prayerTimes.yatsi)
            putString("cached_date", prayerTimes.date)
            apply()
        }
    }

    fun getCachedPrayerTimes(fallbackCity: String = "İstanbul"): PrayerTimes? {
        val city = prefs.getString("cached_city", fallbackCity) ?: fallbackCity
        val imsak = prefs.getString("cached_imsak", null) ?: return null
        val gunes = prefs.getString("cached_gunes", null) ?: return null
        val ogle = prefs.getString("cached_ogle", null) ?: return null
        val ikindi = prefs.getString("cached_ikindi", null) ?: return null
        val aksam = prefs.getString("cached_aksam", null) ?: return null
        val yatsi = prefs.getString("cached_yatsi", null) ?: return null
        val date = prefs.getString("cached_date", "") ?: ""

        return PrayerTimes(
            imsak = imsak,
            gunes = gunes,
            ogle = ogle,
            ikindi = ikindi,
            aksam = aksam,
            yatsi = yatsi,
            city = city,
            date = date
        )
    }

    private fun getDefaultFallbackPrayerTimes(
        city: String,
        lat: Double? = null,
        long: Double? = null
    ): PrayerTimes {
        return PrayerTimes(
            imsak = "05:40",
            gunes = "07:05",
            ogle = "13:15",
            ikindi = "16:10",
            aksam = "18:45",
            yatsi = "20:05",
            city = city,
            date = getCurrentFormattedDate(),
            latitude = lat,
            longitude = long
        )
    }

    private fun getCurrentFormattedDate(): String {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.forLanguageTag("tr-TR"))
        return sdf.format(Date())
    }
}
