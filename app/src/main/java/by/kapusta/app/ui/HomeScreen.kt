package by.kapusta.app.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

/**
 * Home as the title page of a man page on bond paper:
 * running header, framed column, hero headline, graphite lead,
 * one carbon action, ruled action rows, gridded footer strip.
 */
@Composable
fun HomeScreen(
    onPick: () -> Unit,
    onSupport: () -> Unit,
    hasSavedPlan: Boolean = false,
    onSavedRecipes: () -> Unit = {},
    onSavedPurchases: () -> Unit = {}
) {
    val ruleColor = MaterialTheme.colorScheme.outline
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .sideRules(ruleColor)
    ) {
        DocHeader(left = "КАПУСТА(1)", center = "планировщик меню", right = "BY")

        // ── Hero ─────────────────────────────────────────────────────
        Column(Modifier.padding(horizontal = 20.dp)) {
            Spacer(Modifier.height(32.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🥬", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.width(10.dp))
                Text(
                    "kapusta",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    "(1)",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
            Spacer(Modifier.height(14.dp))
            LeadText(
                "План питания по ценам Беларуси: подбираем меню под ваш бюджет, " +
                    "сравниваем корзину в ваших магазинах и считаем каждую копейку. " +
                    "79 рецептов, реальные цены, честная экономия."
            )
            Spacer(Modifier.height(24.dp))
            CarbonButton(
                text = "ПОДОБРАТЬ ПЛАН  \u203a",
                onClick = onPick,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
        }

        // ── Saved plan panel: ruled rows inside a hairline frame ────
        Column(
            Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            PanelRow(
                emoji = "🍳",
                title = "Рецепты",
                subtitle = if (hasSavedPlan) "ваш последний подбор" else "нет сохранённого подбора",
                enabled = hasSavedPlan,
                onClick = onSavedRecipes
            )
            Rule()
            PanelRow(
                emoji = "🧾",
                title = "Покупки",
                subtitle = if (hasSavedPlan) "список к походу в магазин" else "нет сохранённого подбора",
                enabled = hasSavedPlan,
                onClick = onSavedPurchases
            )
        }

        Spacer(Modifier.height(12.dp))
        Column(Modifier.padding(horizontal = 20.dp)) {
            OutlineButton(
                text = "ПОДДЕРЖКА  \u203a",
                onClick = onSupport,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(12.dp))
            OutlineButton(
                text = "СКОРО...",
                onClick = {},
                modifier = Modifier.fillMaxWidth(),
                enabled = false
            )
        }

        // ── Gridded footer strip ─────────────────────────────────────
        Spacer(Modifier.height(28.dp))
        Rule()
        Row(Modifier.fillMaxWidth().height(76.dp)) {
            FooterCell("79", "рецептов", Modifier.weight(1f))
            VerticalRule()
            FooterCell("8", "магазинов", Modifier.weight(1f))
            VerticalRule()
            FooterCell("15–70", "BYN в неделю", Modifier.weight(1f))
        }
        Rule()
        Text(
            "© Капуста BY · сделано для Беларуси 💚",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.tertiary,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        )
    }
}

@Composable
private fun PanelRow(emoji: String, title: String, subtitle: String, enabled: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(if (enabled) 1f else 0.5f)
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TintedBadge(emoji)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            "\u203a",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}

@Composable
private fun FooterCell(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "[$value]",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(2.dp))
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}

@Composable
private fun VerticalRule() {
    Box(
        Modifier
            .width(1.dp)
            .height(76.dp)
            .background(MaterialTheme.colorScheme.outline)
    )
}

/**
 * Support as a documentation appendix: underline tabs (crypto / market),
 * link rows in a hairline frame, wash note at the bottom.
 */
@Composable
fun SupportScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var tab by remember { mutableIntStateOf(0) }

    fun open(url: String) {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    val ruleColor = MaterialTheme.colorScheme.outline
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .sideRules(ruleColor)
    ) {
        DocHeader(left = "КАПУСТА(1)", center = "поддержка", right = "§ A.1")

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
            }
            SectionHeading("ПОДДЕРЖКА ПРОЕКТА")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            UnderlineTab(selected = tab == 0, label = "CRYPTO", onClick = { tab = 0 }, modifier = Modifier.weight(1f))
            UnderlineTab(selected = tab == 1, label = "MARKET", onClick = { tab = 1 }, modifier = Modifier.weight(1f))
        }
        Rule()
        Spacer(Modifier.height(16.dp))

        if (tab == 0) {
            LeadText(
                "Каждый чек идёт на развитие приложения: новые рецепты, " +
                    "точные цены и поддержку магазинов. Оплата — в Telegram.",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(Modifier.height(14.dp))
        } else {
            LeadText(
                "Товар партнёрского маркета откроется прямо в Telegram — " +
                    "без лишних шагов.",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(Modifier.height(14.dp))
        }

        Column(
            Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.outline)
        ) {
            if (tab == 0) {
                LinkRow("🤖", "Чек в CryptoBot", "Проверка и оплата через Telegram-бота") {
                    open("https://t.me/send?start=IV57a6q8FBkN")
                }
                Rule()
                LinkRow("🚀", "Чек в xRocket", "Оплата через xRocket Telegram") {
                    open("https://t.me/xrocket?start=inv_9Mmq1HbRzQtCOnb")
                }
            } else {
                LinkRow("🛍️", "Товар в TG-маркете", "Открыть страницу товара в Telegram") {
                    open("https://t.me/happvpnsbot?start=item_683545")
                }
            }
        }

        Spacer(Modifier.height(16.dp))
        WashPanel(modifier = Modifier.padding(horizontal = 20.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "$ man kapusta-support",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Мы рядом: если что-то не работает — напишите нам в Telegram. 💚",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun LinkRow(emoji: String, title: String, subtitle: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TintedBadge(emoji)
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(
                title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(
            "\u2197",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}
