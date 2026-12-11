package by.kapusta.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private val LOADING_LINES = listOf(
    "сканируем цены в Евроопте...",
    "подглядываем за акциями Грошыка...",
    "отбираем самый честный картофель...",
    "считаем копейки в Копеечке...",
    "договариваемся с молоком...",
    "сверяем чеки по 8 магазинам...",
    "подбираем рецепты под вашу кухню...",
    "выкидываем то, что вы не любите...",
    "считаем вашу капусту...",
    "наводим красоту в списке покупок..."
)

/**
 * Loading as the terminal block: the single dark mass of the page,
 * flush square-cornered carbon panel with monospace output and a cursor.
 */
@Composable
fun LoadingScreen(onDone: () -> Unit) {
    var index by remember { mutableIntStateOf(0) }
    var cursorOn by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        while (true) {
            cursorOn = !cursorOn
            delay(400)
            if (index < LOADING_LINES.size - 1) {
                index++
                delay(240)
            } else {
                delay(900)
                onDone()
                break
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Spacer(Modifier.height(48.dp))
        Text(
            "\$ kapusta --plan --budget \u2265 0",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(18.dp))
        TerminalPanel {
            Column(Modifier.padding(22.dp)) {
                LOADING_LINES.forEachIndexed { i, line ->
                    if (i <= index) {
                        Row(Modifier.padding(vertical = 3.dp)) {
                            Text(
                                "» ",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f)
                            )
                            Text(
                                line,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = if (i == index) FontWeight.Bold else FontWeight.Normal,
                                color = if (i == index) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.65f)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    if (cursorOn) "█" else "\u00a0",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
        Spacer(Modifier.height(24.dp))
        DocProgress((index + 1) / LOADING_LINES.size.toFloat())
        Spacer(Modifier.height(10.dp))
        Text(
            "ищем лучшую цену для вас",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}
