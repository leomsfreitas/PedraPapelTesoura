package br.edu.ifsp.scl.sc3045366.pedrapapeltesoura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3045366.pedrapapeltesoura.ui.RockPaperScissorsTheme

enum class Move(val resId: Int) {
    ROCK(R.drawable.ic_rock),
    PAPER(R.drawable.ic_paper),
    SCISSORS(R.drawable.ic_scissor)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RockPaperScissorsTheme {
                RockPaperScissorsApp()
            }
        }
    }
}

@Composable
fun RockPaperScissorsApp() {
    var playerCount by remember { mutableIntStateOf(1) }
    var gameResultResId by remember { mutableStateOf<Int?>(null) }
    var opponentMoves by remember { mutableStateOf(listOf<Move>()) }

    var userMove by remember { mutableStateOf<Move?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Rock Paper Scissors",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Spacer(Modifier.width(8.dp))
            Text("Players: ", fontSize = 18.sp)

            RadioButton(
                selected = playerCount == 1,
                onClick = { playerCount = 1 }
            )
            Text("1", modifier = Modifier.clickable { playerCount = 1 })

            Spacer(Modifier.width(8.dp))

            RadioButton(
                selected = playerCount == 2,
                onClick = { playerCount = 2 }
            )
            Text("2", modifier = Modifier.clickable { playerCount = 2 })
        }

        Spacer(Modifier.height(32.dp))

        Text("Make your move", fontSize = 24.sp)

        Spacer(Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Move.entries.forEach { userChoice ->
                Image(
                    painter = painterResource(userChoice.resId),
                    contentDescription = userChoice.name,
                    modifier = Modifier
                        .size(100.dp)
                        .clickable {
                            userMove = userChoice

                            val players = List(playerCount) { Move.entries.random() }
                            opponentMoves = players
                            gameResultResId = calculateWinnerResId(userChoice, players)
                        }
                )
            }
        }

        Spacer(Modifier.height(32.dp))

        if (userMove != null && opponentMoves.isNotEmpty() && gameResultResId != null) {

            Image(
                painter = painterResource(gameResultResId!!),
                contentDescription = "Game Result",
                modifier = Modifier.size(150.dp)
            )

            Spacer(Modifier.height(16.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("You", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Image(
                            painter = painterResource(id = userMove!!.resId),
                            contentDescription = "Your move",
                            modifier = Modifier.size(70.dp)
                        )
                    }

                    Text(
                        " VS ",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        opponentMoves.forEachIndexed { index, move ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("Player ${index + 1}", fontSize = 14.sp)
                                Image(
                                    painter = painterResource(id = move.resId),
                                    contentDescription = "Player ${index + 1} move",
                                    modifier = Modifier.size(70.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

fun calculateWinnerResId(player: Move, players: List<Move>): Int {
    val allMoves = (listOf(player) + players).toSet()

    if (allMoves.size == 1 || allMoves.size == 3) return R.drawable.ic_draw

    val movesList = allMoves.toList()
    val winningMove = when {
        movesList.contains(Move.ROCK) && movesList.contains(Move.SCISSORS) -> Move.ROCK
        movesList.contains(Move.SCISSORS) && movesList.contains(Move.PAPER) -> Move.SCISSORS
        else -> Move.PAPER
    }

    return if (player == winningMove) R.drawable.ic_win else R.drawable.ic_lose
}
