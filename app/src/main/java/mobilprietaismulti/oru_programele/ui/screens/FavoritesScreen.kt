package mobilprietaismulti.oru_programele.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import mobilprietaismulti.oru_programele.ui.WeatherViewModel

@Composable
fun FavoritesScreen(vm: WeatherViewModel) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    var newCity by remember { mutableStateOf("") }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF87CEEB),
            Color(0xFFB3E5FC),
            Color(0xFFE1F5FE)
        )
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                OutlinedTextField(
                    value = newCity,
                    onValueChange = { newCity = it },
                    label = { Text("Išsaugoti miestą") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            item {
                Button(
                    onClick = {
                        if (newCity.isNotBlank()) {
                            vm.addFavorite(newCity.trim())
                            scope.launch {
                                snackbarHostState.showSnackbar("$newCity added to favorites")
                            }
                            newCity = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0288D1))
                ) {
                    Text("Pridėti")
                }
            }
            if (vm.favorites.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 60.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Pridėkite mėgstamus miestus", color = Color.White)
                    }
                }
            } else {
                items(vm.favorites) { city ->
                    FavoriteWeatherCard(city, vm)
                }
            }
            item { Spacer(Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun FavoriteWeatherCard(city: String, vm: WeatherViewModel) {
    var weather by remember { mutableStateOf(vm.current) }

    LaunchedEffect(city) {
        try {
            weather = vm.getWeatherForCity(city)
        } catch (_: Exception) {
        }
    }

    if (weather != null) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f)),
            elevation = CardDefaults.cardElevation(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(city, style = MaterialTheme.typography.titleLarge, color = Color(0xFF01579B))
                Text(
                    "Temperatūra: %.1f°${vm.unit.symbol}".format(weather!!.tempC),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color(0xFF0288D1)
                )
                Text("Vėjas: ${weather!!.windKmh} km/h", color = Color(0xFF0277BD))
                Text("Slėgis: ${weather!!.pressureHpa} hPa", color = Color(0xFF0277BD))
                Text("Padėtis: ${weather!!.condition}", color = Color(0xFF01579B))
            }
        }
    }
}
