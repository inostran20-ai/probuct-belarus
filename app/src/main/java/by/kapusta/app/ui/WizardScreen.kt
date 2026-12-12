package by.kapusta.app.ui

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
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import by.kapusta.app.data.Catalog
import by.kapusta.app.data.Meal
import by.kapusta.app.data.PlanInput
import by.kapusta.app.logic.buildPlan

class WizardState {
    var stores by mutableStateOf(setOf<String>())
    var adults by androidx.compose.runtime.mutableIntStateOf(1)
    var kids by androidx.compose.runtime.mutableIntStateOf(0)
    var meals by mutableStateOf(setOf<Meal>())
    var days by mutableStateOf(setOf<String>())
    var appliances by mutableStateOf(setOf<String>())
    var diet by mutableStateOf<String?>(null)
    var style by mutableStateOf<String?>(null)
    var countCalories by mutableStateOf<Boolean?>(null)
    var allergies by mutableStateOf(setOf<String>())
    var dislikes by mutableStateOf(setOf<String>())
    var home by mutableStateOf(setOf<String>())
    var budget by androidx.compose.runtime.mutableFloatStateOf(40f)
    var step by androidx.compose.runtime.mutableIntStateOf(0)
}

private const val STEP_COUNT = 13

/**
 * Wizard in the "Fresh Market" language: big step number, rounded progress,
 * 2x2 choice cards with emoji circles, pill CTA pinned to the bottom.
 */
