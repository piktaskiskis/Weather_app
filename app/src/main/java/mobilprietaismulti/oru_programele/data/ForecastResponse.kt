package mobilprietaismulti.oru_programele.data

data class ForecastResponse(
    val list: List<ForecastItem>,
    val city: City
)

data class ForecastItem(
    val dt_txt: String,
    val main: Main,
    val weather: List<WeatherInfo>
)

data class Main(
    val temp: Double,
    val pressure: Int
)

data class WeatherInfo(
    val description: String
)

data class City(
    val name: String
)
