package by.kapusta.app.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import by.kapusta.app.data.Catalog
import by.kapusta.app.data.PlanResult
import by.kapusta.app.logic.priceFor
import coil.compose.AsyncImage

private fun byn(value: Double): String = "%.2f".format(value) + " BYN"

/**
 * Results in the "Fresh Market" language: a green savings hero,
 * a scroll strip of store mini-cards, segmented tabs, big rounded
 * recipe cards with photo + scrim, round-checkbox shopping list.
 */
@Composable
fun ResultsScreen(plan: PlanResult, initialTab: Int = 0, onRestart: () -> Unit) {
    var tab by remember { mutableIntStateOf(initialTab) }

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        // ── Header ──────────────────────────────────────────────
        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(28.dp))
                Text("Ваш план готов! 🎉", style = MaterialTheme.typography.headlineLarge)
                Spacer(Modifier.height(8.dp))
                Row {
                    StatChip("🍽 ${plan.portions} порций")
                    Spacer(Modifier.width(8.dp))
                    StatChip("📅 на неделю", tinted = false)
                }
                Spacer(Modifier.height(16.dp))
            }
        }

        // ── Savings hero ────────────────────────────────────────
        item {
            Box(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
                    .shadow(elevation = 14.dp, shape = RoundedCornerShape(26.dp))
                    .clip(RoundedCornerShape(26.dp))
                    .background(heroGradient())
            ) {
                Column(Modifier.padding(22.dp)) {
                    Text(
                        if (plan.savings > 0.5) "ЭКОНОМИЯ ЗА НЕДЕЛЮ" else "СТОИМОСТЬ ЗА НЕДЕЛЮ",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        if (plan.savings > 0.5) "−" + byn(plan.savings) else byn(plan.total),
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        if (plan.savings > 0.5)
                            "против средней цены " + byn(plan.baseline) + " · порция " + byn(plan.perPortion)
                        else
                            "средняя цена: " + byn(plan.baseline) + " · порция " + byn(plan.perPortion),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                    if (plan.overBudget) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "⚠ чуть выше бюджета ${plan.budget.toInt()} BYN — можно убрать перекус",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFFFFE08A)
                        )
                    }
                }
            }
            Spacer(Modifier.height(22.dp))
        }

        // ── Store comparison strip ──────────────────────────────
        item {
            Column(Modifier.padding(start = 20.dp)) {
                SectionTitle("Цены по магазинам 🛒")
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    plan.storeTotals.forEachIndexed { index, (store, total) ->
                        StoreMiniCard(
                            store = store,
                            total = total,
                            chosen = store == plan.store,
                            cheapest = index == 0
                        )
                    }
                }
                Spacer(Modifier.height(22.dp))
            }
        }

        // ── Tabs ────────────────────────────────────────────────
        item {
            SegmentedTabs(
                tabs = listOf("🍳 Рецепты", "🧾 Покупки"),
                selected = tab,
                onSelect = { tab = it },
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
        }

        if (tab == 0) {
            itemsIndexed(plan.meals, key = { i, _ -> "meal_$i" }) { index, pm ->
                RecipeCard(
                    day = pm.day,
                    mealLabel = pm.meal.emoji + " " + pm.meal.label,
                    recipe = pm.recipe,
                    showCalories = plan.countCalories,
                    figureNo = index + 1
                )
            }
        } else {
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        "Вся корзина дешевле всего в «${plan.store}» — по вашим ценам.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(14.dp))
                }
            }
            if (plan.savingsTips.isNotEmpty()) {
                item {
                    Column(Modifier.padding(horizontal = 20.dp)) {
                        SectionTitle("Умная экономия 🧠")
                        Spacer(Modifier.height(10.dp))
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(MaterialTheme.colorScheme.surface)
                        ) {
                            plan.savingsTips.forEachIndexed { i, tip ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 11.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        Catalog.homeEmoji(tip.product) + " " + tip.product,
                                        modifier = Modifier.weight(1f),
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    Text(
                                        "в «${tip.store}» −${"%.2f".format(tip.saved)} BYN",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                if (i < plan.savingsTips.lastIndex) {
                                    Box(
                                        Modifier
                                            .padding(horizontal = 16.dp)
                                            .fillMaxWidth()
                                            .height(1.dp)
                                            .background(MaterialTheme.colorScheme.outline)
                                    )
                                }
                            }
                        }
                        val extra = plan.savingsTips.sumOf { it.saved }
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Если взять эти продукты там — сэкономите ещё ${"%.2f".format(extra)} BYN",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(20.dp))
                    }
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    SectionTitle("Список покупок ✅")
                    Spacer(Modifier.height(10.dp))
                }
            }
            items(plan.basket, key = { it.product }) { item ->
                ShoppingRow(
                    name = item.product,
                    qty = item.qty,
                    price = priceFor(item.basePrice, plan.store, item.product),
                    promo = item.product in plan.discountItems,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )
            }
            if (plan.atHome.isNotEmpty()) {
                item {
                    Column(Modifier.padding(horizontal = 20.dp)) {
                        Spacer(Modifier.height(12.dp))
                        SectionTitle("Уже дома (не покупаем) 💚")
                        Spacer(Modifier.height(10.dp))
                    }
                }
                items(plan.atHome, key = { "home_" + it.product }) { item ->
                    ShoppingRow(
                        name = item.product,
                        qty = item.qty,
                        price = null,
                        atHome = true,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                    )
                }
            }
            item {
                Column(Modifier.padding(horizontal = 20.dp)) {
                    Spacer(Modifier.height(18.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .shadow(elevation = 12.dp, shape = RoundedCornerShape(20.dp))
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .padding(18.dp)
                    ) {
                        Text(
                            "Итого в «${plan.store}»",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            byn(plan.total),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }

        item {
            Column(Modifier.padding(horizontal = 20.dp)) {
                PrimaryButton(
                    text = "Начать заново ↺",
                    onClick = onRestart,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(32.dp))
            }
        }
    }
}

/** Mini white card for one store in the horizontal price strip. */
@Composable
private fun StoreMiniCard(store: String, total: Double, chosen: Boolean, cheapest: Boolean) {
    Column(
        modifier = Modifier
            .width(132.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surface)
            .then(
                if (chosen) Modifier.border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(18.dp))
                else Modifier
            )
            .padding(vertical = 14.dp, horizontal = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EmojiCircle(
            emoji = (Catalog.storeEmoji[store] ?: "🏪") + if (cheapest && !chosen) "🏆" else "",
            size = 40,
            fontSize = 19
        )
        Spacer(Modifier.height(8.dp))
        Text(
            store,
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.Center,
            maxLines = 1,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(2.dp))
        Text(
            byn(total),
            style = MaterialTheme.typography.titleSmall,
            color = if (chosen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (chosen) {
            Spacer(Modifier.height(4.dp))
            StatChip("ваш выбор")
        }
    }
}

/** Big rounded recipe card: photo with scrim title, pills, expandable steps. */
@Composable
private fun RecipeCard(
    day: String,
    mealLabel: String,
    recipe: by.kapusta.app.data.Recipe,
    showCalories: Boolean,
    figureNo: Int
) {
    var expanded by remember(recipe.id) { mutableStateOf(false) }
    Column(Modifier.padding(horizontal = 20.dp, vertical = 6.dp)) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 10.dp, shape = RoundedCornerShape(24.dp))
                .clip(RoundedCornerShape(24.dp))
                .background(MaterialTheme.colorScheme.surface)
                .clickable { expanded = !expanded }
                .animateContentSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            ) {
                if (recipe.imageUrl != null) {
                    AsyncImage(
                        model = recipe.imageUrl,
                        contentDescription = recipe.title,
                        modifier = Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        Modifier
                            .matchParentSize()
                            .background(imageScrim())
                    )
                }
                Text(
                    recipe.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                )
                Text(
                    "№$figureNo",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.85f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                )
            }
            Column(Modifier.padding(16.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatChip("⏱ ${recipe.timeMin} мин", tinted = false)
                    if (showCalories) StatChip("🔥 ${recipe.kcal} ккал", tinted = false)
                    StatChip("$day · $mealLabel")
                }
                Spacer(Modifier.height(12.dp))
                if (expanded) {
                    Text(
                        "ПРОДУКТЫ",
                        style = MaterialTheme.typography.labelMedium,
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
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(4.dp))
                    recipe.steps.forEachIndexed { i, step ->
                        Text(
                            "${i + 1}. $step",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(vertical = 3.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "💡 ${recipe.tip}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(Modifier.height(10.dp))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        if (expanded) "Свернуть" else "Как готовить и продукты",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

/** White rounded checklist row with round checkbox and price. */
@Composable
private fun ShoppingRow(
    name: String,
    qty: String,
    price: Double?,
    promo: Boolean = false,
    atHome: Boolean = false,
    modifier: Modifier = Modifier
) {
    var checked by remember(name) { mutableStateOf(false) }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (promo) MaterialTheme.colorScheme.secondaryContainer
                else MaterialTheme.colorScheme.surface
            )
            .clickable(enabled = !atHome) { checked = !checked }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .background(
                    when {
                        atHome -> MaterialTheme.colorScheme.primary
                        checked -> MaterialTheme.colorScheme.primary
                        else -> MaterialTheme.colorScheme.outline
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (checked || atHome) {
                Text(
                    "✓",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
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
                color = if (promo) MaterialTheme.colorScheme.onSecondaryContainer
                else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (price != null) {
            Text(
                byn(price),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
        } else {
            Text(
                "дома ✓",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
