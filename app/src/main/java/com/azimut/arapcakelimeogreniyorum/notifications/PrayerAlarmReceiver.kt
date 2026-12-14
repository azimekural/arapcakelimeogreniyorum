package com.azimut.arapcakelimeogreniyorum.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class PrayerAlarmReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val prayerName = intent.getStringExtra(EXTRA_PRAYER_NAME) ?: "Namaz"
        val notificationManager = PrayerNotificationManager(context)
        notificationManager.showPrayerNotification(prayerName)
    }

    companion object {
        const val EXTRA_PRAYER_NAME = "extra_prayer_name"
    }
}
