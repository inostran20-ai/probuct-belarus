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
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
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
 * The wizard reads like a numbered man-page form:
 * running header, thin progress rule, section heading per step,
 * [x] bracket lists instead of cards, carbon CTA at the bottom.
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

    val ruleColor = MaterialTheme.colorScheme.outline
    Column(
        modifier = Modifier
            .fillMaxSize()
            .sideRules(ruleColor)
    ) {
        DocHeader(
            left = "КАПУСТА(1)",
            center = "подбор плана",
            right = "шаг %02d/%02d".format(state.step + 1, STEP_COUNT)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(16.dp))
            DocProgress((state.step + 1) / STEP_COUNT.toFloat(), Modifier.padding(horizontal = 20.dp))
            Spacer(Modifier.height(16.dp))
            Column(Modifier.padding(horizontal = 20.dp)) {
                SectionHeading(stepTitle(state.step))
                Spacer(Modifier.height(8.dp))
                LeadText(stepLead(state.step))
            }
            Spacer(Modifier.height(10.dp))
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
            Spacer(Modifier.height(24.dp))
        }

        Rule()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        ) {
            if (state.step > 0) {
                OutlineButton(
                    text = "НАЗАД",
                    onClick = { state.step-- },
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(12.dp))
            }
            CarbonButton(
                text = if (state.step == STEP_COUNT - 1) "ПОДОБРАТЬ! 🥬" else "ДАЛЕЕ  \u203a",
                onClick = { if (state.step == STEP_COUNT - 1) onStart() else state.step++ },
                enabled = canContinue,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

private fun stepTitle(step: Int): String = when (step) {
    0 -> "В каких магазинах покупаете?"
    1 -> "Кто будет есть?"
    2 -> "Какие приёмы пищи?"
    3 -> "В какие дни готовите?"
    4 -> "Что есть на кухне?"
    5 -> "Как вы питаетесь?"
    6 -> "Что вам ближе?"
    7 -> "Считаете калории?"
    8 -> "Есть ли аллергия?"
    9 -> "Что не любите?"
    10 -> "Что уже есть дома?"
    11 -> "Бюджет на неделю"
    else -> "Всё готово!"
}

private fun stepLead(step: Int): String = when (step) {
    0 -> "Отметьте, где обычно закупаетесь, — посчитаем корзину именно там."
    1 -> "Взрослые — полная порция, дети — детская (½ порции)."
    2 -> "Что планируем готовить? Перекус — по желанию. 🍽️"
    3 -> "В какие дни будете готовить по плану?"
    4 -> "Какая техника есть на кухне? Под неё подберём рецепты."
    5 -> "Подберём рецепты под ваш режим питания."
    6 -> "Какой формат готовки вам ближе?"
    7 -> "Если да — покажем ккал у каждого рецепта."
    8 -> "Отметьте то, что нельзя. Если аллергии нет — просто идём дальше."
    9 -> "Мы не предложим рецепты с этими продуктами. 🙅"
    10 -> "Отметьте продукты, которые уже есть, — вычтем их из списка покупок."
    11 -> "Сколько готовы тратить на продукты по плану за неделю?"
    else -> "Сверьте вводные — и жмите «Подобрать»."
}

private fun toggleIn(set: Set<String>, item: String): Set<String> =
    if (item in set) set - item else set + item

@Composable
private fun StoresStep(state: WizardState) {
    Column {
        Catalog.stores.forEachIndexed { i, store ->
            if (i > 0) Rule()
            OptionRow(
                emoji = Catalog.storeEmoji[store] ?: "🏪",
                label = store,
                selected = store in state.stores,
                onClick = { state.stores = toggleIn(state.stores, store) }
            )
        }
    }
}

@Composable
private fun PeopleStep(state: WizardState) {
    Column {
        StepperRow(label = "Взрослые 👤", value = state.adults) { state.adults = it }
        Rule()
        StepperRow(label = "Дети 🧒", value = state.kids) { state.kids = it }
        Rule()
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp)) {
            FigCaption("Итого порций за приём пищи: ${state.adults + state.kids}")
        }
    }
}

