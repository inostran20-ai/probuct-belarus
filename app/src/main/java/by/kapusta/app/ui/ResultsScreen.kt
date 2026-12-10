package by.kapusta.app.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import by.kapusta.app.data.Catalog
import by.kapusta.app.data.PlanResult
import by.kapusta.app.logic.priceFor
import coil.compose.AsyncImage

private fun byn(value: Double): String = "%.2f".format(value) + " BYN"

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(plan: PlanResult, initialTab: Int = 0, onRestart: () -> Unit) {
    var tab by remember { mutableIntStateOf(initialTab) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text("🥬", style = MaterialTheme.typography.headlineMedium)
                Text("Ваш план готов!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black)
                Text(
                    "План на неделю: ${plan.portions} порций",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        item { SavingsCard(plan) }
        item { PriceSearchCard(plan) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                MonoChip(selected = tab == 0, onClick = { tab = 0 }, label = { Text("Рецепты 🍳") })
                MonoChip(selected = tab == 1, onClick = { tab = 1 }, label = { Text("Покупки 🧾") })
            }
        }
        if (tab == 0) {
            itemsIndexed(plan.meals, key = { i, _ -> "meal_$i" }) { _, pm ->
                RecipeCard(pm.day, pm.meal.emoji + " " + pm.meal.label, pm.recipe, plan.countCalories)
            }
        } else {
            item {
                Card(
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = null)
                        Spacer(Modifier.width(10.dp))
                        Text(
                            "Лучше всего покупать в «${plan.store}» — так дешевле всего по вашим ценам",
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
            if (plan.savingsTips.isNotEmpty()) {
                item { SmartSavingsCard(plan) }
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
                    Text(
                        "Уже дома 💚 (не покупаем)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(plan.atHome, key = { "home_" + it.product }) { item ->
                    ShoppingRow(name = item.product, qty = item.qty, price = null)
                }
            }
            item {
                Card(
                    shape = RoundedCornerShape(6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Итого в магазине «${plan.store}»", fontWeight = FontWeight.SemiBold)
                        Text(byn(plan.total), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black)
                    }
                }
            }
        }
        item {
            Button(
                onClick = onRestart,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text("Начать заново 🔁")
            }
        }
    }
}

@Composable
private fun SavingsCard(plan: PlanResult) {
    Card(
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Text(
                if (plan.savings > 0.5) "Вы экономите 💰" else "Цены подобраны честно 🤝",
                color = MaterialTheme.colorScheme.onPrimary,
                fontWeight = FontWeight.Bold
            )
            Text(
                if (plan.savings > 0.5) byn(plan.savings) + " в неделю" else byn(plan.total) + " в неделю",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.height(6.dp))
            val overNote = if (plan.overBudget) " (чуть выше бюджета — можно убрать перекус)" else ""
            Text(
                "Средняя цена по магазинам: ${byn(plan.baseline)}$overNote",
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                "Одна порция: ${byn(plan.perPortion)} · бюджет ${plan.budget.toInt()} BYN",
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RecipeCard(day: String, mealLabel: String, recipe: by.kapusta.app.data.Recipe, showCalories: Boolean) {
    var expanded by remember(recipe.id) { mutableStateOf(false) }
    Card(
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { expanded = !expanded }
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                if (recipe.imageUrl != null) {
                    AsyncImage(
                        model = recipe.imageUrl,
                        contentDescription = recipe.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Text(recipe.emoji, style = MaterialTheme.typography.displayMedium)
                }
            }
            Column(Modifier.padding(16.dp)) {
                Text(recipe.title, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    buildString {
                        append("$day · $mealLabel · ⏱ ${recipe.timeMin} мин")
                        if (showCalories) append(" · 🔥 ${recipe.kcal} ккал")
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        if (expanded) "Свернуть" else "Как готовить и продукты",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                if (expanded) {
                    Spacer(Modifier.height(10.dp))
                    Text("Продукты:", fontWeight = FontWeight.SemiBold)
                    recipe.ingredients.forEach { ing ->
                        Text("• ${ing.name} — ${ing.qty}", style = MaterialTheme.typography.bodySmall)
                    }
                    Spacer(Modifier.height(10.dp))
                    recipe.steps.forEachIndexed { i, step ->
                        Text(
                            "${i + 1}. $step",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "💡 ${recipe.tip}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun SmartSavingsCard(plan: PlanResult) {
    val extra = plan.savingsTips.sumOf { it.saved }
    Card(
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("🧠 Умная экономия", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text(
                "Отдельные продукты дешевле в других ваших магазинах:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(8.dp))
            plan.savingsTips.forEach { tip ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        Catalog.homeEmoji(tip.product) + " " + tip.product,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        "в «${tip.store}» −${"%.2f".format(tip.saved)} BYN",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(
                "Если взять эти продукты там — сэкономите ещё %.2f BYN 💰".format(extra),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun PriceSearchCard(plan: PlanResult) {
    Card(
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("🔍 Поиск цен по магазинам", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            plan.storeTotals.forEachIndexed { index, (store, total) ->
                val chosen = store == plan.store
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        (Catalog.storeEmoji[store] ?: "🏪") + " " + store,
                        modifier = Modifier.weight(1f),
                        fontWeight = if (chosen) FontWeight.Bold else FontWeight.Normal,
                        color = if (chosen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                    if (chosen) {
                        Text(
                            "ваш ✅",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    } else if (index == 0 && !chosen) {
                        Text(
                            "дешевле 🏆",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                    }
                    Text(
                        byn(total),
                        fontWeight = if (chosen || index == 0) FontWeight.Bold else FontWeight.Normal,
                        color = if (chosen) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
            Text(
                "Цены пересчитаны для вашей корзины с учётом акций и средних цен сети",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ShoppingRow(name: String, qty: String, price: Double?, promo: Boolean = false) {
    var checked by remember(name) { mutableStateOf(false) }
    Card(
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(onCheckedChange = { checked = it }, checked = checked)
            Spacer(Modifier.width(4.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    (if (promo) "🔥 " else "") + Catalog.homeEmoji(name) + " " + name,
                    fontWeight = FontWeight.SemiBold,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    if (promo) "$qty · 🔥 Акция −15%" else qty,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (promo) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (promo) FontWeight.SemiBold else FontWeight.Normal
                )
            }
            if (price != null) {
                Text(byn(price), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            } else {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
        }
    }
}
