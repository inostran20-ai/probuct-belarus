package by.kapusta.app.logic

import by.kapusta.app.data.BasketItem
import by.kapusta.app.data.Catalog
import by.kapusta.app.data.Meal
import by.kapusta.app.data.PlanInput
import by.kapusta.app.data.PlanResult
import by.kapusta.app.data.PlannedMeal
import by.kapusta.app.data.Recipe
import by.kapusta.app.data.SavingTip
import by.kapusta.app.data.RecipeBook
import kotlin.math.max
import kotlin.math.roundToInt

private fun stableHash(vararg parts: String): Int =
    parts.joinToString("\u0001").hashCode()

fun priceFor(basePrice: Double, store: String, product: String): Double {
    val factor = Catalog.storeFactor[store] ?: 1.0
    val jitter = Math.floorMod(stableHash(product, store), 9) - 4
    var price = basePrice * factor * (1.0 + jitter / 100.0)
    if (Math.floorMod(stableHash(product, store, "promo"), 10) < 2) {
        price *= 0.85
    }
    return (price * 100).roundToInt() / 100.0
}

fun hasDiscount(basePrice: Double, store: String, product: String): Boolean {
    val factor = Catalog.storeFactor[store] ?: 1.0
    val jitter = Math.floorMod(stableHash(product, store), 9) - 4
    val base = basePrice * factor * (1.0 + jitter / 100.0)
    val price = priceFor(basePrice, store, product)
    return price < base - 0.005
}

private fun dislikesBlockRecipe(recipe: Recipe, dislikes: Set<String>): Boolean {
    for (dislike in dislikes) {
        if (dislike == "Острое") {
            if ("Острое" in recipe.excludes) return true
            continue
        }
        val stem = dislike.lowercase().removeSuffix("ы").removeSuffix("и")
        if (recipe.ingredients.any { it.name.lowercase().contains(stem) }) return true
        if (recipe.excludes.any { it.lowercase().contains(stem) }) return true
    }
    return false
}

private fun recipeMatches(recipe: Recipe, input: PlanInput): Boolean {
    if (input.diet != "Без ограничений" && input.diet !in recipe.diets) return false
    if (input.style !in recipe.styles) return false
    if (!recipe.appliances.all { it in input.appliances }) return false
    if (dislikesBlockRecipe(recipe, input.dislikes)) return false
    if (recipe.ingredients.any { ing -> ing.allergens.any { it in input.allergies } }) return false
    return true
}

fun filterRecipes(input: PlanInput): List<Recipe> =
    RecipeBook.recipes.filter { recipeMatches(it, input) }

