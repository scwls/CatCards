package com.example.myapplication

import org.junit.Assert.*
import org.junit.Test
import java.util.TimeZone

class WeeklyRewardsTest {
    @Test
    fun fourDistinctWeeksRepeatAcrossYearBoundary() {
        val weeks = listOf("2026-12-21", "2026-12-28", "2027-01-04", "2027-01-11")
            .map(::weeklyRewardsFor)
        assertEquals(4, weeks.toSet().size)
        assertEquals(weeks.first(), weeklyRewardsFor("2027-01-18"))
        weeks.forEach { rewards ->
            assertEquals(7, rewards.size)
            assertEquals(150, rewards.sumOf { it.xp })
            assertEquals(25, rewards.sumOf { it.paws })
            assertTrue(rewards.last().xp > 0 && rewards.last().paws > 0)
            rewards.take(6).forEachIndexed { day, reward ->
                assertEquals(day % 2 == 0, reward.xp > 0)
                assertEquals(day % 2 == 1, reward.paws > 0)
            }
        }
    }

    @Test
    fun timezoneAndDaylightSavingDoNotChangeScenario() {
        val original = TimeZone.getDefault()
        try {
            TimeZone.setDefault(TimeZone.getTimeZone("Europe/Berlin"))
            val before = weeklyRewardsFor("2027-03-22")
            val after = weeklyRewardsFor("2027-03-29")
            TimeZone.setDefault(TimeZone.getTimeZone("America/New_York"))
            assertEquals(before, weeklyRewardsFor("2027-03-22"))
            assertEquals(after, weeklyRewardsFor("2027-03-29"))
            assertNotEquals(before, after)
        } finally {
            TimeZone.setDefault(original)
        }
    }
}
