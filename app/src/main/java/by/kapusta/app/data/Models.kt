package by.kapusta.app.data

enum class Meal(val label: String, val emoji: String) {
    BREAKFAST("Завтрак", "🌅"),
    LUNCH("Обед", "🍲"),
    DINNER("Ужин", "🍽️"),
    SNACK("Перекус", "🍏")
}

data class Ingredient(
    val name: String,
    val qty: String,
    val price: Double,
    val product: String = name,
    val allergens: Set<String> = emptySet()
)

data class Recipe(
    val id: String,
    val title: String,
    val emoji: String,
    val imageUrl: String? = null,
    val meal: Meal,
    val timeMin: Int,
    val kcal: Int,
    val appliances: Set<String> = emptySet(),
    val diets: Set<String> = emptySet(),
    val styles: Set<String> = emptySet(),
    val excludes: Set<String> = emptySet(),
    val ingredients: List<Ingredient>,
    val steps: List<String>,
    val tip: String
)

data class HomeProduct(val name: String, val emoji: String)

data class PlanInput(
    val stores: List<String>,
    val adults: Int,
    val kids: Int,
    val meals: List<Meal>,
    val days: List<String>,
    val appliances: Set<String>,
    val diet: String,
    val style: String,
    val countCalories: Boolean,
    val allergies: Set<String>,
    val dislikes: Set<String>,
    val homeProducts: Set<String>,
    val budget: Double
)

data class BasketItem(
    val product: String,
    val qty: String,
    val basePrice: Double
)

data class SavingTip(
    val product: String,
    val store: String,
    val saved: Double
)

data class PlannedMeal(
    val day: String,
    val meal: Meal,
    val recipe: Recipe
)

data class PlanResult(
    val meals: List<PlannedMeal>,
    val basket: List<BasketItem>,
    val atHome: List<BasketItem>,
    val store: String,
    val total: Double,
    val baseline: Double,
    val perPortion: Double,
    val portions: Int,
    val budget: Double,
    val countCalories: Boolean,
    val storeTotals: List<Pair<String, Double>> = emptyList(),
    val discountItems: List<String> = emptyList(),
    val savingsTips: List<SavingTip> = emptyList()
) {
    val savings: Double get() = (baseline - total).coerceAtLeast(0.0)
    val overBudget: Boolean get() = total > budget
}
