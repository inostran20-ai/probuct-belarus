package by.kapusta.app.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onPick: () -> Unit,
    onSupport: () -> Unit,
    hasSavedPlan: Boolean = false,
    onSavedRecipes: () -> Unit = {},
    onSavedPurchases: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(84.dp)
                .clip(RoundedCornerShape(28.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("\ud83e\udd6c", style = MaterialTheme.typography.displayLarge)
        }
        Spacer(Modifier.height(10.dp))
        Text(
            "Капуста BY",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Black
        )
        Text(
            "план питания и экономия по ценам Беларуси",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(28.dp))

        FilledActionCard(
            emoji = "\ud83d\uded2",
            title = "Подобрать",
            subtitle = "план питания под ваш бюджет",
            onClick = onPick
        )
        Spacer(Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                onClick = onSavedRecipes,
                enabled = hasSavedPlan,
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .weight(1f)
                    .alpha(if (hasSavedPlan) 1f else 0.55f)
            ) {
                Column(Modifier.padding(14.dp)) {
                    TintedBadge("\ud83c\udf73", MaterialTheme.colorScheme.primaryContainer, size = 42.dp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Рецепты",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (hasSavedPlan) "ваш последний подбор" else "нет подбора",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Card(
                onClick = onSavedPurchases,
                enabled = hasSavedPlan,
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .weight(1f)
                    .alpha(if (hasSavedPlan) 1f else 0.55f)
            ) {
                Column(Modifier.padding(14.dp)) {
                    TintedBadge("\ud83e\uddfe", MaterialTheme.colorScheme.secondaryContainer, size = 42.dp)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Покупки",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (hasSavedPlan) "список к покупке" else "нет подбора",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
        Spacer(Modifier.height(14.dp))
        OutlinedActionCard(
            emoji = "\ud83d\udcac",
            title = "Поддержка",
            subtitle = "crypto \u00b7 market",
            badgeContainer = MaterialTheme.colorScheme.secondaryContainer,
            onClick = onSupport
        )
        Spacer(Modifier.height(14.dp))
        OutlinedActionCard(
            emoji = "\u2728",
            title = "Скоро...",
            subtitle = "что-то новенькое",
            badgeContainer = MaterialTheme.colorScheme.surfaceVariant,
            enabled = false,
            onClick = {}
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var tab by remember { mutableIntStateOf(0) }

    fun open(url: String) {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
            }
            Text("Поддержка", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(selected = tab == 0, onClick = { tab = 0 }, label = { Text("Crypto") })
            FilterChip(selected = tab == 1, onClick = { tab = 1 }, label = { Text("Market") })
        }
        Spacer(Modifier.height(16.dp))
        if (tab == 0) {
            SupportLinkCard(
                emoji = "\ud83e\udd16",
                title = "Чек в CryptoBot",
                subtitle = "Проверка и оплата через Telegram-бота",
                onClick = { open("https://t.me/send?start=IV57a6q8FBkN") }
            )
            Spacer(Modifier.height(12.dp))
            SupportLinkCard(
                emoji = "\ud83d\ude80",
                title = "Чек в xRocket",
                subtitle = "Оплата через xRocket Telegram",
                onClick = { open("https://t.me/xrocket?start=inv_9Mmq1HbRzQtCOnb") }
            )
        } else {
            SupportLinkCard(
                emoji = "\ud83d\udecd\ufe0f",
                title = "Товар в TG-маркете",
                subtitle = "Открыть страницу товара в Telegram",
                onClick = { open("https://t.me/happvpnsbot?start=item_683545") }
            )
        }
        Spacer(Modifier.height(24.dp))
        Text(
            "Мы рядом: если что-то не работает — напишите нам в Telegram. \ud83d\udc9a",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SupportLinkCard(emoji: String, title: String, subtitle: String, onClick: () -> Unit) {
    OutlinedActionCard(
        emoji = emoji,
        title = title,
        subtitle = subtitle,
        badgeContainer = MaterialTheme.colorScheme.primaryContainer,
        onClick = onClick
    )
}
