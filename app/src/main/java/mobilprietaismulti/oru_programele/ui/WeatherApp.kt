package mobilprietaismulti.oru_programele.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import mobilprietaismulti.oru_programele.ui.nav.AppNavHost
import mobilprietaismulti.oru_programele.ui.theme.WeatherTheme

@Composable
fun WeatherApp() {
    WeatherTheme {
        val nav = rememberNavController()
        AppNavHost(nav)
    }
}

