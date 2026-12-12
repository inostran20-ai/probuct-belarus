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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Home in the "Fresh Market" language: greeting, green hero card,
 * 2x2 quick tiles (like Bring!), stats chips.
 */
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
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(20.dp))

        // ── Greeting ────────────────────────────────────────────────
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Привет 👋", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "что готовим на этой неделе?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            EmojiCircle("🥬", size = 52, background = MaterialTheme.colorScheme.primaryContainer, fontSize = 26)
        }

        Spacer(Modifier.height(20.dp))

        // ── Hero: pick a plan ───────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(14.dp, RoundedCornerShape(26.dp), spotColor = Color(0x260E9F5F))
                .clip(RoundedCornerShape(26.dp))
                .background(heroGradient())
                .clickable(onClick = onPick)
                .padding(22.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(Color(0x33FFFFFF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🛒", style = MaterialTheme.typography.headlineSmall)
                    }
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "Подобрать план",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )
                    Spacer(Modifier.weight(1f))
                    Box(
                        Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Color(0x33FFFFFF)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                }
                Spacer(Modifier.height(14.dp))
                Text(
                    "Меню под ваш бюджет, цены по вашим магазинам и список покупок до копейки.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.92f)
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // ── Quick access tiles ──────────────────────────────────────
        SectionTitle("Быстрый доступ")
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickTile(
                emoji = "🍳",
                title = "Рецепты",
                subtitle = if (hasSavedPlan) "последний подбор" else "нет подбора",
                enabled = hasSavedPlan,
                tint = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.weight(1f),
                onClick = onSavedRecipes
            )
            QuickTile(
                emoji = "🧾",
                title = "Покупки",
                subtitle = if (hasSavedPlan) "список готов" else "нет подбора",
                enabled = hasSavedPlan,
                tint = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.weight(1f),
                onClick = onSavedPurchases
            )
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            QuickTile(
                emoji = "💬",
                title = "Поддержка",
                subtitle = "crypto · market",
                enabled = true,
                tint = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.weight(1f),
                onClick = onSupport
            )
            QuickTile(
                emoji = "✨",
                title = "Скоро...",
                subtitle = "новенькое",
                enabled = false,
                tint = MaterialTheme.colorScheme.outline,
                modifier = Modifier.weight(1f),
                onClick = {}
            )
        }

        Spacer(Modifier.height(24.dp))

        // ── Stats ───────────────────────────────────────────────────
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatChip("🥬 79 рецептов")
            StatChip("🏪 8 магазинов", tinted = false)
            StatChip("💰 15–70 BYN", tinted = false)
        }

        Spacer(Modifier.height(28.dp))
        Text(
            "Капуста BY · сделано для Беларуси 💚",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun QuickTile(
    emoji: String,
    title: String,
    subtitle: String,
    enabled: Boolean,
    tint: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .alpha(if (enabled) 1f else 0.55f)
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(16.dp)
    ) {
        EmojiCircle(emoji, size = 44, background = tint, fontSize = 21)
        Spacer(Modifier.height(12.dp))
        Text(title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(2.dp))
        Text(
            subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/**
 * Support: segmented tabs, link cards with emoji circles, soft note.
 */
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
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Spacer(Modifier.height(16.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            CircleIconButton(Icons.Filled.ArrowBack, "Назад", onClick = onBack)
            Spacer(Modifier.width(12.dp))
            Text("Поддержка", style = MaterialTheme.typography.headlineMedium)
        }
        Spacer(Modifier.height(18.dp))

        SegmentedTabs(tabs = listOf("Crypto", "Market"), selected = tab, onSelect = { tab = it })
        Spacer(Modifier.height(16.dp))

        Text(
            if (tab == 0)
                "Каждый чек идёт на развитие приложения: новые рецепты, точные цены и поддержка магазинов. Оплата — в Telegram."
            else
                "Товар партнёрского маркета откроется прямо в Telegram — без лишних шагов.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(14.dp))

        if (tab == 0) {
            LinkCard("🤖", "Чек в CryptoBot", "Проверка и оплата через Telegram-бота") {
                open("https://t.me/send?start=IV57a6q8FBkN")
            }
            Spacer(Modifier.height(12.dp))
            LinkCard("🚀", "Чек в xRocket", "Оплата через xRocket Telegram") {
                open("https://t.me/xrocket?start=inv_9Mmq1HbRzQtCOnb")
            }
        } else {
            LinkCard("🛍️", "Товар в TG-маркете", "Открыть страницу товара в Telegram") {
                open("https://t.me/happvpnsbot?start=item_683545")
            }
        }

        Spacer(Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(16.dp)
        ) {
            Text(
                "Мы рядом: если что-то не работает — напишите нам в Telegram. 💚",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun LinkCard(emoji: String, title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        EmojiCircle(emoji, size = 46, background = MaterialTheme.colorScheme.primaryContainer)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(
                subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            Icons.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
