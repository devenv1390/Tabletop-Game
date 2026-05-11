package com.tabletop.game

import kotlin.jvm.JvmInline

@JvmInline
value class PlayerId(val value: String) {
    init {
        require(value.isNotBlank()) { "Player id cannot be blank." }
    }
}

data class Player(
    val id: PlayerId,
    val name: String,
) {
    init {
        require(name.isNotBlank()) { "Player name cannot be blank." }
    }
}

data class Seat(
    val index: Int,
    val player: Player,
) {
    init {
        require(index >= 0) { "Seat index cannot be negative." }
    }
}

data class BoardGameSession(
    val title: String,
    val seats: List<Seat>,
    val activeSeatIndex: Int = 0,
) {
    init {
        require(title.isNotBlank()) { "Session title cannot be blank." }
        require(seats.isNotEmpty()) { "A session needs at least one player." }
        require(activeSeatIndex in seats.indices) { "Active seat must exist in seats." }
    }

    val activePlayer: Player
        get() = seats[activeSeatIndex].player

    fun advanceTurn(): BoardGameSession =
        copy(activeSeatIndex = (activeSeatIndex + 1) % seats.size)

    companion object {
        fun create(title: String, players: List<Player>): BoardGameSession {
            require(players.isNotEmpty()) { "A session needs at least one player." }

            return BoardGameSession(
                title = title,
                seats = players.mapIndexed { index, player -> Seat(index, player) },
            )
        }
    }
}

fun sampleSession(): BoardGameSession =
    BoardGameSession.create(
        title = "Tabletop Night",
        players = listOf(
            Player(PlayerId("p1"), "Alice"),
            Player(PlayerId("p2"), "Bo"),
            Player(PlayerId("p3"), "Chen"),
        ),
    )
