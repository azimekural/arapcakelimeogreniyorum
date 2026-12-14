package com.azimut.arapcakelimeogreniyorum.data.model

/**
 * Model representing the 6 daily Islamic prayer times (Diyanet standard).
 */
data class PrayerTimes(
    val imsak: String = "05:30",
    val gunes: String = "07:00",
    val ogle: String = "13:15",
    val ikindi: String = "16:20",
    val aksam: String = "18:50",
    val yatsi: String = "20:15",
    val city: String = "İstanbul",
    val date: String = "",
    val latitude: Double? = null,
    val longitude: Double? = null
) {
    fun toList(): List<Pair<PrayerType, String>> = listOf(
        PrayerType.IMSAK to imsak,
        PrayerType.GUNES to gunes,
        PrayerType.OGLE to ogle,
        PrayerType.IKINDI to ikindi,
        PrayerType.AKSAM to aksam,
        PrayerType.YATSI to yatsi
    )
}

enum class PrayerType(
    val titleTr: String,
    val titleAr: String,
    val iconRes: String
) {
    IMSAK("İmsak", "الْإِمْسَاك", "ic_imsak"),
    GUNES("Güneş", "الشُّرُوق", "ic_gunes"),
    OGLE("Öğle", "الظُّهْر", "ic_ogle"),
    IKINDI("İkindi", "الْعَصْر", "ic_ikindi"),
    AKSAM("Akşam", "الْمَغْرِب", "ic_aksam"),
    YATSI("Yatsı", "الْعِشَاء", "ic_yatsi");

    fun next(): PrayerType = when (this) {
        IMSAK -> GUNES
        GUNES -> OGLE
        OGLE -> IKINDI
        IKINDI -> AKSAM
        AKSAM -> YATSI
        YATSI -> IMSAK
    }
}
