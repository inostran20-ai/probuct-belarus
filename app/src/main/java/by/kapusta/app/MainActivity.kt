package by.kapusta.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import by.kapusta.app.data.PlanResult
import by.kapusta.app.data.PlanStore
import by.kapusta.app.logic.buildPlan
import by.kapusta.app.data.Meal
import by.kapusta.app.data.PlanInput
import by.kapusta.app.ui.HomeScreen
import by.kapusta.app.ui.LoadingScreen
import by.kapusta.app.ui.ResultsScreen
import by.kapusta.app.ui.SupportScreen
import by.kapusta.app.ui.WizardScreen
import by.kapusta.app.ui.WizardState
import by.kapusta.app.ui.theme.KapustaTheme

sealed interface Screen {
    data object Home : Screen
    data object Support : Screen
    data object Wizard : Screen
    data object Loading : Screen
    data object Results : Screen
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KapustaTheme {
                AppRoot()
            }
        }
    }
}

private fun WizardState.toInput(): PlanInput = PlanInput(
    stores = stores.toList(),
    adults = adults,
    kids = kids,
    meals = meals.toList(),
    days = days.toList(),
    appliances = appliances,
    diet = diet ?: "Без ограничений",
    style = style ?: "Быстро",
    countCalories = countCalories ?: false,
    allergies = allergies,
    dislikes = dislikes,
    homeProducts = home,
    budget = budget.toDouble()
)

@Composable
fun AppRoot() {
    val context = LocalContext.current
    var screen by remember { mutableStateOf<Screen>(Screen.Home) }
    val wizard = remember { WizardState() }
    var plan by remember { mutableStateOf<PlanResult?>(null) }
    var savedPlan by remember { mutableStateOf(PlanStore.load(context)) }
    var resultsTab by remember { mutableIntStateOf(0) }

    when (screen) {
        Screen.Home -> HomeScreen(
            onPick = { screen = Screen.Wizard },
            onSupport = { screen = Screen.Support },
            hasSavedPlan = savedPlan != null,
            onSavedRecipes = {
                savedPlan?.let { plan = it; resultsTab = 0; screen = Screen.Results }
            },
            onSavedPurchases = {
                savedPlan?.let { plan = it; resultsTab = 1; screen = Screen.Results }
            }
        )
        Screen.Support -> SupportScreen(onBack = { screen = Screen.Home })
        Screen.Wizard -> WizardScreen(
            state = wizard,
            onBack = { screen = Screen.Home },
            onStart = { screen = Screen.Loading }
        )
        Screen.Loading -> LoadingScreen(onDone = {
            val newPlan = buildPlan(wizard.toInput())
            PlanStore.save(context, newPlan)
            savedPlan = newPlan
            plan = newPlan
            resultsTab = 0
            screen = Screen.Results
        })
        Screen.Results -> plan?.let { current ->
            ResultsScreen(plan = current, initialTab = resultsTab, onRestart = { screen = Screen.Home })
        }
    }
}
