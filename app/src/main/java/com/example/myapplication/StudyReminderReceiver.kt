package com.example.myapplication

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

import com.google.firebase.database.FirebaseDatabase

private const val STUDY_PREFS = "study_preferences"
private const val COUNTER_DATE = "counter_date"             // Для сброса счетчика карточек
private const val LEARNED_TODAY_COUNT = "learned_today_count"
private const val NICKNAME_PREFS = "user_preferences"
private const val NICKNAME_KEY = "nickname"
private const val CHANNEL_ID = "study_reminders"
private const val NOTIFICATION_ID = 1001

fun incrementLearnedToday(context: Context, flashcard: Flashcard) {
    val today = todayString()
    val preferences = context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE)

    val savedDate = preferences.getString(COUNTER_DATE, null)
    
    // Получаем список слов (уникальных), которые уже учили сегодня
    val learnedWords = if (savedDate == today) {
        preferences.getStringSet("learned_words_set", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
    } else {
        mutableSetOf()
    }

    // Создаем уникальный ID карточки из её сторон (чтобы не было багов с одинаковыми словами в разных колодах)
    val cardId = "${flashcard.front}_${flashcard.back}"
    
    // Если мы УЖЕ выучили это слово сегодня, просто выходим
    if (learnedWords.contains(cardId)) {
        return
    }

    // Если нет, добавляем в список
    learnedWords.add(cardId)
    val newCount = learnedWords.size

    preferences.edit()
        .putString(COUNTER_DATE, today)
        .putStringSet("learned_words_set", learnedWords)
        .putInt(LEARNED_TODAY_COUNT, newCount)
        .apply()

    // Синхронизируем прогресс с Firebase
    val nickname = context.getSharedPreferences(NICKNAME_PREFS, Context.MODE_PRIVATE)
        .getString(NICKNAME_KEY, null)
    if (!nickname.isNullOrBlank()) {
        val updates = mapOf<String, Any>(
            "learned_today" to newCount,
            "last_active_date" to today
        )
        FirebaseDatabase.getInstance().getReference("users/$nickname").updateChildren(updates)
    }
}

fun getLearnedToday(context: Context): Int {
    val today = todayString()
    val preferences = context.getSharedPreferences(STUDY_PREFS, Context.MODE_PRIVATE)

    // Используем COUNTER_DATE, чтобы просто сбросить счетчик визуально
    if (preferences.getString(COUNTER_DATE, null) != today) {
        preferences.edit()
            .putString(COUNTER_DATE, today)
            .putInt(LEARNED_TODAY_COUNT, 0)
            .remove("learned_words_set")
            .apply()
        return 0
    }

    return preferences.getInt(LEARNED_TODAY_COUNT, 0)
}

private fun todayString(): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

class StudyReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (getLearnedToday(context) >= XpSystem.DAILY_STUDY_TARGET) {
            return
        }

        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notificationManager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_ID,
                    context.getString(R.string.study_reminders_channel_name),
                    NotificationManager.IMPORTANCE_DEFAULT
                )
            )
        }

        val contentIntent = PendingIntent.getActivity(
            context,
            0,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(context.getString(R.string.study_reminders_notification_title))
            .setContentText(context.getString(R.string.study_reminders_notification_text))
            .setContentIntent(contentIntent)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(NOTIFICATION_ID, notification)
    }
}
