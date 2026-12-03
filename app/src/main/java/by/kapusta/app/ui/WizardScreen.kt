package by.kapusta.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
            .padding(20.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { if (state.step == 0) onBack() else state.step-- }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
            }
            Column {
                Text("Шаг ${state.step + 1} из $STEP_COUNT", style = MaterialTheme.typography.labelMedium)
                Text(
                    stepTitle(state.step),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        LinearProgressIndicator(
            progress = { (state.step + 1) / STEP_COUNT.toFloat() },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(16.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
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
        }

        Spacer(Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            if (state.step > 0) {
                OutlinedButton(onClick = { state.step-- }, modifier = Modifier.weight(1f)) {
                    Text("Назад")
                }
                Spacer(Modifier.width(12.dp))
            }
            Button(
                onClick = { if (state.step == STEP_COUNT - 1) onStart() else state.step++ },
                enabled = canContinue,
                modifier = Modifier.weight(1f)
            ) {
                Text(if (state.step == STEP_COUNT - 1) "Подобрать! 🥬" else "Далее")
            }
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

@Composable
private fun StoresStep(state: WizardState) {
    Text("Выберите, где обычно закупаетесь — мы посчитаем цены там.", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    FlowChips(items = Catalog.stores, selected = state.stores) { store ->
        state.stores = if (store in state.stores) state.stores - store else state.stores + store
    }
}

@Composable
private fun PeopleStep(state: WizardState) {
    Text("Взрослые — полная порция, дети — детская (½ порции).", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    StepperRow(label = "Взрослые 🧑", value = state.adults) { state.adults = it }
    Spacer(Modifier.height(10.dp))
    StepperRow(label = "Дети 🧒", value = state.kids) { state.kids = it }
    Spacer(Modifier.height(12.dp))
    Text(
        "Итого порций за приём пищи: ${state.adults + state.kids}",
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
private fun StepperRow(label: String, value: Int, onChange: (Int) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, modifier = Modifier.weight(1f), fontWeight = FontWeight.SemiBold)
            IconButton(onClick = { if (value > 0) onChange(value - 1) }) {
                Text("−", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            Text("$value", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            IconButton(onClick = { if (value < 9) onChange(value + 1) }) {
                Icon(Icons.Filled.Add, contentDescription = "Больше")
            }
        }
    }
}

@Composable
private fun MealsStep(state: WizardState) {
    Text("Что планируем готовить? Перекус — по желанию. 🍏", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    Meal.entries.forEach { meal ->
        val selected = meal in state.meals
        FilterChip(
            selected = selected,
            onClick = {
                state.meals = if (selected) state.meals - meal else state.meals + meal
            },
            label = { Text("${meal.emoji} ${meal.label}") },
            modifier = Modifier.padding(vertical = 4.dp)
        )
    }
}

@Composable
private fun DaysStep(state: WizardState) {
    Text("В какие дни будете готовить по плану?", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    FlowChips(items = Catalog.weekDays, selected = state.days) { day ->
        state.days = if (day in state.days) state.days - day else state.days + day
    }
}

@Composable
private fun AppliancesStep(state: WizardState) {
    Text("Отметьте технику — под неё подберём рецепты.", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    FlowChips(items = Catalog.appliances.map { it.first }, selected = state.appliances, emojis = Catalog.appliances.toMap()) { item ->
        state.appliances = if (item in state.appliances) state.appliances - item else state.appliances + item
    }
}

@Composable
private fun DietStep(state: WizardState) {
    FlowChips(items = Catalog.diets.map { it.first }, selected = setOfNotNull(state.diet), emojis = Catalog.diets.toMap()) { item ->
        state.diet = if (state.diet == item) null else item
    }
}

@Composable
private fun StyleStep(state: WizardState) {
    Text("Какой формат готовки вам ближе?", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    FlowChips(items = Catalog.styles.map { it.first }, selected = setOfNotNull(state.style), emojis = Catalog.styles.toMap()) { item ->
        state.style = if (state.style == item) null else item
    }
}

@Composable
private fun CaloriesStep(state: WizardState) {
    Spacer(Modifier.height(4.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        BigChoiceCard(
            emoji = "🔢",
            title = "Да",
            subtitle = "покажем ккал у рецептов",
            selected = state.countCalories == true,
            modifier = Modifier.weight(1f)
        ) { state.countCalories = true }
        BigChoiceCard(
            emoji = "🙈",
            title = "Нет",
            subtitle = "без цифр, только вкус",
            selected = state.countCalories == false,
            modifier = Modifier.weight(1f)
        ) { state.countCalories = false }
    }
}

@Composable
private fun BigChoiceCard(
    emoji: String,
    title: String,
    subtitle: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
        ),
        modifier = modifier.height(140.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(emoji, style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(6.dp))
            Text(title, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun AllergiesStep(state: WizardState) {
    Text("Отметьте то, что нельзя. Если аллергии нет — просто идём дальше.", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    FlowChips(items = Catalog.allergies.map { it.first }, selected = state.allergies, emojis = Catalog.allergies.toMap()) { item ->
        state.allergies = if (item in state.allergies) state.allergies - item else state.allergies + item
    }
}

@Composable
private fun DislikesStep(state: WizardState) {
    Text("Мы не предложим рецепты с этими продуктами. 🙅", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(12.dp))
    FlowChips(items = Catalog.dislikes.map { it.first }, selected = state.dislikes, emojis = Catalog.dislikes.toMap()) { item ->
        state.dislikes = if (item in state.dislikes) state.dislikes - item else state.dislikes + item
    }
}

@Composable
private fun HomeStep(state: WizardState) {
    var query by rememberSaveable { mutableStateOf("") }
    Text("Отметьте продукты, которые уже есть — мы вычтем их из списка покупок.", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(10.dp))
    OutlinedTextField(
        value = query,
        onValueChange = { query = it },
        placeholder = { Text("Поиск продуктов...") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(Modifier.height(10.dp))
    val filtered = Catalog.homeProducts.filter { it.name.contains(query.trim(), ignoreCase = true) }
    if (filtered.isEmpty()) {
        Text("Ничего не нашлось 🤔", color = MaterialTheme.colorScheme.onSurfaceVariant)
    } else {
        Column {
            filtered.forEach { product ->
                val selected = product.name in state.home
                FilterChip(
                    selected = selected,
                    onClick = {
                        state.home = if (selected) state.home - product.name else state.home + product.name
                    },
                    label = { Text("${product.emoji} ${product.name}") },
                    leadingIcon = if (selected) {
                        { Icon(Icons.Filled.Check, contentDescription = null, Modifier.size(18.dp)) }
                    } else null,
                    modifier = Modifier.padding(vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
private fun BudgetStep(state: WizardState) {
    Text("Сколько готовы тратить на продукты по плану за неделю?", style = MaterialTheme.typography.bodyMedium)
    Spacer(Modifier.height(20.dp))
    Text(
        "${state.budget.toInt()} BYN",
        style = MaterialTheme.typography.displaySmall,
        fontWeight = FontWeight.Black,
        color = MaterialTheme.colorScheme.primary
    )
    Slider(
        value = state.budget,
        onValueChange = { state.budget = it },
        valueRange = 15f..70f,
        steps = 54
    )
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("15 BYN", style = MaterialTheme.typography.labelSmall)
        Spacer(Modifier.weight(1f))
        Text("70 BYN", style = MaterialTheme.typography.labelSmall)
    }

    val people = state.adults + state.kids
    val mealCount = state.meals.size
    val dayCount = state.days.size
    val portions = people * mealCount * dayCount
    Spacer(Modifier.height(20.dp))
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column(Modifier.padding(16.dp)) {
            Text("Мини-итог 📊", fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text("Порций на неделю: ${if (portions > 0) portions else "—"}")
            val portionPrice = if (portions > 0) state.budget / portions else 0.0
            Text("Одна порция: ${"%.2f".format(portionPrice)} BYN")
            Text("Выйдет за неделю: ${state.budget.toInt()} BYN")
        }
    }
}

@Composable
private fun SummaryStep(state: WizardState) {
    val lines = buildList {
        add("🏪 Магазины: ${state.stores.joinToString()}")
        add("👨‍👩‍👧 ${state.adults} взр. + ${state.kids} дет.")
        add("🍽️ ${state.meals.joinToString { it.label }}")
        add("📅 Дни: ${state.days.joinToString().ifEmpty { "—" }}")
        add("🍳 Техника: ${state.appliances.joinToString().ifEmpty { "плита и хорошее настроение" }}")
        add("🥦 Питание: ${state.diet ?: "—"} · ${state.style ?: "—"}")
        add("🔢 Калории: ${when (state.countCalories) { true -> "да"; false -> "нет"; null -> "—" }}")
        add("🚫 Исключаем: ${(state.allergies + state.dislikes).joinToString().ifEmpty { "ничего" }}")
        add("🏠 Дома есть: ${state.home.joinToString().ifEmpty { "почти ничего" }}")
        add("💰 Бюджет: ${state.budget.toInt()} BYN")
    }
    lines.forEach { line ->
        Text(line, modifier = Modifier.padding(vertical = 4.dp))
    }
    Spacer(Modifier.height(8.dp))
    Text(
        "Жмите «Подобрать» — сканируем цены и собираем план! 🚀",
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
private fun FlowChips(
    items: List<String>,
    selected: Set<String>,
    emojis: Map<String, String> = emptyMap(),
    onToggle: (String) -> Unit
) {
    Column {
        items.chunked(3).forEach { rowItems ->
            Row {
                rowItems.forEach { item ->
                    val isSelected = item in selected
                    val label = emojis[item]?.let { "$it $item" } ?: item
                    FilterChip(
                        selected = isSelected,
                        onClick = { onToggle(item) },
                        label = { Text(label) },
                        modifier = Modifier.padding(end = 8.dp, bottom = 8.dp)
                    )
                }
            }
        }
    }
}
