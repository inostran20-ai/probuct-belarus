package by.kapusta.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import by.kapusta.app.data.PlanResult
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
    var screen by remember { mutableStateOf<Screen>(Screen.Home) }
    val wizard = remember { WizardState() }
    var plan by remember { mutableStateOf<PlanResult?>(null) }

    when (screen) {
        Screen.Home -> HomeScreen(
            onPick = { screen = Screen.Wizard },
            onSupport = { screen = Screen.Support }
        )
        Screen.Support -> SupportScreen(onBack = { screen = Screen.Home })
        Screen.Wizard -> WizardScreen(
            state = wizard,
            onBack = { screen = Screen.Home },
            onStart = { screen = Screen.Loading }
        )
        Screen.Loading -> LoadingScreen(onDone = {
            plan = buildPlan(wizard.toInput())
            screen = Screen.Results
        })
        Screen.Results -> plan?.let { current ->
            ResultsScreen(plan = current, onRestart = { screen = Screen.Home })
        }
    }
}
