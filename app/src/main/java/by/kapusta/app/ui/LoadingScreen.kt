package by.kapusta.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.style.TextAlign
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
 * Loading in the "Fresh Market" language: a big leafy emoji bubble,
 * a white speech-bubble card with rotating status, rounded progress.
 */
@Composable
fun LoadingScreen(onDone: () -> Unit) {
    var index by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) {
        LOADING_LINES.forEachIndexed { i, _ ->
            index = i
            delay(450)
        }
        delay(600)
        onDone()
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))
        EmojiCircle(emoji = "🥬", size = 96, fontSize = 48)
        Spacer(Modifier.height(28.dp))
        Box(
            modifier = Modifier
                .shadow(elevation = 14.dp, shape = RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(horizontal = 22.dp, vertical = 18.dp)
        ) {
            Text(
                LOADING_LINES[index],
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(Modifier.height(24.dp))
        RoundedProgress(
            fraction = (index + 1) / LOADING_LINES.size.toFloat(),
            modifier = Modifier.fillMaxWidth(0.65f)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            "ищем лучшую цену для вас",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.weight(1.2f))
    }
}
