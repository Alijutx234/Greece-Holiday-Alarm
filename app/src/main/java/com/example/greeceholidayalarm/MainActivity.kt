
package com.example.greeceholidayalarm

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        createChannel()
        requestNotificationPermission()
        scheduleHolidayAlarms()

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 42, 36, 36)
        }

        layout.addView(TextView(this).apply {
            text = "🇬🇷 Greece Holiday Alarm\n\n" +
                    "Alarm set for 9:00 AM on the day before " +
                    "each listed 2027 holiday.\n\n" +
                    "Enable Android notifications for this app."
            textSize = 20f
        })

        HolidayAlarmReceiver.holidays.forEach { holiday ->
            layout.addView(TextView(this).apply {
                text = "${holiday.first} — ${holiday.second}"
                textSize = 16f
                setPadding(0, 16, 0, 4)
            })
        }

        layout.addView(TextView(this).apply {
            text = "\nOpen the app once after installation " +
                    "to schedule alarms.\n\n" +
                    "Holiday dates are hard-coded for 2027 " +
                    "and need yearly updates."
            textSize = 14f
        })

        setContentView(layout)
    }

    private fun requestNotificationPermission() {

        if (
            Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                10
            )
        }
    }

    private fun scheduleHolidayAlarms() {

        val alarmManager =
            ContextCompat.getSystemService(
                this,
                AlarmManager::class.java
            ) ?: return

        HolidayAlarmReceiver.holidays.forEachIndexed { index, holiday ->

            val holidayDate = LocalDate.parse(holiday.first)

            val alarmDateTime = LocalDateTime.of(
                holidayDate.minusDays(1),
                LocalTime.of(9, 0)
            )

            val trigger = alarmDateTime
                .atZone(ZoneId.of("Europe/Athens"))
                .toInstant()
                .toEpochMilli()

            if (trigger <= System.currentTimeMillis()) {
                return@forEachIndexed
            }

            val intent = Intent(
                this,
                HolidayAlarmReceiver::class.java
            ).apply {
                putExtra("holiday", holiday.second)
                putExtra("date", holiday.first)
            }

            val pendingIntent = PendingIntent.getBroadcast(
                this,
                index,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                        PendingIntent.FLAG_IMMUTABLE
            )

            alarmManager.setAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                trigger,
                pendingIntent
            )
        }
    }

    private fun createChannel() {

        if (Build.VERSION.SDK_INT >= 26) {

            val notificationManager =
                ContextCompat.getSystemService(
                    this,
                    NotificationManager::class.java
                ) ?: return

            val channel = NotificationChannel(
                "holiday_alarm",
                "Greece holiday alarms",
                NotificationManager.IMPORTANCE_HIGH
            )

            notificationManager.createNotificationChannel(channel)
        }
    }
}
