package com.tabletop.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tabletop Game",
    ) {
        MaterialTheme {
            App()
        }
    }
}

@Composable
private fun App() {
    var session by remember { mutableStateOf(sampleSession()) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colors.background,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = session.title,
                style = MaterialTheme.typography.h4,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = "Active player: ${session.activePlayer.name}",
                style = MaterialTheme.typography.subtitle1,
            )
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                session.seats.forEach { seat ->
                    PlayerSeat(
                        seat = seat,
                        active = seat.index == session.activeSeatIndex,
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { session = session.advanceTurn() },
                modifier = Modifier.align(Alignment.Start),
            ) {
                Text("Next turn")
            }
        }
    }
}

@Composable
private fun PlayerSeat(
    seat: Seat,
    active: Boolean,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "${seat.index + 1}. ${seat.player.name}",
                style = MaterialTheme.typography.body1,
            )
            if (active) {
                Text(
                    text = "Taking turn",
                    color = MaterialTheme.colors.primary,
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    }
}
