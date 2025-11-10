package mobilprietaismulti.oru_programele.ui

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import mobilprietaismulti.oru_programele.data.*
import mobilprietaismulti.oru_programele.util.TempUnit

class WeatherViewModel : ViewModel() {

    var city by mutableStateOf("")
    var current by mutableStateOf<Weather?>(null)
    var loading by mutableStateOf(false)
    var unit by mutableStateOf(TempUnit.C)
    var forecast by mutableStateOf<List<ForecastDay>?>(null)

    // ✅ FAVORITES – čia išsaugosim miestus tarp ekranų
    var favorites by mutableStateOf<List<String>>(emptyList())
        private set

    fun addFavorite(city: String) {
        if (city.isNotBlank() && city !in favorites) {
            favorites = favorites + city.trim()
        }
    }
    /**
     * Atnaujina orus ir prognozę pagal miestą ir pasirinktas temperatūros vienetus.
     */
    fun refresh() {
        viewModelScope.launch {
            loading = true
            try {
                val units = if (unit == TempUnit.C) "metric" else "imperial"
                current = WeatherRepository.getCurrentWeather(city, units)
                forecast = WeatherRepository.getForecast(city, units)
                println("Loaded forecast: ${forecast?.size} items with units=$units")
            } catch (e: Exception) {
                e.printStackTrace()
                forecast = null
                current = null
            } finally {
                loading = false
            }
        }
    }

    // Naudojama Favorites kortelėse
    suspend fun getWeatherForCity(city: String): Weather {
        return WeatherRepository.getCurrentWeather(city)
    }
}
