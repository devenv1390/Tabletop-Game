package com.tabletop.game

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class BoardGameSessionTest {
    @Test
    fun advancesTurnInSeatOrder() {
        val session = sampleSession()

        val next = session.advanceTurn()

        assertEquals("Bo", next.activePlayer.name)
    }

    @Test
    fun wrapsTurnToFirstPlayer() {
        val session = sampleSession()
            .advanceTurn()
            .advanceTurn()

        val next = session.advanceTurn()

        assertEquals("Alice", next.activePlayer.name)
    }

    @Test
    fun rejectsEmptyPlayerList() {
        assertFailsWith<IllegalArgumentException> {
            BoardGameSession.create("Empty table", emptyList())
        }
    }
}
