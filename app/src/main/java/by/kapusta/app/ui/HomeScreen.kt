package by.kapusta.app.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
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
        Text("🥬", style = MaterialTheme.typography.displayLarge)
        Spacer(Modifier.height(8.dp))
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
        Spacer(Modifier.height(32.dp))

        ActionCard(
            emoji = "🛒",
            title = "Подобрать",
            subtitle = "план питания под ваш бюджет",
            gradient = listOf(Color(0xFF2FA84F), Color(0xFF1E7A36)),
            onClick = onPick
        )
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallActionCard(
                modifier = Modifier.weight(1f),
                emoji = "🍳",
                title = "Рецепты",
                subtitle = if (hasSavedPlan) "ваш последний подбор" else "нет подбора",
                gradient = listOf(Color(0xFFFFA45C), Color(0xFFE8722B)),
                enabled = hasSavedPlan,
                onClick = onSavedRecipes
            )
            SmallActionCard(
                modifier = Modifier.weight(1f),
                emoji = "🧾",
                title = "Покупки",
                subtitle = if (hasSavedPlan) "список к покупке" else "нет подбора",
                gradient = listOf(Color(0xFF5A8DEE), Color(0xFF3358C4)),
                enabled = hasSavedPlan,
                onClick = onSavedPurchases
            )
        }
        Spacer(Modifier.height(16.dp))
        ActionCard(
            emoji = "💬",
            title = "Поддержка",
            subtitle = "crypto · market",
            gradient = listOf(Color(0xFF5A8DEE), Color(0xFF3358C4)),
            onClick = onSupport
        )
        Spacer(Modifier.height(16.dp))
        ActionCard(
            emoji = "✨",
            title = "Скоро...",
            subtitle = "что-то новенькое",
            gradient = listOf(Color(0xFFC7CCC7), Color(0xFFAEB4AE)),
            enabled = false,
            onClick = {}
        )
    }
}

@Composable
private fun ActionCard(
    emoji: String,
    title: String,
    subtitle: String,
    gradient: List<Color>,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val alpha = if (enabled) 1f else 0.55f
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .alpha(alpha)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.horizontalGradient(gradient))
                .clickable(enabled = enabled, onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(emoji, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.size(14.dp))
                Column {
                    Text(
                        title,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }
    }
}

@Composable
private fun SmallActionCard(
    modifier: Modifier,
    emoji: String,
    title: String,
    subtitle: String,
    gradient: List<Color>,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val alpha = if (enabled) 1f else 0.55f
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        modifier = modifier
            .height(110.dp)
            .alpha(alpha)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(gradient))
                .clickable(enabled = enabled, onClick = onClick)
                .padding(12.dp)
        ) {
            Column {
                Text(emoji, style = MaterialTheme.typography.headlineSmall)
                Spacer(Modifier.height(6.dp))
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.85f)
                )
            }
        }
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
                emoji = "🤖",
                title = "Чек в CryptoBot",
                subtitle = "Проверка и оплата через Telegram-бота",
                onClick = { open("https://t.me/send?start=IV57a6q8FBkN") }
            )
            Spacer(Modifier.height(12.dp))
            SupportLinkCard(
                emoji = "🚀",
                title = "Чек в xRocket",
                subtitle = "Оплата через xRocket Telegram",
                onClick = { open("https://t.me/xrocket?start=inv_9Mmq1HbRzQtCOnb") }
            )
        } else {
            SupportLinkCard(
                emoji = "🛍️",
                title = "Товар в TG-маркете",
                subtitle = "Открыть страницу товара в Telegram",
                onClick = { open("https://t.me/happvpnsbot?start=item_683545") }
            )
        }
        Spacer(Modifier.height(24.dp))
        Text(
            "Мы рядом: если что-то не работает — напишите нам в Telegram. 💚",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SupportLinkCard(emoji: String, title: String, subtitle: String, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.size(14.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold)
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
