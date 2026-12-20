# Greece Holiday Alarm — Android Studio project

This version schedules a local Android alarm notification at 9:00 AM Europe/Athens time on the day before each holiday in its hard-coded 2027 list.

## Install/build
1. Download and unzip this project on a computer.
2. Open the folder in Android Studio and wait for Gradle sync.
3. Build > Build APK(s), then install the APK on your Android phone.
4. Open the app once to schedule alarms, and grant notification permission.

## Notes
- This is a starter Android Studio project, not a prebuilt APK.
- It uses Android AlarmManager.setAndAllowWhileIdle; alarms may be delayed by OS/battery policy, and this isn't a guaranteed exact-time alarm.
- Schedule is at 9 AM local Greece time the day before each listed date.
- List covers 2027 only and is hard-coded. It needs updates each year; public, bank, and sector-specific holidays can differ.
- The 1 May 2027 substitute holiday requires official confirmation and is not treated as a confirmed substitute date.
