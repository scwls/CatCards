package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Test

class StreakPawRewardsTest {
    @Test
    fun milestoneAmountsAndOrdinaryDays() {
        assertEquals(0, StreakPawRewards.amountFor(1))
        assertEquals(3, StreakPawRewards.amountFor(3))
        assertEquals(10, StreakPawRewards.amountFor(10))
        assertEquals(45, StreakPawRewards.amountFor(30))
        assertEquals(120, StreakPawRewards.amountFor(120))
        assertEquals(180, StreakPawRewards.amountFor(180))
        assertEquals(300, StreakPawRewards.amountFor(365))
        assertEquals(500, StreakPawRewards.amountFor(730))
        assertEquals(0, StreakPawRewards.amountFor(731))
    }

    @Test
    fun recurringPayoutsAndNextMilestone() {
        assertEquals(120, StreakPawRewards.amountFor(120))
        assertEquals(120, StreakPawRewards.amountFor(150))
        assertEquals(120, StreakPawRewards.amountFor(750))
        assertEquals(120 to 120, StreakPawRewards.nextAfter(100))
        assertEquals(365 to 300, StreakPawRewards.nextAfter(360))
        assertEquals(750 to 120, StreakPawRewards.nextAfter(730))
    }
}