@Composable
fun WizardScreen(state: WizardState, onBack: () -> Unit, onStart: () -> Unit) {
    val canContinue = when (state.step) {
        0 -> state.stores.isNotEmpty()
        1 -> state.adults + state.kids > 0
        2 -> state.meals.isNotEmpty()
        3 -> state.days.isNotEmpty()
        5 -> state.diet != null
        6 -> state.style != null
        7 -> state.countCalories != null
        else -> true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(16.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircleIconButton(Icons.Filled.ArrowBack, "Назад") {
                    if (state.step == 0) onBack() else state.step--
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(
                        "Шаг ${state.step + 1} из $STEP_COUNT",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(stepTitle(state.step), style = MaterialTheme.typography.headlineSmall)
                }
            }
            Spacer(Modifier.height(14.dp))
            RoundedProgress((state.step + 1) / STEP_COUNT.toFloat())
            Spacer(Modifier.height(14.dp))
            Text(
                stepLead(state.step),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(16.dp))
            when (state.step) {
                0 -> StoresStep(state)
                1 -> PeopleStep(state)
                2 -> MealsStep(state)
                3 -> DaysStep(state)
                4 -> AppliancesStep(state)
                5 -> DietStep(state)
                6 -> StyleStep(state)
                7 -> CaloriesStep(state)
                8 -> AllergiesStep(state)
                9 -> DislikesStep(state)
                10 -> HomeStep(state)
                11 -> BudgetStep(state)
                12 -> SummaryStep(state)
            }
            Spacer(Modifier.height(28.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (state.step > 0) {
                TonalButton(text = "Назад", onClick = { state.step-- }, modifier = Modifier.weight(1f))
                Spacer(Modifier.width(12.dp))
            }
            PrimaryButton(
                text = if (state.step == STEP_COUNT - 1) "Подобрать! 🥬" else "Далее",
                onClick = { if (state.step == STEP_COUNT - 1) onStart() else state.step++ },
                enabled = canContinue,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

private fun stepTitle(step: Int): String = when (step) {
    0 -> "Магазины"
    1 -> "Кто ест"
    2 -> "Приёмы пищи"
    3 -> "Дни готовки"
    4 -> "Техника"
    5 -> "Питание"
    6 -> "Стиль готовки"
    7 -> "Калории"
    8 -> "Аллергия"
    9 -> "Не любим"
    10 -> "Что есть дома"
    11 -> "Бюджет"
    else -> "Готово!"
}

private fun stepLead(step: Int): String = when (step) {
    0 -> "Где обычно закупаетесь? Посчитаем корзину именно там."
    1 -> "Взрослые — полная порция, дети — ½ порции."
    2 -> "Что планируем готовить? Перекус — по желанию. 🍽️"
    3 -> "В какие дни будете готовить по плану?"
    4 -> "Какая техника есть? Под неё подберём рецепты."
    5 -> "Подберём рецепты под ваш режим питания."
    6 -> "Какой формат готовки ближе?"
    7 -> "Если да — покажем ккал у каждого рецепта."
    8 -> "Отметьте то, что нельзя. Нет аллергии — идём дальше."
    9 -> "Мы не предложим рецепты с этими продуктами. 🙅"
    10 -> "Отметьте продукты, которые уже есть, — вычтем из списка."
    11 -> "Сколько готовы тратить за неделю?"
    else -> "Сверьте вводные — и вперёд!"
}

private fun toggleIn(set: Set<String>, item: String): Set<String> =
    if (item in set) set - item else set + item

/** Generic 2-column grid of ChoiceCards. */
@Composable
private fun ChoiceGrid(
    items: List<Pair<String, String>>,
    selected: Set<String>,
    onToggle: (String) -> Unit
) {
    items.chunked(2).forEach { rowItems ->
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            rowItems.forEach { (label, emoji) ->
                ChoiceCard(
                    emoji = emoji,
                    label = label,
                    selected = label in selected,
                    onClick = { onToggle(label) },
                    modifier = Modifier.weight(1f)
                )
            }
            if (rowItems.size == 1) Spacer(Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun StoresStep(state: WizardState) {
    ChoiceGrid(
        items = Catalog.stores.map { it to (Catalog.storeEmoji[it] ?: "🏪") },
        selected = state.stores
    ) { state.stores = toggleIn(state.stores, it) }
}

@Composable
private fun PeopleStep(state: WizardState) {
    StepperRow(label = "Взрослые", emoji = "👤", value = state.adults) { state.adults = it }
    Spacer(Modifier.height(12.dp))
    StepperRow(label = "Дети", emoji = "🧒", value = state.kids) { state.kids = it }
    Spacer(Modifier.height(14.dp))
    StatChip("Итого порций за приём: ${state.adults + state.kids}")
}

@Composable
private fun StepperRow(label: String, emoji: String, value: Int, onChange: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        EmojiCircle(emoji, size = 42, fontSize = 20)
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
        StepCircle(symbol = "−", enabled = value > 0) { if (value > 0) onChange(value - 1) }
        Text(
            "$value",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.width(44.dp),
            textAlign = TextAlign.Center
        )
        StepCircle(symbol = "+", enabled = value < 9) { if (value < 9) onChange(value + 1) }
    }
}

@Composable
private fun StepCircle(symbol: String, enabled: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(CircleShape)
            .background(
                if (enabled) MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surfaceVariant
            )
            .clickable(enabled = enabled, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            symbol,
            style = MaterialTheme.typography.titleMedium,
            color = if (enabled) MaterialTheme.colorScheme.onPrimaryContainer
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun MealsStep(state: WizardState) {
    ChoiceGrid(
        items = Meal.entries.map { it.label to it.emoji },
        selected = state.meals.map { it.label }.toSet()
    ) { label ->
        val meal = Meal.entries.first { it.label == label }
        state.meals = if (meal in state.meals) state.meals - meal else state.meals + meal
    }
}

@Composable
private fun DaysStep(state: WizardState) {
    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Catalog.weekDays.forEach { day ->
            val isSelected = day in state.days
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surface
                    )
                    .clickable { state.days = toggleIn(state.days, day) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    day,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    StatChip("Выбрано: ${state.days.size} из 7", tinted = false)
}

@Composable
private fun AppliancesStep(state: WizardState) {
    ChoiceGrid(
        items = Catalog.appliances,
        selected = state.appliances
    ) { state.appliances = toggleIn(state.appliances, it) }
}

@Composable
private fun DietStep(state: WizardState) {
    ChoiceGrid(
        items = Catalog.diets,
        selected = setOfNotNull(state.diet)
    ) { state.diet = if (state.diet == it) null else it }
}

@Composable
private fun StyleStep(state: WizardState) {
    ChoiceGrid(
        items = Catalog.styles,
        selected = setOfNotNull(state.style)
    ) { state.style = if (state.style == it) null else it }
}

@Composable
private fun CaloriesStep(state: WizardState) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        BigChoice(
            emoji = "🔢",
            title = "Да",
            subtitle = "покажем ккал",
            selected = state.countCalories == true,
            modifier = Modifier.weight(1f)
        ) { state.countCalories = true }
        BigChoice(
            emoji = "🙈",
            title = "Нет",
            subtitle = "без цифр",
            selected = state.countCalories == false,
            modifier = Modifier.weight(1f)
        ) { state.countCalories = false }
    }
}

@Composable
private fun BigChoice(
    emoji: String,
    title: String,
    subtitle: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (selected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surface
            )
            .clickable(onClick = onClick)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(emoji, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(
            title,
            style = MaterialTheme.typography.titleMedium,
            color = if (selected) MaterialTheme.colorScheme.onPrimary
            else MaterialTheme.colorScheme.onSurface
        )
        Text(
            subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun AllergiesStep(state: WizardState) {
    OptionList(
        items = Catalog.allergies,
        selected = state.allergies
    ) { state.allergies = toggleIn(state.allergies, it) }
}

@Composable
private fun DislikesStep(state: WizardState) {
    OptionList(
        items = Catalog.dislikes,
        selected = state.dislikes
    ) { state.dislikes = toggleIn(state.dislikes, it) }
}

/** Vertical list of OptionRows inside one soft container. */
@Composable
private fun OptionList(
    items: List<Pair<String, String>>,
    selected: Set<String>,
    onToggle: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items.forEach { (label, emoji) ->
            OptionRow(
                emoji = emoji,
                label = label,
                selected = label in selected,
                onClick = { onToggle(label) }
            )
        }
    }
}

@Composable
private fun HomeStep(state: WizardState) {
    var query by rememberSaveable { mutableStateOf("") }
    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        placeholder = { Text("Поиск продуктов...") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        singleLine = true,
        shape = RoundedCornerShape(50),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outline
        ),
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(12.dp))
    val filtered = Catalog.homeProducts.filter { it.name.contains(query.trim(), ignoreCase = true) }
    if (filtered.isEmpty()) {
        Text(
            "Ничего не нашлось 🤔",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    } else {
        OptionList(
            items = filtered.map { it.name to it.emoji },
            selected = state.home
        ) { state.home = toggleIn(state.home, it) }
    }
}

@Composable
private fun BudgetStep(state: WizardState) {
    Row(verticalAlignment = Alignment.Bottom) {
        Text(
            "${state.budget.toInt()}",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(Modifier.width(8.dp))
        Text(
            "BYN / нед.",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
    }
    Spacer(Modifier.height(8.dp))
    Slider(
        value = state.budget,
        onValueChange = { state.budget = it },
        valueRange = 15f..70f,
        steps = 54,
        colors = SliderDefaults.colors(
            thumbColor = MaterialTheme.colorScheme.primary,
            activeTrackColor = MaterialTheme.colorScheme.primary,
            inactiveTrackColor = MaterialTheme.colorScheme.outline
        )
    )
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("15 BYN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.weight(1f))
        Text("70 BYN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }

    Spacer(Modifier.height(18.dp))
    BudgetCheckCard(state)
}

@Composable
private fun BudgetCheckCard(state: WizardState) {
    val estimate = remember(
        state.stores, state.adults, state.kids, state.meals, state.days, state.appliances,
        state.diet, state.style, state.countCalories, state.allergies, state.dislikes,
        state.home, state.budget
    ) {
        runCatching {
            buildPlan(
                PlanInput(
                    stores = state.stores.toList(),
                    adults = state.adults,
                    kids = state.kids,
                    meals = state.meals.toList(),
                    days = state.days.toList(),
                    appliances = state.appliances,
                    diet = state.diet ?: "Без ограничений",
                    style = state.style ?: "Быстро",
                    countCalories = state.countCalories ?: false,
                    allergies = state.allergies,
                    dislikes = state.dislikes,
                    homeProducts = state.home,
                    budget = state.budget.toDouble()
                )
            )
        }.getOrNull()
    }

    val people = state.adults + state.kids
    val mealCount = state.meals.size
    val dayCount = state.days.size
    val portions = people * mealCount * dayCount

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Text("Проверка цен по вашим магазинам 🛒", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(10.dp))
        val chosen = estimate?.storeTotals?.filter { it.first in state.stores }.orEmpty()
        val cheapest = chosen.minOfOrNull { it.second }
        if (chosen.isEmpty()) {
            Text(
                "Выберите магазины на шаге 1 — здесь появится цена корзины в каждом.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            chosen.forEach { (store, total) ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        (Catalog.storeEmoji[store] ?: "🏪") + " " + store,
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    if (total == cheapest) {
                        StatChip("🏆 дешевле", modifier = Modifier.padding(end = 8.dp))
                    }
                    Text(
                        "%.2f".format(total) + " BYN",
                        style = MaterialTheme.typography.titleSmall,
                        color = if (total <= state.budget + 0.01) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            "Порций на неделю: ${estimate?.portions ?: if (portions > 0) portions else "—"} · порция ${
                "%.2f".format(estimate?.perPortion ?: if (portions > 0) state.budget / portions else 0.0)
            } BYN",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        val fits = chosen.isNotEmpty() && chosen.all { it.second <= state.budget + 0.01 }
        Text(
            if (fits) "Бюджет ${state.budget.toInt()} BYN — уложится в любой магазин ✅"
            else "Бюджет ${state.budget.toInt()} BYN — подберём так, чтобы уложиться 💪",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SummaryStep(state: WizardState) {
    val lines = listOf(
        Triple("🏪", "Магазины", state.stores.joinToString().ifEmpty { "—" }),
        Triple("👨‍👩‍👧", "Едоки", "${state.adults} взр. + ${state.kids} дет."),
        Triple("🍽️", "Приёмы", state.meals.joinToString { it.label }.ifEmpty { "—" }),
        Triple("📅", "Дни", state.days.joinToString().ifEmpty { "—" }),
        Triple("🍳", "Техника", state.appliances.joinToString().ifEmpty { "плита и настроение" }),
        Triple("🥗", "Питание", "${state.diet ?: "—"} · ${state.style ?: "—"}"),
        Triple("🔢", "Калории", when (state.countCalories) { true -> "да"; false -> "нет"; null -> "—" }),
        Triple("🚫", "Исключаем", (state.allergies + state.dislikes).joinToString().ifEmpty { "ничего" }),
        Triple("🏠", "Дома есть", state.home.joinToString().ifEmpty { "почти ничего" }),
        Triple("💰", "Бюджет", "${state.budget.toInt()} BYN")
    )
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        lines.forEach { (emoji, key, value) ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(emoji, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.width(10.dp))
                Text(
                    key,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.width(92.dp)
                )
                Text(
                    value,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
    Spacer(Modifier.height(10.dp))
    Text(
        "Сканируем цены и собираем план — жмите «Подобрать»! 🚀",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.SemiBold
    )
}
