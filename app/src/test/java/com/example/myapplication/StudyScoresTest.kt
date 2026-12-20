package com.example.myapplication

import org.junit.Assert.assertEquals
import org.junit.Test

class StudyScoresTest {
    @Test fun unansweredCardsOnlyCountTowardTotal() {
        val cards = listOf(
            Flashcard("one", "один", true),
            Flashcard("two", "два", false),
            Flashcard("three", "три", true),
            Flashcard("four", "четыре")
        )
        assertEquals(listOf(1, 4, 2), studyScores(cards))
    }

    @Test fun retryReflectsResetAndNewAnswer() {
        val card = Flashcard("cat", "кот", false)
        val cards = listOf(card)
        assertEquals(listOf(1, 1, 0), studyScores(cards))
        card.isKnown = null
        assertEquals(listOf(0, 1, 0), studyScores(cards))
        card.isKnown = true
        assertEquals(listOf(0, 1, 1), studyScores(cards))
    }
}
