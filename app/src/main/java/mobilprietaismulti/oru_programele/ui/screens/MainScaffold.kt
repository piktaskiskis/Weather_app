package mobilprietaismulti.oru_programele.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kotlinx.coroutines.launch
import mobilprietaismulti.oru_programele.ui.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScaffold(
    vm: WeatherViewModel,
    currentRoute: String,
    onHomeSelected: () -> Unit,
    onFavoritesSelected: () -> Unit,
    onSettingsSelected: () -> Unit,
    content: @Composable () -> Unit
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Orai – ${vm.city}", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF0288D1)),
                actions = {
                    Button(
                        onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Autorius: Ieva Kavoliūnaitė Mkdf22-1")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.White.copy(alpha = 0.15f),
                            contentColor = Color.White
                        )
                    ) {
                        Text("Autorius")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF0288D1)) {
                NavigationBarItem(
                    selected = currentRoute == "home",
                    onClick = onHomeSelected,
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Pagrindinis") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        indicatorColor = Color(0xFF0277BD)
                    )
                )
                NavigationBarItem(
                    selected = currentRoute == "favorites",
                    onClick = onFavoritesSelected,
                    icon = { Icon(Icons.Default.Favorite, null) },
                    label = { Text("Mėgstami") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        indicatorColor = Color(0xFF0277BD)
                    )
                )
                NavigationBarItem(
                    selected = currentRoute == "settings",
                    onClick = onSettingsSelected,
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("Nustatymai") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.White.copy(alpha = 0.7f),
                        indicatorColor = Color(0xFF0277BD)
                    )
                )
            }
        },
        containerColor = Color.Transparent
    ) { p ->
        Box(
            Modifier
                .padding(p)
                .fillMaxSize()
                .background(Color.Transparent)
        ) {
            content()
        }
    }
}
