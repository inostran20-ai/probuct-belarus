package by.kapusta.app.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object PlanStore {
    private const val PREFS = "kapusta_plan"
    private const val KEY = "last_plan"

    fun save(context: Context, plan: PlanResult) {
        val root = JSONObject()
        root.put("store", plan.store)
        root.put("total", plan.total)
        root.put("baseline", plan.baseline)
        root.put("perPortion", plan.perPortion)
        root.put("portions", plan.portions)
        root.put("budget", plan.budget)
        root.put("countCalories", plan.countCalories)

        val meals = JSONArray()
        plan.meals.forEach { pm ->
            meals.put(
                JSONObject()
                    .put("day", pm.day)
                    .put("meal", pm.meal.name)
                    .put("recipeId", pm.recipe.id)
            )
        }
        root.put("meals", meals)

        root.put("basket", itemsToJson(plan.basket))
        root.put("atHome", itemsToJson(plan.atHome))

        val totals = JSONArray()
        plan.storeTotals.forEach { (store, total) ->
            totals.put(JSONObject().put("store", store).put("total", total))
        }
        root.put("storeTotals", totals)

        val discounts = JSONArray()
        plan.discountItems.forEach { discounts.put(it) }
        root.put("discountItems", discounts)

        val tips = JSONArray()
        plan.savingsTips.forEach { tip ->
            tips.put(
                JSONObject()
                    .put("product", tip.product)
                    .put("store", tip.store)
                    .put("saved", tip.saved)
            )
        }
        root.put("savingsTips", tips)

        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit().putString(KEY, root.toString()).apply()
    }

    fun load(context: Context): PlanResult? {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY, null) ?: return null
        return runCatching { parse(JSONObject(raw)) }.getOrNull()
    }

    private fun itemsToJson(items: List<BasketItem>): JSONArray {
        val arr = JSONArray()
        items.forEach { item ->
            arr.put(
                JSONObject()
                    .put("product", item.product)
                    .put("qty", item.qty)
                    .put("basePrice", item.basePrice)
            )
        }
        return arr
    }

    private fun itemsFromJson(arr: JSONArray): List<BasketItem> {
        val list = mutableListOf<BasketItem>()
        for (i in 0 until arr.length()) {
            val o = arr.getJSONObject(i)
            list.add(BasketItem(o.getString("product"), o.getString("qty"), o.getDouble("basePrice")))
        }
        return list
    }

    private fun parse(root: JSONObject): PlanResult {
        val recipeById = RecipeBook.recipes.associateBy { it.id }
        val meals = mutableListOf<PlannedMeal>()
        val mealsArr = root.getJSONArray("meals")
        for (i in 0 until mealsArr.length()) {
            val o = mealsArr.getJSONObject(i)
            val recipe = recipeById[o.getString("recipeId")] ?: continue
            val meal = Meal.valueOf(o.getString("meal"))
            meals.add(PlannedMeal(o.getString("day"), meal, recipe))
        }

        val totals = mutableListOf<Pair<String, Double>>()
        val totalsArr = root.getJSONArray("storeTotals")
        for (i in 0 until totalsArr.length()) {
            val o = totalsArr.getJSONObject(i)
            totals.add(o.getString("store") to o.getDouble("total"))
        }

        val discounts = mutableListOf<String>()
        val discountsArr = root.getJSONArray("discountItems")
        for (i in 0 until discountsArr.length()) {
            discounts.add(discountsArr.getString(i))
        }

        val tips = mutableListOf<SavingTip>()
        val tipsArr = root.optJSONArray("savingsTips")
        if (tipsArr != null) {
            for (i in 0 until tipsArr.length()) {
                val o = tipsArr.getJSONObject(i)
                tips.add(SavingTip(o.getString("product"), o.getString("store"), o.getDouble("saved")))
            }
        }

        return PlanResult(
            meals = meals,
            basket = itemsFromJson(root.getJSONArray("basket")),
            atHome = itemsFromJson(root.getJSONArray("atHome")),
            store = root.getString("store"),
            total = root.getDouble("total"),
            baseline = root.getDouble("baseline"),
            perPortion = root.getDouble("perPortion"),
            portions = root.getInt("portions"),
            budget = root.getDouble("budget"),
            countCalories = root.getBoolean("countCalories"),
            storeTotals = totals,
            discountItems = discounts,
            savingsTips = tips
        )
    }
}
