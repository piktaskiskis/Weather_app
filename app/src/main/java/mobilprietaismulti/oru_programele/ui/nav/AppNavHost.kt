package mobilprietaismulti.oru_programele.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import mobilprietaismulti.oru_programele.ui.WeatherViewModel
import mobilprietaismulti.oru_programele.ui.screens.FavoritesScreen
import mobilprietaismulti.oru_programele.ui.screens.ForecastScreen
import mobilprietaismulti.oru_programele.ui.screens.HomeScreen
import mobilprietaismulti.oru_programele.ui.screens.MainScaffold
import mobilprietaismulti.oru_programele.ui.screens.SettingsScreen

@Composable
fun AppNavHost(nav: NavHostController) {
    val vm: WeatherViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
    val currentRoute = nav.currentBackStackEntryFlow.collectAsState(initial = nav.currentBackStackEntry).value?.destination?.route ?: "home"

    NavHost(nav, startDestination = "home") {
        composable("home") {
            MainScaffold(
                vm = vm,
                currentRoute = currentRoute,
                onHomeSelected = { nav.navigate("home") },
                onFavoritesSelected = { nav.navigate("favorites") },
                onSettingsSelected = { nav.navigate("settings") }
            ) {
                HomeScreen(
                    onOpenForecast = { nav.navigate("forecast") },
                    vm = vm
                )
            }
        }

        composable("favorites") {
            MainScaffold(
                vm = vm,
                currentRoute = currentRoute,
                onHomeSelected = { nav.navigate("home") },
                onFavoritesSelected = { },
                onSettingsSelected = { nav.navigate("settings") }
            ) {
                FavoritesScreen(vm)
            }
        }

        composable("settings") {
            MainScaffold(
                vm = vm,
                currentRoute = currentRoute,
                onHomeSelected = { nav.navigate("home") },
                onFavoritesSelected = { nav.navigate("favorites") },
                onSettingsSelected = { }
            ) {
                SettingsScreen(vm)
            }
        }

        composable("forecast") {
            ForecastScreen(onBack = { nav.popBackStack() }, vm = vm)
        }
    }
}
