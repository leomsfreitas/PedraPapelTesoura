package br.edu.ifsp.scl.sc3045366.pedrapapeltesoura.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun RockPaperScissorsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Purple40,
            secondary = PurpleGrey40,
            tertiary = Pink40
        ),
        content = content
    )
}