@Composable
private fun StepperRow(label: String, value: Int, onChange: (Int) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        SquareGlyphButton(symbol = "\u2212", enabled = value > 0) { if (value > 0) onChange(value - 1) }
        Text(
            "$value",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(64.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        SquareGlyphButton(symbol = "+", enabled = value < 9) { if (value < 9) onChange(value + 1) }
    }
}

@Composable
private fun MealsStep(state: WizardState) {
    Column {
        Meal.entries.forEachIndexed { i, meal ->
            if (i > 0) Rule()
            OptionRow(
                emoji = meal.emoji,
                label = meal.label,
                selected = meal in state.meals,
                onClick = {
                    state.meals = if (meal in state.meals) state.meals - meal else state.meals + meal
                }
            )
        }
    }
}

@Composable
private fun DaysStep(state: WizardState) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Catalog.weekDays.forEach { day ->
            val isSelected = day in state.days
            SquareToggle(
                label = day,
                selected = isSelected,
                onClick = { state.days = toggleIn(state.days, day) },
                modifier = Modifier.weight(1f)
            )
        }
    }
    Spacer(Modifier.height(8.dp))
    Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp)) {
        FigCaption("Выбрано: ${state.days.size} из 7")
    }
}

@Composable
private fun AppliancesStep(state: WizardState) {
    Column {
        Catalog.appliances.forEachIndexed { i, (name, emoji) ->
            if (i > 0) Rule()
            OptionRow(
                emoji = emoji,
                label = name,
                selected = name in state.appliances,
                onClick = { state.appliances = toggleIn(state.appliances, name) }
            )
        }
    }
}

@Composable
private fun DietStep(state: WizardState) {
    Column {
        Catalog.diets.forEachIndexed { i, (name, emoji) ->
            if (i > 0) Rule()
            OptionRow(
                emoji = emoji,
                label = name,
                selected = state.diet == name,
                onClick = { state.diet = if (state.diet == name) null else name }
            )
        }
    }
}

@Composable
private fun StyleStep(state: WizardState) {
    Column {
        Catalog.styles.forEachIndexed { i, (name, emoji) ->
            if (i > 0) Rule()
            OptionRow(
                emoji = emoji,
                label = name,
                selected = state.style == name,
                onClick = { state.style = if (state.style == name) null else name }
            )
        }
    }
}

@Composable
private fun CaloriesStep(state: WizardState) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InlineChoice(
            emoji = "🔢",
            title = "Да",
            subtitle = "покажем ккал у рецептов",
            selected = state.countCalories == true,
            modifier = Modifier.weight(1f)
        ) { state.countCalories = true }
        InlineChoice(
            emoji = "🙈",
            title = "Нет",
            subtitle = "без цифр, только вкус",
            selected = state.countCalories == false,
            modifier = Modifier.weight(1f)
        ) { state.countCalories = false }
    }
}

