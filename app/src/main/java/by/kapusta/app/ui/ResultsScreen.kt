package by.kapusta.app.ui

import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import by.kapusta.app.data.Catalog
import by.kapusta.app.data.PlanResult
import by.kapusta.app.logic.priceFor
import coil.compose.AsyncImage

private fun byn(value: Double): String = "%.2f".format(value) + " BYN"

/**
 * Results read like a report: running header, section headings at body size,
 * a big figure with a "Рис. N." caption, ruled price table, underline tabs,
 * recipe figures with captions, ruled shopping checklist, wash totals.
 */
@Composable
fun ResultsScreen(plan: PlanResult, initialTab: Int = 0, onRestart: () -> Unit) {
    var tab by remember { mutableIntStateOf(initialTab) }
    val ruleColor = MaterialTheme.colorScheme.outline

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .sideRules(ruleColor)
    ) {
        item {
            DocHeader(left = "КАПУСТА(1)", center = "результат подбора", right = "§ 1")
        }

        // ── § 1. Итог ────────────────────────────────────────────────
        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(18.dp))
                SectionHeading("ИТОГ КОРЗИНЫ")
                Spacer(Modifier.height(6.dp))
                Text(
                    if (plan.savings > 0.5) "−" + byn(plan.savings) + " / нед." else byn(plan.total) + " / нед.",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(4.dp))
                FigCaption(
                    "Рис. 1. " + if (plan.savings > 0.5)
                        "экономия против средней цены по магазинам (" + byn(plan.baseline) + ")"
                    else "цены подобраны честно — средняя цена: " + byn(plan.baseline)
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Порций на неделю: ${plan.portions} · порция ${byn(plan.perPortion)} · бюджет ${plan.budget.toInt()} BYN" +
                        if (plan.overBudget) " · чуть выше бюджета — можно убрать перекус" else "",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(18.dp))
            }
        }

        // ── § 2. Цены по магазинам: ruled table ─────────────────────
        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                SectionHeading("ЦЕНЫ ПО МАГАЗИНАМ")
                Spacer(Modifier.height(6.dp))
            }
            Column(Modifier.border(1.dp, MaterialTheme.colorScheme.outline)) {
                plan.storeTotals.forEachIndexed { index, (store, total) ->
                    if (index > 0) Rule()
                    val chosen = store == plan.store
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            (Catalog.storeEmoji[store] ?: "🏪") + " " + store,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (chosen) FontWeight.Bold else FontWeight.Normal
                        )
                        if (chosen) {
                            Text(
                                "ваш выбор ",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        } else if (index == 0) {
                            Text(
                                "дешевле 🏆 ",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                        Text(
                            byn(total),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (chosen || index == 0) MaterialTheme.colorScheme.onSurface
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Column(Modifier.padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(6.dp))
                FigCaption("Цены пересчитаны для вашей корзины с учётом акций и средних цен сети")
                Spacer(Modifier.height(20.dp))
            }
        }

        // ── Tabs: underline package tabs ─────────────────────────────
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(28.dp)
            ) {
                UnderlineTab(selected = tab == 0, label = "РЕЦЕПТЫ §", onClick = { tab = 0 })
                UnderlineTab(selected = tab == 1, label = "ПОКУПКИ §", onClick = { tab = 1 })
            }
            Spacer(Modifier.height(14.dp))
        }

        if (tab == 0) {
            itemsIndexed(plan.meals, key = { i, _ -> "meal_$i" }) { index, pm ->
                RecipeFigure(
                    figureNo = index + 1,
                    day = pm.day,
                    mealLabel = pm.meal.emoji + " " + pm.meal.label,
                    recipe = pm.recipe,
                    showCalories = plan.countCalories
                )
            }
        } else {
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionHeading("ЛУЧШАЯ ПОКУПКА")
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "Вся корзина дешевле всего в «${plan.store}» — по вашим ценам.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(16.dp))
                }
            }
            if (plan.savingsTips.isNotEmpty()) {
                item {
                    Column(Modifier.padding(horizontal = 20.dp)) {
                        SectionHeading("УМНАЯ ЭКОНОМИЯ 🧠")
                        Spacer(Modifier.height(6.dp))
                    }
                    Column(Modifier.border(1.dp, MaterialTheme.colorScheme.outline)) {
                        plan.savingsTips.forEachIndexed { i, tip ->
                            if (i > 0) Rule()
                            Row(
                                Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    Catalog.homeEmoji(tip.product) + " " + tip.product,
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    "в «${tip.store}» −${"%.2f".format(tip.saved)} BYN",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                    Column(Modifier.padding(horizontal = 20.dp)) {
                        Spacer(Modifier.height(6.dp))
                        val extra = plan.savingsTips.sumOf { it.saved }
                        FigCaption("Если взять эти продукты там — сэкономите ещё ${"%.2f".format(extra)} BYN")
                        Spacer(Modifier.height(16.dp))
                    }
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionHeading("СПИСОК ПОКУПОК")
                    Spacer(Modifier.height(6.dp))
                }
            }
            items(plan.basket, key = { it.product }) { item ->
                ShoppingRow(
                    name = item.product,
                    qty = item.qty,
                    price = priceFor(item.basePrice, plan.store, item.product),
                    promo = item.product in plan.discountItems
                )
            }
            if (plan.atHome.isNotEmpty()) {
                item {
                    Column(Modifier.padding(horizontal = 20.dp)) {
                        Spacer(Modifier.height(14.dp))
                        SectionHeading("УЖЕ ДОМА (не покупаем) 💚")
                        Spacer(Modifier.height(6.dp))
                    }
                }
                items(plan.atHome, key = { "home_" + it.product }) { item ->
                    ShoppingRow(name = item.product, qty = item.qty, price = null, atHome = true)
                }
            }
            item {
                Spacer(Modifier.height(16.dp))
                WashPanel(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            "\$ итог · «${plan.store}»",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            byn(plan.total),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }

        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                CarbonButton(
                    text = "НАЧАТЬ ЗАНОВО ↺",
                    onClick = onRestart,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(28.dp))
            }
        }
    }
}

