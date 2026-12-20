package com.example.greeceholidayalarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class HolidayAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val name = intent.getStringExtra("holiday") ?: "Public holiday"
        val date = intent.getStringExtra("date") ?: ""
        val notification = NotificationCompat.Builder(context, "holiday_alarm")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Tomorrow is a public holiday in Greece 🇬🇷")
            .setContentText("$name — $date")
            .setStyle(NotificationCompat.BigTextStyle().bigText("$name is tomorrow ($date)."))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()
        try { NotificationManagerCompat.from(context).notify(date.hashCode(), notification) } catch (_: SecurityException) { }
    }

    companion object {
        val holidays = listOf(
            "2027-01-01" to "New Year's Day",
            "2027-01-06" to "Epiphany",
            "2027-03-15" to "Clean Monday",
            "2027-03-25" to "Greek Independence Day",
            "2027-04-30" to "Orthodox Good Friday",
            "2027-05-01" to "Labour Day (date falls on Holy Saturday; substitute depends on official announcement)",
            "2027-05-02" to "Orthodox Easter Sunday",
            "2027-05-03" to "Easter Monday",
            "2027-06-21" to "Whit Monday",
            "2027-08-15" to "Assumption Day",
            "2027-10-28" to "Ohi Day",
            "2027-12-25" to "Christmas Day",
            "2027-12-26" to "Second Day of Christmas"
        )
    }
}