@Composable
private fun InlineChoice(
    emoji: String,
    title: String,
    subtitle: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clickable(onClick = onClick)
            .padding(1.dp)
            .background(if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                if (selected) "[x]" else "[\u00a0]",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.tertiary
            )
            Spacer(Modifier.width(8.dp))
            Text(emoji, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.width(8.dp))
            Text(
                title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.7f)
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun AllergiesStep(state: WizardState) {
    Column {
        Catalog.allergies.forEachIndexed { i, (name, emoji) ->
            if (i > 0) Rule()
            OptionRow(
                emoji = emoji,
                label = name,
                selected = name in state.allergies,
                onClick = { state.allergies = toggleIn(state.allergies, name) }
            )
        }
    }
}

@Composable
private fun DislikesStep(state: WizardState) {
    Column {
        Catalog.dislikes.forEachIndexed { i, (name, emoji) ->
            if (i > 0) Rule()
            OptionRow(
                emoji = emoji,
                label = name,
                selected = name in state.dislikes,
                onClick = { state.dislikes = toggleIn(state.dislikes, name) }
            )
        }
    }
}

@Composable
private fun HomeStep(state: WizardState) {
    var query by rememberSaveable { mutableStateOf("") }
    Column(Modifier.padding(horizontal = 20.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Поиск продуктов...") },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
    Spacer(Modifier.height(8.dp))
    val filtered = Catalog.homeProducts.filter { it.name.contains(query.trim(), ignoreCase = true) }
    if (filtered.isEmpty()) {
        Row(Modifier.padding(horizontal = 20.dp)) {
            FigCaption("Ничего не нашлось 🤔")
        }
    } else {
        Column {
            filtered.forEachIndexed { i, product ->
                if (i > 0) Rule()
                OptionRow(
                    emoji = product.emoji,
                    label = product.name,
                    selected = product.name in state.home,
                    onClick = { state.home = toggleIn(state.home, product.name) }
                )
            }
        }
    }
}

@Composable
private fun BudgetStep(state: WizardState) {
    Column(Modifier.padding(horizontal = 20.dp)) {
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                "${state.budget.toInt()}",
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.width(8.dp))
            Text(
                "BYN / нед.",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 6.dp)
            )
        }
        Spacer(Modifier.height(8.dp))
        Slider(
            value = state.budget,
            onValueChange = { state.budget = it },
            valueRange = 15f..70f,
            steps = 54
        )
        Row(modifier = Modifier.fillMaxWidth()) {
            Text("15 BYN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
            Spacer(Modifier.weight(1f))
            Text("70 BYN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
        }
    }

    Spacer(Modifier.height(16.dp))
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

    WashPanel(modifier = Modifier.padding(horizontal = 20.dp)) {
        Column(Modifier.padding(16.dp)) {
            SectionHeading("Проверка цен по вашим магазинам 🛒")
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
                chosen.forEachIndexed { i, (store, total) ->
                    if (i > 0) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height(1.dp)
                                .padding(vertical = 6.dp)
                                .background(MaterialTheme.colorScheme.outline)
                        )
                    }
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            (Catalog.storeEmoji[store] ?: "🏪") + " " + store,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (total == cheapest) FontWeight.Bold else FontWeight.Normal
                        )
                        if (total == cheapest) {
                            Text(
                                "дешевле всего 🏆 ",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            "%.2f".format(total) + " BYN",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (total <= state.budget + 0.01) MaterialTheme.colorScheme.onSurface
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Rule()
            Spacer(Modifier.height(10.dp))
            Text(
                "Порций на неделю: ${estimate?.portions ?: if (portions > 0) portions else "—"}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                "Одна порция: ${"%.2f".format(estimate?.perPortion ?: if (portions > 0) state.budget / portions else 0.0)} BYN",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            val fits = chosen.isNotEmpty() && chosen.all { it.second <= state.budget + 0.01 }
            Text(
                if (fits) "Бюджет ${state.budget.toInt()} BYN — план уложится в любой из магазинов ✔"
                else "Бюджет ${state.budget.toInt()} BYN — подберём так, чтобы уложиться 💪",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun SummaryStep(state: WizardState) {
    val lines = listOf(
        "магазин" to (state.stores.joinToString().ifEmpty { "—" }),
        "едоков" to "${state.adults} взр. + ${state.kids} дет.",
        "приёмы" to state.meals.joinToString { it.label }.ifEmpty { "—" },
        "дни" to state.days.joinToString().ifEmpty { "—" },
        "техника" to state.appliances.joinToString().ifEmpty { "плита и хорошее настроение" },
        "питание" to "${state.diet ?: "—"} · ${state.style ?: "—"}",
        "калории" to when (state.countCalories) {
            true -> "да"; false -> "нет"; null -> "—"
        },
        "исключаем" to (state.allergies + state.dislikes).joinToString().ifEmpty { "ничего" },
        "дома есть" to state.home.joinToString().ifEmpty { "почти ничего" },
        "бюджет" to "${state.budget.toInt()} BYN"
    )
    Column(Modifier.padding(horizontal = 20.dp)) {
        TerminalPanel {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "$ kapusta --summary",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.6f)
                )
                Spacer(Modifier.height(12.dp))
                lines.forEach { (key, value) ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 3.dp)) {
                        Text(
                            "* ",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.55f)
                        )
                        Text(
                            "$key: ",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Text(
                            value,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        FigCaption("Сканируем цены и собираем план — жмите «Подобрать». 🚀")
    }
}
