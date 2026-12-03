package by.kapusta.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

private val LOADING_LINES = listOf(
    "🛰️ Сканируем цены в Евроопте...",
    "🕵️ Подглядываем за акциями Грошыка...",
    "🥔 Отбираем самый честный картофель...",
    "🧾 Считаем копейки в Копеечке...",
    "🐄 Договариваемся с молоком...",
    "📊 Сверяем чеки по 8 магазинам...",
    "🍳 Подбираем рецепты под вашу кухню...",
    "🥦 Выкидываем то, что вы не любите...",
    "💰 Считаем вашу капусту...",
    "✨ Наводим красоту в списке покупок..."
)

@Composable
fun LoadingScreen(onDone: () -> Unit) {
    var index by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        while (index < LOADING_LINES.size - 1) {
            delay(450)
            index++
        }
        delay(600)
        onDone()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🥬", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(24.dp))
        Text(
            LOADING_LINES[index],
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(24.dp))
        LinearProgressIndicator(
            progress = { (index + 1) / LOADING_LINES.size.toFloat() },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        Text(
            "Ищем лучшую цену для вас",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
