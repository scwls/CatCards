package com.example.myapplication

import java.text.SimpleDateFormat
import java.util.Locale
import org.junit.Assert.*
import org.junit.Test

class StreakRecoveryTest {
    private fun time(value: String): Long =
        SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).parse(value)!!.time

    @Test
    fun recoveryLastsTwoCalendarDaysAfterFirstMiss() {
        assertFalse(StreakRecovery.available("2026-12-21", time("2026-12-22 23:59")))
        assertTrue(StreakRecovery.available("2026-12-21", time("2026-12-23 00:00")))
        assertTrue(StreakRecovery.available("2026-12-21", time("2026-12-24 23:59")))
        assertFalse(StreakRecovery.available("2026-12-21", time("2026-12-25 00:00")))
    }

    @Test
    fun invalidOrMissingDateCannotBeRecovered() {
        assertFalse(StreakRecovery.available(null))
        assertFalse(StreakRecovery.available(""))
        assertFalse(StreakRecovery.available("2026-02-31"))
    }
}
