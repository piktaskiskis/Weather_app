package mobilprietaismulti.oru_programele.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import mobilprietaismulti.oru_programele.ui.WeatherViewModel
import mobilprietaismulti.oru_programele.util.TempUnit


@Composable
fun SettingsScreen(vm: WeatherViewModel) {

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF87CEEB),
            Color(0xFFB3E5FC),
            Color(0xFFE1F5FE)
        )
    )

    Scaffold { p ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundBrush)
                .padding(p)
                .padding(horizontal = 24.dp, vertical = 32.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                Text(
                    "Temperatūros vienetas",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TemperatureButton(
                        text = "°C",
                        selected = vm.unit == TempUnit.C,
                        onClick = {
                            vm.unit = TempUnit.C
                            vm.refresh()
                        }
                    )
                    TemperatureButton(
                        text = "°F",
                        selected = vm.unit == TempUnit.F,
                        onClick = {
                            vm.unit = TempUnit.F
                            vm.refresh()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TemperatureButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    val backgroundColor by animateColorAsState(
        targetValue = if (selected)
            Color.White
        else
            Color.White.copy(alpha = 0.15f),
        label = "backgroundColor"
    )

    val contentColor by animateColorAsState(
        targetValue = if (selected)
            Color(0xFF0288D1)
        else
            Color.White,
        label = "contentColor"
    )

    var pressed by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 1.1f else 1f,
        animationSpec = androidx.compose.animation.core.spring(
            dampingRatio = 0.4f,
            stiffness = 200f
        ),
        label = "scale"
    )

    Button(
        onClick = {
            pressed = true
            onClick()
            scope.launch {
                kotlinx.coroutines.delay(150)
                pressed = false
            }
        },
        modifier = Modifier
            .width(100.dp)
            .height(50.dp)
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale
            ),
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor,
            disabledContainerColor = backgroundColor,
            disabledContentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        ),
        border = null,
        shape = MaterialTheme.shapes.medium
    ) {
        Text(
            text,
            fontWeight = FontWeight.Bold
        )
    }
}
