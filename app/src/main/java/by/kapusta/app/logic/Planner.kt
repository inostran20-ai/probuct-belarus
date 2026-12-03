package by.kapusta.app.logic

import by.kapusta.app.data.BasketItem
import by.kapusta.app.data.Catalog
import by.kapusta.app.data.Meal
import by.kapusta.app.data.PlanInput
import by.kapusta.app.data.PlanResult
import by.kapusta.app.data.PlannedMeal
import by.kapusta.app.data.Recipe
import by.kapusta.app.data.RecipeBook
import kotlin.math.max
import kotlin.math.roundToInt

fun priceFor(basePrice: Double, store: String, product: String): Double {
    val factor = Catalog.storeFactor[store] ?: 1.0
    val jitter = Math.floorMod(product.hashCode() xor store.hashCode(), 7) - 3
    val price = basePrice * factor * (1.0 + jitter / 100.0)
    return (price * 100).roundToInt() / 100.0
}

private fun recipeMatches(recipe: Recipe, input: PlanInput): Boolean {
    if (input.diet != "Без ограничений" && input.diet !in recipe.diets) return false
    if (input.style !in recipe.styles) return false
    if (!recipe.appliances.all { it in input.appliances }) return false
    if (recipe.excludes.any { it in input.dislikes }) return false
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
    val seed = input.stores.hashCode() + input.diet.hashCode() + input.style.hashCode() + input.budget.roundToInt()
    var cursor = Math.floorMod(seed, max(1, pool.size))

    val planned = mutableListOf<PlannedMeal>()
    val usedIds = mutableSetOf<String>()
    for (day in days) {
        for (meal in chosenMeals) {
            val candidates = pool.filter { it.meal == meal }.ifEmpty { pool }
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

    val basketAgg = LinkedHashMap<String, BasketItem>()
    val homeAgg = LinkedHashMap<String, BasketItem>()
    for (pm in planned) {
        for (ing in pm.recipe.ingredients) {
            val linePrice = ing.price * scale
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
    val basket = basketAgg.values.toList()
    val atHome = homeAgg.values.toList()

    val storeTotals = Catalog.stores.associateWith { store ->
        basket.sumOf { priceFor(it.basePrice, store, it.product) }
    }
    val bestStore = input.stores.minByOrNull { storeTotals[it] ?: Double.MAX_VALUE }
        ?: input.stores.firstOrNull()
        ?: Catalog.stores.first()
    val total = (storeTotals[bestStore] ?: 0.0)
    val baseline = storeTotals.values.average()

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
        countCalories = input.countCalories
    )
}
