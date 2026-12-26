package com.example.myapplication

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

internal object StreakRecovery {
    var restoring: Boolean = false
        internal set
    // The first missed day ends two dates after the last completed study day.
    // Recovery is available for the following two calendar days.
    fun available(lastCompleted: String?, now: Long = System.currentTimeMillis()): Boolean {
        if (lastCompleted.isNullOrBlank()) return false
        val format = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }
        val last = try { format.parse(lastCompleted) } catch (_: Exception) { null } ?: return false
        val start = Calendar.getInstance().apply {
            time = last
            add(Calendar.DAY_OF_YEAR, 2)
        }.timeInMillis
        val end = Calendar.getInstance().apply {
            time = last
            add(Calendar.DAY_OF_YEAR, 4)
        }.timeInMillis
        return now in start until end
    }
}
