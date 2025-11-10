package mobilprietaismulti.oru_programele.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import mobilprietaismulti.oru_programele.ui.WeatherViewModel

@Composable
fun HomeScreen(
    onOpenForecast: () -> Unit,
    vm: WeatherViewModel
) {
    val focus = LocalFocusManager.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Automatinis atnaujinimas įėjus į ekraną
    LaunchedEffect(Unit) {
        vm.refresh()
    }

    // Gradientinis fonas
    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF87CEEB),
            Color(0xFFB3E5FC),
            Color(0xFFE1F5FE)
        )
    )

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0), // ✅ išjungia viršutinį padding
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            Modifier
                .fillMaxSize()
                .background(backgroundBrush)
                .padding(innerPadding)
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                var input by remember { mutableStateOf(vm.city) }

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Miestas") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF0288D1),
                        focusedLabelColor = Color(0xFF0288D1)
                    ),
                    keyboardActions = KeyboardActions(onDone = {
                        vm.city = input
                        vm.refresh()
                        focus.clearFocus()
                        scope.launch {
                            snackbarHostState.showSnackbar("Updated weather for ${vm.city}")
                        }
                    }),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            vm.city = input
                            vm.refresh()
                            scope.launch {
                                snackbarHostState.showSnackbar("Weather updated for ${vm.city}")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0288D1)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Atnaujinti")
                    }
                    OutlinedButton(
                        onClick = onOpenForecast,
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF01579B)),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Prognozė")
                    }
                }

                Crossfade(vm.loading) { loading ->
                    if (loading) {
                        LinearProgressIndicator(
                            Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp),
                            color = Color(0xFF0288D1)
                        )
                    } else {
                        val w = vm.current
                        if (w != null) {
                            Card(
                                Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFFFFFFFF).copy(alpha = 0.85f)
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                            ) {
                                Column(
                                    Modifier
                                        .padding(20.dp)
                                        .fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = w.city,
                                        style = MaterialTheme.typography.headlineSmall,
                                        color = Color(0xFF01579B)
                                    )
                                    Text(
                                        text = "Temperatūra: %.1f°${vm.unit.symbol}".format(w.tempC),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = Color(0xFF0288D1),
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Vėjas: ${w.windKmh} km/h",
                                        color = Color(0xFF0277BD)
                                    )
                                    Text(
                                        text = "Slėgis: ${w.pressureHpa} hPa",
                                        color = Color(0xFF0277BD)
                                    )
                                    Text(
                                        text = "Padėtis: ${w.condition}",
                                        color = Color(0xFF01579B),
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