fun buildPlan(input: PlanInput): PlanResult {
    val people = max(1.0, input.adults + input.kids * 0.5)
    val scale = max(0.5, people / 2.0)

    val mealOrder = listOf(Meal.BREAKFAST, Meal.LUNCH, Meal.DINNER, Meal.SNACK)
    val chosenMeals = mealOrder.filter { it in input.meals }.ifEmpty { listOf(Meal.LUNCH) }
    val days = input.days.ifEmpty { listOf("Пн") }

    val pool = filterRecipes(input)
    val selectedStores = input.stores.ifEmpty { Catalog.stores }
    val promoStore = selectedStores.minByOrNull { Catalog.storeFactor[it] ?: 1.0 } ?: Catalog.stores.first()
    fun promoCost(r: Recipe) = r.ingredients.sumOf { priceFor(it.price, promoStore, it.product) }
    val seed = stableHash(input.stores.joinToString(), input.diet, input.style, input.budget.roundToInt().toString())
    var cursor = Math.floorMod(seed, max(1, pool.size))

    val planned = mutableListOf<PlannedMeal>()
    val usedIds = mutableSetOf<String>()
    for (day in days) {
        for (meal in chosenMeals) {
            val candidates = pool
                .filter { it.meal == meal }
                .ifEmpty { pool }
                .sortedBy { promoCost(it) }
            if (candidates.isEmpty()) continue
            var pick = candidates[cursor % candidates.size]
            var tries = 0
            while (pick.id in usedIds && tries < candidates.size) {
                cursor++
                pick = candidates[cursor % candidates.size]
                tries++
            }
            usedIds.add(pick.id)
            planned.add(PlannedMeal(day, meal, pick))
            cursor++
        }
    }

    if (input.budget > 0 && pool.isNotEmpty()) {
        fun recipeCost(r: Recipe) = r.ingredients.sumOf { it.price } * scale
        var rotation = 0
        var guard = 0
        while (guard < 40) {
            guard++
            val spent = planned.sumOf { recipeCost(it.recipe) }
            if (spent >= input.budget * 0.97) break
            val meal = chosenMeals[rotation % chosenMeals.size]
            val remaining = input.budget - spent
            val candidates = pool
                .filter { it.meal == meal }
                .ifEmpty { pool }
                .filter { it.id !in usedIds }
                .filter { recipeCost(it) <= remaining }
            val pick = candidates.minByOrNull { promoCost(it) } ?: break
            usedIds.add(pick.id)
            planned.add(PlannedMeal(days[rotation % days.size], meal, pick))
            rotation++
        }
    }

    fun aggregate(factor: Double): Pair<List<BasketItem>, List<BasketItem>> {
        val basketAgg = LinkedHashMap<String, BasketItem>()
        val homeAgg = LinkedHashMap<String, BasketItem>()
        for (pm in planned) {
            for (ing in pm.recipe.ingredients) {
                val linePrice = ing.price * scale * factor
                val atHome = ing.product in input.homeProducts
                val target = if (atHome) homeAgg else basketAgg
                val existing = target[ing.product]
                target[ing.product] = if (existing == null) {
                    BasketItem(ing.product, ing.qty, linePrice)
                } else {
                    BasketItem(existing.product, existing.qty, existing.basePrice + linePrice)
                }
            }
        }
        return basketAgg.values.toList() to homeAgg.values.toList()
    }

    val probeBasket = aggregate(1.0).first
    val probeTotals = selectedStores.associateWith { store ->
        probeBasket.sumOf { priceFor(it.basePrice, store, it.product) }
    }
    val maxSelected = probeTotals.values.maxOrNull() ?: 0.0
    val budgetFactor = if (input.budget > 0 && maxSelected > 0) {
        (input.budget / maxSelected).coerceIn(0.5, 3.0)
    } else 1.0

    val aggregated = aggregate(budgetFactor)
    val basket = aggregated.first
    val atHome = aggregated.second

    val selectedTotals = selectedStores.associateWith { store ->
        basket.sumOf { priceFor(it.basePrice, store, it.product) }
    }
    val storeTotalsRaw = Catalog.stores.associateWith { store ->
        basket.sumOf { priceFor(it.basePrice, store, it.product) }
    }
    val storeTotals = storeTotalsRaw.entries
        .sortedBy { it.value }
        .map { it.key to (it.value * 100).roundToInt() / 100.0 }

    val bestStore = selectedStores.minByOrNull { selectedTotals[it] ?: Double.MAX_VALUE }
        ?: Catalog.stores.first()
    val total = (selectedTotals[bestStore] ?: 0.0)
    val baseline = selectedTotals.values.average()

    val discountItems = basket.filter { hasDiscount(it.basePrice, bestStore, it.product) }.map { it.product }

    val savingsTips = basket.mapNotNull { item ->
        val herePrice = priceFor(item.basePrice, bestStore, item.product)
        val alt = selectedStores
            .filter { it != bestStore }
            .map { store -> store to priceFor(item.basePrice, store, item.product) }
            .minByOrNull { it.second }
        if (alt != null && herePrice - alt.second >= 0.25) {
            SavingTip(item.product, alt.first, (herePrice - alt.second).let { (it * 100).roundToInt() / 100.0 })
        } else null
    }
        .sortedByDescending { it.saved }
        .take(8)
    val portions = (people * chosenMeals.size * days.size).roundToInt()
    val perPortion = if (portions > 0) total / portions else 0.0

    return PlanResult(
        meals = planned,
        basket = basket,
        atHome = atHome,
        store = bestStore,
        total = (total * 100).roundToInt() / 100.0,
        baseline = (baseline * 100).roundToInt() / 100.0,
        perPortion = (perPortion * 100).roundToInt() / 100.0,
        portions = portions,
        budget = input.budget,
        countCalories = input.countCalories,
        storeTotals = storeTotals,
        discountItems = discountItems,
        savingsTips = savingsTips
    )
}
