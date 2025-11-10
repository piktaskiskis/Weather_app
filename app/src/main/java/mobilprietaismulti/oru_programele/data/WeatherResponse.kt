package mobilprietaismulti.oru_programele.data

data class WeatherResponse(
    val name: String,
    val main: Main,
    val wind: Wind,
    val weather: List<WeatherDesc>
)

data class Wind(
    val speed: Double
)

data class WeatherDesc(
    val description: String
)