/** Recipe set as a figure: flush image, hairline frame, "Рис. N." caption. */
@Composable
private fun RecipeFigure(
    figureNo: Int,
    day: String,
    mealLabel: String,
    recipe: by.kapusta.app.data.Recipe,
    showCalories: Boolean
) {
    var expanded by remember(recipe.id) { mutableStateOf(false) }
    Column(Modifier.padding(horizontal = 20.dp)) {
        Spacer(Modifier.height(6.dp))
        Column(
            Modifier
                .fillMaxWidth()
                .animateContentSize()
                .border(1.dp, MaterialTheme.colorScheme.outline)
                .clickable { expanded = !expanded }
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                if (recipe.imageUrl != null) {
                    AsyncImage(
                        model = recipe.imageUrl,
                        contentDescription = recipe.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(contentAlignment = Alignment.Center) {
                        Text(recipe.emoji, style = MaterialTheme.typography.displayMedium)
                    }
                }
            }
            Column(Modifier.padding(16.dp)) {
                Text(
                    recipe.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                FigCaption(
                    "Рис. $figureNo. $day · $mealLabel · ⏱ ${recipe.timeMin} мин" +
                        if (showCalories) " · 🔥 ${recipe.kcal} ккал" else ""
                )
                Spacer(Modifier.height(10.dp))
                Text(
                    if (expanded) "— свернуть" else "§ как готовить и продукты",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
                if (expanded) {
                    Spacer(Modifier.height(12.dp))
                    Rule()
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "ПРОДУКТЫ",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(4.dp))
                    recipe.ingredients.forEach { ing ->
                        Text(
                            "· ${ing.name} — ${ing.qty}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "ПРИГОТОВЛЕНИЕ",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(4.dp))
                    recipe.steps.forEachIndexed { i, step ->
                        Text(
                            "%02d.".format(i + 1) + " $step",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(vertical = 3.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "→ ${recipe.tip}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Spacer(Modifier.height(14.dp))
    }
}

/** Ruled checklist row with monospace [x]/[ ] marker. */
@Composable
private fun ShoppingRow(
    name: String,
    qty: String,
    price: Double?,
    promo: Boolean = false,
    atHome: Boolean = false
) {
    var checked by remember(name) { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = !atHome) { checked = !checked }
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            when {
                atHome -> "[✓]"
                checked -> "[x]"
                else -> "[\u00a0]"
            },
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = if (checked || atHome) MaterialTheme.colorScheme.onSurface
            else MaterialTheme.colorScheme.tertiary
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(
                Catalog.homeEmoji(name) + " " + name + if (promo) " 🔥" else "",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (promo) FontWeight.Bold else FontWeight.Normal
            )
            Text(
                if (promo) "$qty · акция −15%" else qty,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = if (promo) FontWeight.Bold else FontWeight.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (price != null) {
            Text(
                byn(price),
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        } else {
            Text(
                "дома",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}
